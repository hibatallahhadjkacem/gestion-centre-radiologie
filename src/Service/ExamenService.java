package Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import Entities.Categorie;
import Entities.Examen;
import Entities.SalleExamen;
import Repositories.ExamenRepositories;
import Repositories.SalleExamenRepositories;

public class ExamenService {
	

    private ExamenRepositories examenRepository = new ExamenRepositories(); 
    private SalleExamenRepositories salleExamenRepository = new SalleExamenRepositories();
    
 

   
    public List<Examen> getAllExamen() {
        return this.examenRepository.findAll();
    }

   
    public String getExamenById(int id) {
    	Examen examen = this.examenRepository.findById(id);
        if (examen != null) {
            return ("Rendez-Vous trouvé : " + examen);
        } else {
            return ("Aucun rendez-vous trouvé avec l'ID : " + id);
        }
    }

   
   
    public String deleteExamenById(int id) {
        if (this.examenRepository.deleteById(id)) {
            return("Rendez-Vous supprimé avec succès.");
        } else {
            return("Aucun rendez-vous trouvé avec l'ID : " + id);
        }
    }

 
    public String deleteAllExamen() {
    this.examenRepository.deleteAll();
        return("Tous les rendez-vous ont été supprimés.");
    }  
    
    public void associertechExamen() {
    	this.examenRepository.associerTechniciensAuxExamen();
    	
    }
    
    public void associermedExamen() {
    	this.examenRepository.associerMedecinsRadiologuesAuxExamen();
    	
    }
    

    
    ////////////////////////////////
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public String addExamen(Examen examen) {
        if (examen.getDateExamen() == null || examen.getDureeExamen() <= 0) {
            return "Erreur : La date ou la durée de l'examen est invalide.";
        }

        List<Examen> examens = examenRepository.findAll();
        if (examens == null) {
            examens = new ArrayList<>();
        }

        for (Examen existingExam : examens) {
            if (existingExam.getDateExamen() != null &&
                existingExam.getDateExamen().equals(examen.getDateExamen())) {
                return "Impossible d'ajouter : Un rendez-vous existe déjà pour cette date et heure.";
            }
        }

        List<SalleExamen> salles = salleExamenRepository.findAll();
        if (salles == null) {
            salles = new ArrayList<>();
        }

        //  salle compatible libre
        Optional<SalleExamen> salleLibre = salles.stream()
                .filter(salle -> "non".equalsIgnoreCase(salle.getOccupe()) && salle.getTypeExamen().equals(examen.getCategorie()))  
                .findFirst();// Verif type d'examen

        if (salleLibre.isPresent()) {
            SalleExamen salle = salleLibre.get();
            salle.setOccupe("oui");
            if (salle.getExamens() == null) {
                salle.setExamens(new ArrayList<>());
            }
            salle.getExamens().add(examen);  
            examen.setIdSalleExamen(salle.getId());  
            
            int nextId = examens.stream().mapToInt(Examen::getId).max().orElse(0) + 1;
            examen.setId(nextId); 

            examens.add(examen);  

            salleExamenRepository.saveAll(salles);
            examenRepository.saveAll(examens);
            return "Examen ajouté avec succès ! Salle " + salle.getNomSalle() + " assignée.";
        }

        //  salle compatible occup
        for (SalleExamen salle : salles) {
            if (salle.getExamens() == null) {
                salle.setExamens(new ArrayList<>());
            }

            if (salle.getTypeExamen().equals(examen.getCategorie())) { // Verif type 
                boolean conflit = salle.getExamens().stream()
                        .anyMatch(e -> {
                            try {
                                LocalDateTime debut1 = LocalDateTime.parse(e.getDateExamen(), formatter);
                                LocalDateTime fin1 = debut1.plusMinutes(e.getDureeExamen());
                                LocalDateTime debut2 = LocalDateTime.parse(examen.getDateExamen(), formatter);
                                LocalDateTime fin2 = debut2.plusMinutes(examen.getDureeExamen());

                                return (debut1.isBefore(fin2) && fin1.isAfter(debut2));
                            } catch (Exception ex) {
                                return true; 
                            }
                        });

                if (!conflit) {
                    salle.getExamens().add(examen);
                    examen.setIdSalleExamen(salle.getId());

                    int nextId = examens.stream().mapToInt(Examen::getId).max().orElse(0) + 1;
                    examen.setId(nextId); 

         
                    examens.add(examen);  

                  
                    salleExamenRepository.saveAll(salles);
                    examenRepository.saveAll(examens);
                    return "Examen ajouté avec succès ! Salle " + salle.getNomSalle() + " assignée après vérification.";
                }
            }
        }

        return "Aucune salle compatible disponible pour ce type d'examen. Veuillez changer la date, l'heure ou le type d'examen.";
    }


