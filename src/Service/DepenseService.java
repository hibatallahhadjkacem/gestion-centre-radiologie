package Service;

import java.util.List;

import Entities.Depense;
import Repositories.DepenseRepositories;

public class DepenseService {
	  private final DepenseRepositories depenseRepositories = new DepenseRepositories();

	   


	   
	    public List<Depense> getAllDepenses() {
	        
	        return this.depenseRepositories.findAll();
	    }

	   
	    public String getDepenseId(int id) {
	    Depense depense = this.depenseRepositories.findById(id);
	        if (depense != null) {
	            return ("Depense trouvé : " + depense);
	        } else {
	            return ("Aucun depense trouvé avec l'ID : " + id);
	        }
	    }

	   
	   
	    public String deleteDepenseById(int id) {
	        if (this.depenseRepositories.deleteById(id)) {
	            return("Depense supprimé avec succès.");
	        } else {
	            return("Aucun depense trouvé avec l'ID : " + id);
	        }
	    }

	 
	    public String deleteAllDepenses() {
	    this.depenseRepositories.deleteAll();
	        return("Tous les depenses ont été supprimés.");}

	    
	       public String addDepense(Depense depense) {

	        List<Depense> depenses = depenseRepositories.findAll();

	        int nextId;

	        if (depenses.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = depenses.get(depenses.size() - 1).getId() + 1;
	        }

	        depense.setId(nextId);
	        depenses.add(depense);
	        depenseRepositories.saveAll(depenses);
	        return "Depense ajouté avec succès.";
	    }
	    
	////////
	    
	public String updateDepense(int id, int champ, Object nouvelleValeur) {
	    List<Depense> depenses = depenseRepositories.findAll();
	   String msg = "";
	   Depense depenseTrouve = null;
       for (Depense depense : depenses) {
           if (depense.getId() == id) {
        	   depenseTrouve = depense;  
               break;  
           }
       }

      
       if (depenseTrouve != null) {
	    
	    
	   for (Depense depense : depenses) {
	       if (depense.getId() == id) {
	            switch (champ) {
	            case 1:
	                if (nouvelleValeur instanceof Float) {
	                	depense.setMontant((Float) nouvelleValeur);
	                  msg=" La modification du Montant est faite avec succès.";
	                     
	                } else {
	                	msg="Erreur : valeur incorrecte pour le champ 'Montant'.";
	                    
	                }
	                break;
	          
	            case 2:
	                if (nouvelleValeur instanceof String) {
	                	depense.setDate((String) nouvelleValeur);
	                  msg=" La modification de date de depense est faite avec succès.";
	                     
	                } else {
	                	msg="Erreur : valeur incorrecte pour le champ de 'date de depense'.";
	                     
	                }
	                break;
	            case 3:
	                if (nouvelleValeur instanceof String) {
	                	depense.setDescription((String) nouvelleValeur);
	                  msg=" La modification de Description est faite avec succès.";
	                     
	                } else {
	                	msg="Erreur : valeur incorrecte pour le champ 'Description'.";
	                     
	                }
	                break;

	               
	            }

	            depenseRepositories.saveAll(depenses);
	            
	            
	            
	        }}}
    else {
    	msg = "Erreur : Aucun depense trouvé avec l'ID " + id + ".";
    	
    
   
}
			return msg;
	    
	    
	    
	}

	/////////


}
