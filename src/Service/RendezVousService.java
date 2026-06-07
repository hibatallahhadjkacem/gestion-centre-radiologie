package Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale.Category;
import java.util.Optional;

import Entities.Categorie;
import Entities.Examen;
import Entities.RendezVous;
import Entities.SalleExamen;
import Repositories.ExamenRepositories;
import Repositories.RendezVousRepositories;
import Repositories.SalleExamenRepositories;

public class RendezVousService {
	private final RendezVousRepositories rendezVousRepositories = new RendezVousRepositories();
	private final ExamenRepositories examenRepositories=new ExamenRepositories();
	private final SalleExamenRepositories salleExamenRepositories =new SalleExamenRepositories();


   
    public List<RendezVous> getAllRendezVous() {
        return this.rendezVousRepositories.findAll();
    }

   
    public String getRendezVousById(int id) {
    RendezVous rendezVous = this.rendezVousRepositories.findById(id);
        if (rendezVous != null) {
            return ("Rendez-Vous trouvé : " + rendezVous);
        } else {
            return ("Aucun rendez-vous trouvé avec l'ID : " + id);
        }
    }

   
   
    public String deleteRendezVousById(int id) {
        if (this.rendezVousRepositories.deleteById(id)) {
            return("Rendez-Vous supprimé avec succès.");
        } else {
            return("Aucun rendez-vous trouvé avec l'ID : " + id);
        }
    }

 
    public String deleteAllRendezVous() {
    this.rendezVousRepositories.deleteAll();
        return("Tous les rendez-vous ont été supprimés.");
    }
    

    
    /////////
    public String addRendezVous(RendezVous rendezVous) {
       
        if (rendezVous.getDateRendezVous() == null || rendezVous.getCategorie() == null) {
            return "Erreur : La date ou la catégorie du rendez-vous est invalide.";
        }

        
        List<RendezVous> rendezVousList = rendezVousRepositories.findAll();
        int nextRendezVousId;
        if (rendezVousList.isEmpty()) {
            nextRendezVousId = 1; 
        } else {
            nextRendezVousId = rendezVousList.get(rendezVousList.size() - 1).getId() + 1;
        }
        rendezVous.setId(nextRendezVousId);

        
        int duree = 0;
        switch (rendezVous.getCategorie()) {
       
            case IRM:
                duree = 4;  
                break;
            case Radiographie:
                duree = 3;  
                break;
            case Echographie:
                duree = 1;  
                break;
            case Mammographie:
                duree = 2;  
                break;
            case Doppler:
                duree = 3;  
                break;
            case Scanner:
                duree = 2;  
                break;

        }

        
        rendezVous.setDureeExamen(duree);

       
        Examen examen = new Examen();
        examen.setDateExamen(rendezVous.getDateRendezVous());  
        examen.setCategorie(rendezVous.getCategorie());  
        examen.setDureeExamen(duree);  
        examen.setIdRendezVous(rendezVous.getId());
        
        String message = addExamen(examen); 
        if (message.contains("Aucune salle disponible")) {
            return "Aucune salle n'est disponible pour ce rendez-vous. Veuillez choisir une autre date ou heure.";
        }

        
        rendezVousList.add(rendezVous);
        rendezVousRepositories.saveAll(rendezVousList);

        return "Rendez-vous ajouté avec succès ! " + message;
    }
    /////
    
