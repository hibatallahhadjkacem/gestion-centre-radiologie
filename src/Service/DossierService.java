package Service;

import java.util.List;

import Entities.Dossier;
import Repositories.DossierRepositories;

public class DossierService {
	private  DossierRepositories dossierRepositories = new DossierRepositories();
	

	 
	 public List<Dossier> getAlldossiers() {
	        
	        return this.dossierRepositories.findAll();
	    }
	 
	    public String getDossierById(int id) {
	        Dossier dossier = this.dossierRepositories.findById(id);
	        if (dossier != null) {
	            return ("Dossier trouvé : " + dossier);
	        } else {
	            return ("Aucun dossier trouvé avec l'ID : " + id);
	        }
	    }
	    
	    public String deleteDossierById(int id) {
	        if (this.dossierRepositories.deleteById(id)) {
	            return("dossier supprimé avec succès.");
	        } else {
	            return("Aucun dossier trouvé avec l'ID : " + id);
	        }
	    }

	  
	    public String deleteAlldossiers() {
	    	this.dossierRepositories.deleteAll();
	        return("Tous les dossiers ont été supprimés.");
	    }
	    

	    
	    public String addDossier(Dossier dossier) {

	        List<Dossier> dossiers = dossierRepositories.findAll();

	        int nextId;

	        if (dossiers.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = dossiers.get(dossiers.size() - 1).getId() + 1;
	        }

	        dossier.setId(nextId);
	        dossiers.add(dossier);
	        dossierRepositories.saveAll(dossiers);
	        return "Dossier ajouté avec succès.";
	    }

	 ////////
	    
	    public String updateDossier(int id, int champ, Object nouvelleValeur) {
	        
	        List<Dossier> dossiers = dossierRepositories.findAll();
	       String msg = "";
	       Dossier dossierTrouve = null;
	       for (Dossier dossier : dossiers) {
	           if (dossier.getId() == id) {
	        	   dossierTrouve = dossier;  
	               break;  
	           }
	       }

	      
	       if (dossierTrouve != null) {
	        
	        for (Dossier dossier : dossiers) {
	            if (dossier.getId() == id) {
	                switch (champ) {
	                case 1:
	                    if (nouvelleValeur instanceof String) {
	                    	dossier.setOrdonnance((String) nouvelleValeur);
	                        msg=" La modification d'ordonnance est faite avec succès.";
	                         
	                    } else {
	                    	msg="Erreur : valeur incorrecte pour le champ 'Ordonnance'.";
	                        
	                    }
	                    break;
	              
	                case 2:
	                	dossier.setIdPatient((int) nouvelleValeur); 
	                        msg=" La modification d'ID patient est faite avec succès.";
	 
	                    break;
	                case 3:
	                	dossier.setIdMedcin((int) nouvelleValeur); 
	                    msg=" La modification d'ID medecin est faite avec succès.";
	 
	                    break;
	                   
	                }

	                dossierRepositories.saveAll(dossiers);
	                
	                
	                
	            }}}
        else {
        	msg = "Erreur : Aucun dossier trouvé avec l'ID " + id + ".";
        	
        
       
    }
			return msg;
	        
	        
	        
	    }

	/////////
	   

}