	///////////////

    //////////////
    public String updateExamenById(int id, int champ, Object nouvelleValeur) {

        Examen examen = examenRepository.findById(id);
        List<SalleExamen> salles = salleExamenRepository.findAll();
        String msg = "";

        if (examen == null) {
            return "Erreur : Aucun examen trouvé avec l'ID spécifié.";
        }

        switch (champ) {
            case 1:

                if (nouvelleValeur instanceof Categorie) {
                    Categorie nouvelleCategorie = (Categorie) nouvelleValeur;

                    // Si la catégorie change il faut vérifier que la nouvelle salle est disponible
                    if (!examen.getCategorie().equals(nouvelleCategorie)) {
                        boolean salleLibre = false;

                        // Chercher une salle compatible avec la nouvelle catégorie et libre
                        for (SalleExamen salle : salles) {
                            if (salle.getTypeExamen().equals(nouvelleCategorie) && "non".equalsIgnoreCase(salle.getOccupe())) {
                                
                                boolean conflit = salle.getExamens().stream().anyMatch(e -> {
                                    try {
                                        LocalDateTime debut1 = LocalDateTime.parse(e.getDateExamen(), formatter);
                                        LocalDateTime fin1 = debut1.plusMinutes(e.getDureeExamen());
                                        LocalDateTime debut2 = LocalDateTime.parse(examen.getDateExamen(), formatter);
                                        LocalDateTime fin2 = debut2.plusMinutes(examen.getDureeExamen());
                                        return debut1.isBefore(fin2) && fin1.isAfter(debut2);
                                    } catch (Exception ex) {
                                        return true;
                                    }
                                });

                                if (!conflit) {
 
                                    salleLibre = true;
                                    examen.setIdSalleExamen(salle.getId());
                                    salle.setOccupe("oui"); 
                                    break;
                                }
                            }
                        }

                        if (!salleLibre) {
                            return "Erreur : Aucune salle libre pour la catégorie " + nouvelleCategorie + " à cette date.";
                        }
                    }

                    examen.setCategorie(nouvelleCategorie);
                    msg = "La modification de la catégorie a été effectuée avec succès.";
                } else {
                    return "Erreur : valeur incorrecte pour le champ 'Catégorie'.";
                }
                break;

            case 2:
                if (nouvelleValeur instanceof String) {
                    String nouvelleDate = (String) nouvelleValeur;

                    // Verif la disponibilité de la salle actuelle à la nouvelle date
                    boolean salleDisponible = false;
                    SalleExamen salleActuelle = salleExamenRepository.findById(examen.getIdSalleExamen());


                    for (Examen existingExamen : salleActuelle.getExamens()) {
                        try {
                            LocalDateTime debut1 = LocalDateTime.parse(existingExamen.getDateExamen(), formatter);
                            LocalDateTime fin1 = debut1.plusMinutes(existingExamen.getDureeExamen());
                            LocalDateTime debut2 = LocalDateTime.parse(nouvelleDate, formatter);
                            LocalDateTime fin2 = debut2.plusMinutes(examen.getDureeExamen());

                            if (debut1.isBefore(fin2) && fin1.isAfter(debut2)) {
                                salleDisponible = false;
                                break;
                            } else {
                                salleDisponible = true;
                            }
                        } catch (Exception e) {
                            return "Erreur : Date invalide.";
                        }
                    }

                    // salle n'est pas disponible, chercher autre  de meme type
                    if (!salleDisponible) {
                        boolean salleLibreTrouvee = false;
                        for (SalleExamen salle : salles) {
                            if (salle.getTypeExamen().equals(examen.getCategorie()) && "non".equalsIgnoreCase(salle.getOccupe())) {
                                boolean conflit = salle.getExamens().stream()
                                        .anyMatch(e -> {
                                            try {
                                                LocalDateTime debut1 = LocalDateTime.parse(e.getDateExamen(), formatter);
                                                LocalDateTime fin1 = debut1.plusMinutes(e.getDureeExamen());
                                                LocalDateTime debut2 = LocalDateTime.parse(nouvelleDate, formatter);
                                                LocalDateTime fin2 = debut2.plusMinutes(examen.getDureeExamen());

                                                return (debut1.isBefore(fin2) && fin1.isAfter(debut2));
                                            } catch (Exception ex) {
                                                return true;
                                            }
                                        });

                                if (!conflit) {
                                    salleLibreTrouvee = true;
                                    examen.setIdSalleExamen(salle.getId());
                                    salle.setOccupe("oui"); 
                                    break;
                                }
                            }
                        }

                        if (!salleLibreTrouvee) {
                            return "Erreur : Aucune salle de type " + examen.getCategorie() + " disponible à cette date.";
                        }
                    }

                    examen.setDateExamen(nouvelleDate);
                    msg = "La modification de la date de l'examen a été effectuée avec succès.";
                } else {
                    return "Erreur : valeur incorrecte pour le champ 'date d'examen'.";
                }
                break;

            case 3:
                if (nouvelleValeur instanceof Integer) {
                    int nouvelleSalleId = (Integer) nouvelleValeur;

                    boolean salleLibre = false;
                    for (SalleExamen salle : salles) {
                        if (salle.getId() == nouvelleSalleId) {
                            // Verif la salle est compatible avec la catégorie 
                            if (!salle.getTypeExamen().equals(examen.getCategorie())) {
                                return "Erreur : La salle sélectionnée n'est pas compatible avec le type d'examen.";
                            }

                            // Verif des conflits d'horaire
                            boolean conflit = salle.getExamens().stream()
                                    .anyMatch(e -> {
                                        try {
                                            LocalDateTime debut1 = LocalDateTime.parse(e.getDateExamen(), formatter);
                                            LocalDateTime fin1 = debut1.plusMinutes(e.getDureeExamen());
                                            LocalDateTime debut2 = LocalDateTime.parse(examen.getDateExamen(), formatter);
                                            LocalDateTime fin2 = debut2.plusMinutes(examen.getDureeExamen());

                                            return (debut1.isBefore(fin2) && fin1.isAfter(debut2));
                                        } catch (Exception ex) {
                                            return true;
                                        }
                                    });

                            if (!conflit) {
                                salleLibre = true;
                                examen.setIdSalleExamen(nouvelleSalleId);
                                msg = "La modification de la salle d'examen a été effectuée avec succès.";
                                break;
                            }
                        }
                    }

                    if (!salleLibre) {
                        return "Erreur : La salle spécifiée est occupée à la nouvelle date ou n'est pas compatible avec l'examen.";
                    }
                } else {
                    return "Erreur : valeur incorrecte pour le champ 'ID Salle Examen'.";
                }
                break;

            case 4:
                if (nouvelleValeur instanceof Integer) {
                    examen.setDureeExamen((Integer) nouvelleValeur);
                    msg = "La modification de la durée de l'examen a été effectuée avec succès.";
                } else {
                    return "Erreur : valeur incorrecte pour le champ 'Durée d'examen'.";
                }
                break;


        }


        examenRepository.saveAll(examenRepository.findAll());
        salleExamenRepository.saveAll(salles); 
        
        return msg;
    }

    }