    private boolean termineAvant(Examen examen, String dateDebutRendezVous, long dureeRendezVous) {
        LocalDateTime examenFin = LocalDateTime.parse(examen.getDateExamen())
                                  .plusMinutes(examen.getDureeExamen());
        LocalDateTime debutRendezVous = LocalDateTime.parse(dateDebutRendezVous);

        return examenFin.isBefore(debutRendezVous) || examenFin.isEqual(debutRendezVous);
    }
    public String addExamen(Examen examen) {
        if (examen.getDateExamen() == null || examen.getDureeExamen() <= 0) {
            return "Erreur : La date ou la durée de l'examen est invalide.";
        }

        List<Examen> examens = examenRepositories.findAll();
        if (examens == null) {
            examens = new ArrayList<>();
        }

        // meme date
        for (Examen existingExam : examens) {
            if (existingExam.getDateExamen() != null &&
                existingExam.getDateExamen().equals(examen.getDateExamen())) {
                return "Impossible d'ajouter : Un examen existe déjà pour cette date et heure.";
            }
        }

        // sl examen
        List<SalleExamen> salles = salleExamenRepositories.findAll();
        if (salles == null) {
            salles = new ArrayList<>();
        }

        // sal par catg 
        List<SalleExamen> sallesCompatibles = salles.stream()
            .filter(salle -> salle.getTypeExamen().equals(examen.getCategorie()))
            .toList();

        if (sallesCompatibles.isEmpty()) {
            return "Erreur : Aucune salle disponible pour la catégorie " + examen.getCategorie() + ".";
        }

        // sal dispo
        Optional<SalleExamen> salleLibre = sallesCompatibles.stream()
            .filter(salle -> {
                if ("non".equalsIgnoreCase(salle.getOccupe())) {
                    return true; 
                }
                
                if (salle.getExamens() != null) {
                    return salle.getExamens().stream()
                            .allMatch(e -> termineAvant(e, examen.getDateExamen(), e.getDureeExamen()));
                }
                return false;
            })
            .findFirst();

        if (salleLibre.isPresent()) {
            SalleExamen salle = salleLibre.get();

            // Aj examen 
            if (salle.getExamens() == null) {
                salle.setExamens(new ArrayList<>());
            }
            salle.getExamens().add(examen);


            salle.setOccupe("oui");
            examen.setIdSalleExamen(salle.getId());


            int nextId = examens.stream().mapToInt(Examen::getId).max().orElse(0) + 1;
            examen.setId(nextId);

            examens.add(examen);
            examenRepositories.saveAll(examens);
            salleExamenRepositories.saveAll(salles);

            return "Examen ajouté avec succès ! Salle " + salle.getNomSalle() + " assignée.";
        }

        return "Aucune salle disponible pour la catégorie " + examen.getCategorie() + " à cette date ou heure.";
    }

/////////update 
    public String updateRendezVousId(int id, int champ, Object nouvelleValeur) {
        List<RendezVous> rendezVousList = rendezVousRepositories.findAll();
        String msg = "";

        RendezVous rendezVousTrouve = null;
        for (RendezVous rendezVous : rendezVousList) {
            if (rendezVous.getId() == id) {
                rendezVousTrouve = rendezVous;
                break;
            }
        }

        if (rendezVousTrouve != null) {

            switch (champ) {
                case 1:
                    if (nouvelleValeur instanceof String) {
                        String nouvelleDate = (String) nouvelleValeur;
                        rendezVousTrouve.setDateRendezVous(nouvelleDate);
                        msg = updateExamenDate(rendezVousTrouve.getId(), nouvelleDate);
                        msg += updateSalleExamenPourDate(rendezVousTrouve.getId(), nouvelleDate);
                    } else {
                        msg = "Erreur : valeur incorrecte pour le champ 'date de rendez-vous'.";
                    }
                    break;

                case 2:
                    if (nouvelleValeur instanceof Integer) {
                        rendezVousTrouve.setIdPatient((int) nouvelleValeur);
                        msg = "La modification de l'ID patient a été effectuée avec succès.";
                    } else {
                        msg = "Erreur : valeur incorrecte pour le champ 'ID patient'.";
                    }
                    break;

                case 3: 
                    if (nouvelleValeur instanceof Categorie) {
                        Categorie nouvelleCategorie = (Categorie) nouvelleValeur;
                        rendezVousTrouve.setCategorie(nouvelleCategorie);
                        msg = "La modification de la catégorie a été effectuée avec succès.";

                        
                        updateExamenCategorie(rendezVousTrouve.getId(), nouvelleCategorie);
                        updateExamenDuree(rendezVousTrouve.getId(), nouvelleCategorie);

                        msg += updateSalleExamen(rendezVousTrouve.getId(), nouvelleCategorie);
                    } else {
                        msg = "Erreur : valeur incorrecte pour le champ 'catégorie'.";
                    }
                    break;
            }

            rendezVousRepositories.save(rendezVousTrouve);
        } else {
            msg = "Erreur : Aucun rendez-vous trouvé avec l'ID " + id + ".";
        }

        return msg;
    }

    private String updateExamenDate(int rendezVousId, String nouvelleDate) {
        Examen examen = findExamenByRendezVousId(rendezVousId);
        String msg = "";
        if (examen != null) {
            // Vérification de la disponibilité de la date pour l'examen
            List<Examen> examens = examenRepositories.findAll();
            for (Examen existingExam : examens) {
                if (existingExam.getDateExamen().equals(nouvelleDate)) {
                    msg = "Erreur : Un examen existe déjà pour cette date.";
                    return msg;
                }
            }

            // Mise à jour de la salle d'examen et de l'examen si la salle est libre
            msg = updateSalleExamen(rendezVousId, examen.getCategorie());

            if (!msg.startsWith("Erreur")) {
                examen.setDateExamen(nouvelleDate);
                examenRepositories.save(examen);
                msg = "Date de l'examen mise à jour avec succès !";
            }
        } else {
            msg = "Erreur : Aucun examen trouvé pour le rendez-vous avec l'ID " + rendezVousId;
        }
        return msg;
    }

