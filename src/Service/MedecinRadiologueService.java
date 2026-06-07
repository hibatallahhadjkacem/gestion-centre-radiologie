package Service;


import java.util.List;



import Entities.MedecinRadiologue;
import Repositories.MedecinRadiologueRepositories;

public class MedecinRadiologueService {

	private final  MedecinRadiologueRepositories medecinRadiologuerepositories = new MedecinRadiologueRepositories();

	

	

	

	 

	 public List<MedecinRadiologue> getAllMedecinRadiologue(){

	        return this.medecinRadiologuerepositories.findAll();

	    }

	 

	  public String getMedecinRadiologueById(int id) {

		  MedecinRadiologue medecinRadiologue = this.medecinRadiologuerepositories.findById(id);

	        if (medecinRadiologuerepositories != null) {

	            return ("Medecin radiologue trouvé : " + medecinRadiologue);

	        } else {

	            return ("Aucun medecin radiologue trouvé avec l'ID : " + id);

	        }

	    }

	  

	  public String deleteMedecinRadiologueById(int id) {

	        if (this.medecinRadiologuerepositories.deleteById(id)) {

	            return("Medecin radiologue supprimé avec succès.");

	        } else {

	            return("Aucun medecin radiologue trouvé avec l'ID : " + id);

	        }

	    }

	  

	  public String deleteAllMedecinRadiologue() {

	    	this.medecinRadiologuerepositories.deleteAll();

	        return("Tous les medecins radiologues ont été supprimés.");

	    }


	
	  
	    //
	    
	    public void associerCpMedecin() {
	    	this.medecinRadiologuerepositories.associerCompteRendusAuxMedecinRadiologues();
	    	
	    }
	    
	    public String addMedecinRadiologue(MedecinRadiologue medecinRadiologue) {

	        List<MedecinRadiologue> medecinRadiologues = medecinRadiologuerepositories.findAll();

	        int nextId;

	        if (medecinRadiologues.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = medecinRadiologues.get(medecinRadiologues.size() - 1).getId() + 1;
	        }

	        medecinRadiologue.setId(nextId);
	        medecinRadiologues.add(medecinRadiologue);
	        medecinRadiologuerepositories.saveAll(medecinRadiologues);
	        return "Medecin Radiologue ajouté avec succès.";
	    }
	    
	    
	 ////////
	    
	    public String updateMedecinRadiologue(int id, int champ, Object nouvelleValeur) {
	        
	        List<MedecinRadiologue> medecinRadiologues = medecinRadiologuerepositories.findAll();
	       String msg = "";
	       MedecinRadiologue medecinRadiologueTrouve = null;
	       for (MedecinRadiologue medecinRadiologue : medecinRadiologues) {
	           if (medecinRadiologue.getId() == id) {
	        	   medecinRadiologueTrouve = medecinRadiologue;  
	               break;  
	           }
	       }

	      
	       if (medecinRadiologueTrouve != null) {
	        
	        
	        for (MedecinRadiologue medecinRadiologue : medecinRadiologues) {
	            if (medecinRadiologue.getId() == id) {
	                switch (champ) {
	                case 1:
	                	medecinRadiologue.setCIN((int) nouvelleValeur); 
	                        msg=" La modification du cin est faite avec succès.";
	 
	                    break;
	                   case 2:
	                        if (nouvelleValeur instanceof String) {
	                        	medecinRadiologue.setNom((String) nouvelleValeur);
	                            msg=" La modification du nom est faite avec succès.";
	                             
	                        } else {
	                        	msg="Erreur : valeur incorrecte pour le champ 'nom'.";
	                            
	                        }
	                        break;
	                   case 3:
	                       if (nouvelleValeur instanceof String) {
	                    	   medecinRadiologue.setPrenom((String) nouvelleValeur);
	                           msg=" La modification du prenom est faite avec succès.";
	                            
	                       } else {
	                       	msg="Erreur : valeur incorrecte pour le champ 'prenom'.";
	                           
	                       }
	                       break;
	                    case 4:
	                        if (nouvelleValeur instanceof String) {
	                        	medecinRadiologue.setTel((String) nouvelleValeur);
	                            msg=" La modification de numero de telephone est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'numero de telephone'.";
	                            
	                        }
	                        break;
	                    case 5:
	                        if (nouvelleValeur instanceof Float) {
	                        	medecinRadiologue.setSalaire((Float) nouvelleValeur);
	                            msg=" La modification du setSpecialite est faite avec succès.";
	                            
	                        } else {
	                            msg="Erreur : valeur incorrecte pour le champ 'setSpecialite'.";
	                            
	                        }
	                        break;

	                    
	                       
	                }

	                medecinRadiologuerepositories.saveAll(medecinRadiologues);
	                
	                
	                
	            }}}
        else {
        	msg = "Erreur : Aucun medecin Radiologue trouvé avec l'ID " + id + ".";
        	
        
       
    }
			return msg;
	        
	        
	        
	    }

	/////////
	   

	  

}