package Service;

import java.util.List;

import Entities.Technicien;
import Repositories.TechnicienRepositories;



public class TechnicienService {
	
	private final  TechnicienRepositories technicienRepositories=new TechnicienRepositories();


	 

	 public List<Technicien> getAllTechnicien(){

	        return this.technicienRepositories.findAll();

	    }

	 

	  public String getTechnicienById(int id) {

		  Technicien technicien = this.technicienRepositories.findById(id);

	        if (technicien != null) {

	            return ("Technicien trouvé : " + technicien);

	        } else {

	            return ("Aucun technicien  trouvé avec l'ID : " + id);

	        }

	    }

	  

	  public String deleteTechnicienById(int id) {

	        if (this.technicienRepositories.deleteById(id)) {

	            return("Technicien  supprimé avec succès.");

	        } else {

	            return("Aucun technicien  trouvé avec l'ID : " + id);

	        }

	    }

	  

	  public String deleteAllTechnicien() {

	    	this.technicienRepositories.deleteAll();

	        return("Tous les technicien  ont été supprimés.");

	    }


	
	  
	    //
	  
	  public String addTechnicien(Technicien technicien) {

	        List<Technicien> techniciens = technicienRepositories.findAll();

	        int nextId;

	        if (techniciens.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = techniciens.get(techniciens.size() - 1).getId() + 1;
	        }

	        technicien.setId(nextId);
	        techniciens.add(technicien);
	        technicienRepositories.saveAll(techniciens);
	        return "Technicien ajouté avec succès.";
	       
	    }
	    
	    
	 ////////
	    
	  public String updateTechnicien(int id,int choix,Object objet) {
	        
	        List<Technicien> techniciens = technicienRepositories.findAll();
	       String msg = "";
	       Technicien technicienTrouve = null;
	       for (Technicien technicien : techniciens) {
	           if (technicien.getId() == id) {
	               technicienTrouve = technicien;  
	               break;  
	           }
	       }

	      
	       if (technicienTrouve != null) {
	        
	        
	        for (Technicien technicien : techniciens) {
	            if (technicien.getId() == id) {
	                switch (choix) {
	                case 1:
	                	technicien.setCIN((int) objet); 
	                    msg=" La modification du cin est faite avec succès.";
	                    break;
	                   case 2:
	                        if (objet instanceof String) {
	                        	technicien.setNom((String) objet);
	                            msg=" La modification du nom est faite avec succès.";
	                             
	                        } else {
	                        	msg="Erreur : valeur incorrecte pour le champ 'nom'.";
	                            
	                        }
	                        break;
	                   case 3:
	                       if (objet instanceof String) {
	                    	   technicien.setPrenom((String) objet);
	                           msg=" La modification du prenom est faite avec succès.";
	                            
	                       } else {
	                       	msg="Erreur : valeur incorrecte pour le champ 'prenom'.";
	                           
	                       }
	                       break;
	                    case 4:
	                        if (objet instanceof String) {
	                        	technicien.setTel((String) objet);
	                            msg=" La modification de numero de telephone est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'numero de telephone'.";
	                            
	                        }
	                        break;
	                    case 5:
	                        if (objet instanceof Float) {
	                        	technicien.setSalaire((Float) objet);
	                            msg=" La modification du Salaire est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'Salaire'.";
	                            
	                        }
	                        break;
	                    case 6:
	                        if (objet instanceof String) {
	                        	technicien.setCompetence((String) objet);
	                            msg=" La modification de competence est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'Competence'.";
	                            
	                        }
	                    
	                       
	                }

	                technicienRepositories.saveAll(techniciens);
	                
	                
	                
	            }}}
	            else {
	            	msg = "Erreur : Aucun technicien trouvé avec l'ID " + id + ".";
	            	
	            
	           
	        }
			return msg;
	        
			
			
			
	        
	        
	        
	    }

	/////////

}