    // Méthode pour vérifier et mettre à jour la salle d'examen en fonction de la date et de la durée
    private String updateSalleExamenPourDate(int rendezVousId, String nouvelleDate) {
        Examen examen = findExamenByRendezVousId(rendezVousId);
        if (examen != null) {
            // Vérification de la disponibilité de la salle
            List<SalleExamen> salles = salleExamenRepositories.findAll();
            Optional<SalleExamen> salleLibre = salles.stream()
                    .filter(salle -> "non".equalsIgnoreCase(salle.getOccupe()) && salle.getTypeExamen().equals(examen.getCategorie()))
                    .filter(salle -> {
                        if (salle.getExamens() != null) {
                            return salle.getExamens().stream()
                                    .allMatch(e -> termineAvant(e, rendezVousId));
                        }
                        return true; // Si pas d'examen dans la salle, elle est libre
                    })
                    .findFirst();

            if (salleLibre.isPresent()) {
                SalleExamen salle = salleLibre.get();
                salle.setOccupe("oui");

                // Assignation de l'examen à la salle
                examen.setIdSalleExamen(salle.getId());

                if (salle.getExamens() == null) {
                    salle.setExamens(new ArrayList<>());
                }
                salle.getExamens().add(examen);
                salleExamenRepositories.save(salle);
                return "Salle d'examen " + salle.getNomSalle() + " assignée à l'examen avec succès.";
            } else {
                return "Erreur : Aucune salle d'examen disponible pour cette catégorie à la date souhaitée.";
            }
        }
        return "Erreur : Examen non trouvé pour le rendez-vous.";
    }


    private String updateSalleExamen(int rendezVousId, Categorie categorieExamen) {
        // salle d'examen catégorie 
        List<SalleExamen> salles = salleExamenRepositories.findAll();
        Optional<SalleExamen> salleLibre = salles.stream()
                .filter(salle -> "non".equalsIgnoreCase(salle.getOccupe()) && salle.getTypeExamen().equals(categorieExamen))
                .filter(salle -> {
                    if (salle.getExamens() != null) {
                        return salle.getExamens().stream()
                                .allMatch(e -> termineAvant(e, rendezVousId));
                    }
                    return true; 
                })
                .findFirst();

        if (salleLibre.isPresent()) {
            SalleExamen salle = salleLibre.get();
            salle.setOccupe("oui");  
            Examen examen = findExamenByRendezVousId(rendezVousId);
            examen.setIdSalleExamen(salle.getId());

            
            if (salle.getExamens() == null) {
                salle.setExamens(new ArrayList<>());
            }
            salle.getExamens().add(examen);

            salleExamenRepositories.save(salle);
            return "Salle d'examen " + salle.getNomSalle() + " assignée à l'examen avec succès.";
        } else {
            return "Erreur : Aucune salle d'examen disponible pour cette catégorie.";
        }
    }

    private boolean termineAvant(Examen examen, int rendezVousId) {
        
        Examen rendezVousExamen = findExamenByRendezVousId(rendezVousId);
        if (rendezVousExamen != null) {
            LocalDateTime examenFin = LocalDateTime.parse(examen.getDateExamen()).plusMinutes(examen.getDureeExamen());
            LocalDateTime rendezVousDebut = LocalDateTime.parse(rendezVousExamen.getDateExamen());
            return examenFin.isBefore(rendezVousDebut);
        }
        return true; 
    }

    private Examen findExamenByRendezVousId(int rendezVousId) {
        return examenRepositories.findAll().stream()
                .filter(examen -> examen.getIdRendezVous() == rendezVousId)
                .findFirst()
                .orElse(null);
    }




    private void updateExamenCategorie(int rendezVousId, Categorie nouvelleCategorie) {
        Examen examen = findExamenByRendezVousId(rendezVousId);
        if (examen != null) {
            examen.setCategorie(nouvelleCategorie);
            examenRepositories.save(examen); 
        }
    }

    private void updateExamenDuree(int rendezVousId, Categorie nouvelleCategorie) {
        Examen examen = findExamenByRendezVousId(rendezVousId);
        if (examen != null) {
            int nouvelleDuree = 0;
            switch (nouvelleCategorie) {
            case IRM:
            	nouvelleDuree = 4;  
                break;
            case Radiographie:
            	nouvelleDuree = 30;  
                break;
            case Echographie:
            	nouvelleDuree = 15;  
                break;
            case Mammographie:
            	nouvelleDuree = 25;  
                break;
            case Doppler:
            	nouvelleDuree = 35;  
                break;
            case Scanner:
            	nouvelleDuree = 55;  
                break;

        }

            examen.setDureeExamen(nouvelleDuree);
            examenRepositories.save(examen);  
        }
    }




}
