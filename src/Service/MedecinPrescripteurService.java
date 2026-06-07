package Service;

import java.util.List;

import Entities.MedecinPrescripteur;
import Repositories.MedecinPrescripteurRepositories;

public class MedecinPrescripteurService {
	
	private final  MedecinPrescripteurRepositories medecinPrescripteurepositories = new MedecinPrescripteurRepositories();


	
	   public List<MedecinPrescripteur> getAllMedecinPrescripteur() {
	       
	       return this.medecinPrescripteurepositories.findAll();
	   }
	   
	   
	   
	   public String getMedecinPrescripteurById(int id) {
	    MedecinPrescripteur medecinPrescripteurepositories = this.medecinPrescripteurepositories.findById(id);
	       if (medecinPrescripteurepositories != null) {
	           return ("Medecin prescripteur trouvé : " + medecinPrescripteurepositories);
	       } else {
	           return ("Aucun medecinPrescripteur trouvé avec l'ID : " + id);
	       }
	   }
	   
	   public String deleteMedecinPrescripteurById(int id) {
	       if (this.medecinPrescripteurepositories.deleteById(id)) {
	           return("Medecin prescripteur supprimé avec succès.");
	       } else {
	           return("Aucun medecinPrescripteur trouvé avec l'ID : " + id);
	       }
	   }
	   
	   public String deleteAllMedecinPrescripteur() {
	    this.medecinPrescripteurepositories.deleteAll();
	       return("Tous les medecinPrescripteurs ont été supprimés.");
	   }
	   

	    
	    public void associerDossiersMedecinPrescripteur() {
	    	this.medecinPrescripteurepositories.associerDossiersAuxMedecinPrescripteurs();
	    	
	    }
	    
	    public String addMedecinPrescripteur(MedecinPrescripteur medecinPrescripteur) {

	        List<MedecinPrescripteur> medecinPrescripteurs = medecinPrescripteurepositories.findAll();

	        int nextId;

	        if (medecinPrescripteurs.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = medecinPrescripteurs.get(medecinPrescripteurs.size() - 1).getId() + 1;
	        }

	        medecinPrescripteur.setId(nextId);
	        medecinPrescripteurs.add(medecinPrescripteur);
	        medecinPrescripteurepositories.saveAll(medecinPrescripteurs);
	        return "MedecinPrescripteur ajouté avec succès.";
	    }
	    
	    ////////
	    
	    public String updateMedecinPrescripteur(int id, int champ, Object nouvelleValeur) {
	       
	        List<MedecinPrescripteur> medecinPrescripteurs = medecinPrescripteurepositories.findAll();
	       String msg = "";
	       MedecinPrescripteur medecinPrescripteurTrouve = null;
	       for (MedecinPrescripteur medecinPrescripteur : medecinPrescripteurs) {
	           if (medecinPrescripteur.getId() == id) {
	        	   medecinPrescripteurTrouve = medecinPrescripteur;  
	               break;  
	           }
	       }

	      
	       if (medecinPrescripteurTrouve != null) {
	        
	        
	        for (MedecinPrescripteur medecinPrescripteur : medecinPrescripteurs) {
	            if (medecinPrescripteur.getId() == id) {
	                
	                switch (champ) {
	                case 1:
	                	medecinPrescripteur.setCIN((int) nouvelleValeur); 
	                        msg=" La modification du cin est faite avec succès.";
	 
	                    break;
	                   case 2:
	                        if (nouvelleValeur instanceof String) {
	                        	medecinPrescripteur.setNom((String) nouvelleValeur);
	                            msg=" La modification du nom est faite avec succès.";
	                             
	                        } else {
	                        	msg="Erreur : valeur incorrecte pour le champ 'nom'.";
	                            
	                        }
	                        break;
	                   case 3:
	                       if (nouvelleValeur instanceof String) {
	                    	   medecinPrescripteur.setPrenom((String) nouvelleValeur);
	                           msg=" La modification du prenom est faite avec succès.";
	                            
	                       } else {
	                       	msg="Erreur : valeur incorrecte pour le champ 'prenom'.";
	                           
	                       }
	                       break;
	                    case 4:
	                        if (nouvelleValeur instanceof String) {
	                        	medecinPrescripteur.setTel((String) nouvelleValeur);
	                            msg=" La modification de numero de telephone est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'numero de telephone'.";
	                            
	                        }
	                        break;
	                    case 5:
	                        if (nouvelleValeur instanceof String) {
	                        	medecinPrescripteur.setSpecialite((String) nouvelleValeur);
	                            msg=" La modification du setSpecialite est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'setSpecialite'.";
	                            
	                        }
	                        break;
	                    
	                       
	                }

	                
	                medecinPrescripteurepositories.saveAll(medecinPrescripteurs);
	                
	                
	                
	            }}}
        else {
        	msg = "Erreur : Aucun medecin Prescripteur trouvé avec l'ID " + id + ".";
        	
        
       
    }
			return msg;
	        
	        
	        
	    }

	/////////
	   
	    
	}



