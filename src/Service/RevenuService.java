package Service;

import java.util.List;

import Entities.Revenu;
import Repositories.RevenuRepositories;

public class RevenuService {
	
	 private final RevenuRepositories revenuRepositories = new RevenuRepositories();

	   


	   
	    public List<Revenu> getAllRevenus() {
	        return this.revenuRepositories.findAll();
	    }

	   
	    public String getRevenuById(int id) {
	    Revenu revenu = this.revenuRepositories.findById(id);
	        if (revenu != null) {
	            return ("Revenu trouvé : " + revenu);
	        } else {
	            return ("Aucun revenu trouvé avec l'ID : " + id);
	        }
	    }

	   
	   
	    public String deleteRevenuById(int id) {
	        if (this.revenuRepositories.deleteById(id)) {
	            return("Revenu supprimé avec succès.");
	        } else {
	            return("Aucun revenu trouvé avec l'ID : " + id);
	        }
	    }

	 
	    public String deleteAllRevenus() {
	    this.revenuRepositories.deleteAll();
	        return("Tous les revenus ont été supprimés.");
	    }

	    
	    public String addRevenu(Revenu revenu) {

	        List<Revenu> revenus = revenuRepositories.findAll();

	        int nextId;

	        if (revenus.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = revenus.get(revenus.size() - 1).getId() + 1;
	        }

	        revenu.setId(nextId);
	        revenus.add(revenu);
	        revenuRepositories.saveAll(revenus);
	        return "Revenu ajouté avec succès.";
	    }
	    
	////////
	    
	public String updateRevenu(int id, int champ, Object nouvelleValeur) {
	    List<Revenu> revenus = revenuRepositories.findAll();
	   String msg = "";
	   Revenu revenuTrouve = null;
       for (Revenu revenu : revenus) {
           if (revenu.getId() == id) {
        	   revenuTrouve = revenu;  
               break;  
           }
       }

      
       if (revenuTrouve != null) {
	    
	    
	   for (Revenu revenu : revenus) {
	       if (revenu.getId() == id) {
	            switch (champ) {
	            case 1:
	                if (nouvelleValeur instanceof Float) {
	                	revenu.setMontant((Float) nouvelleValeur);
	                  msg=" La modification du Montant est faite avec succès.";
	                     
	                } else {
	                	msg="Erreur : valeur incorrecte pour le champ 'Montant'.";
	                    
	                }
	                break;
	          
	            case 2:
	                if (nouvelleValeur instanceof String) {
	                	revenu.setDate((String) nouvelleValeur);
	                  msg=" La modification de date de revenu est faite avec succès.";
	                     
	                } else {
	                	msg="Erreur : valeur incorrecte pour le champ de 'date de revenu'.";
	                     
	                }
	                break;
	            case 3:
	                if (nouvelleValeur instanceof String) {
	                	revenu.setSource((String) nouvelleValeur);
	                  msg=" La modification de Source est faite avec succès.";
	                     
	                } else {
	                	msg="Erreur : valeur incorrecte pour le champ 'Source'.";
	                     
	                }
	                break;

	               
	            }

	            revenuRepositories.saveAll(revenus);
	            
	            
	            
	        }}}
	else {
    	msg = "Erreur : Aucun revenu trouvé avec l'ID " + id + ".";
    	
    
   
}
			return msg;
	    
	    
	    
	}

	/////////


}
