package Service;

import java.util.List;

import Entities.Categorie;
import Entities.SalleExamen;

import Repositories.SalleExamenRepositories;

public class SalleExamenService {
	
	  private final SalleExamenRepositories salleExamenRepositories = new SalleExamenRepositories();

	   


	   
	    public List<SalleExamen> getAllSalleExamens() {
	        return this.salleExamenRepositories.findAll();
	    }

	   
	    public String getSalleExamenId(int id) {
	    SalleExamen salleExamen = this.salleExamenRepositories.findById(id);
	        if (salleExamen != null) {
	            return ("Salle Examen trouvé : " + salleExamen);
	        } else {
	            return ("Aucun salle examen trouvé avec l'ID : " + id);
	        }
	    }

	   
	   
	    public String deleteSalleExamenById(int id) {
	        if (this.salleExamenRepositories.deleteById(id)) {
	            return("Salle examen supprimé avec succès.");
	        } else {
	            return("Aucun salle examen trouvé avec l'ID : " + id);
	        }
	    }

	 
	    public String deleteAllSalleExamens() {
	    this.salleExamenRepositories.deleteAll();
	        return("Tous les salles examens ont été supprimés.");
	    }
	   
	    
	    //////////
	    public String addSalleExamen(SalleExamen sexamen) {
	        List<SalleExamen> sexamens =salleExamenRepositories.findAll();
	        String msg = "";

	        int nextId;
	        if (sexamens.isEmpty()) {
	            nextId = 1;
	        } else {
	            nextId = sexamens.get(sexamens.size() - 1).getId() + 1;
	        }
	        sexamen.setId(nextId);


	        if (sexamen.getExamens() == null || sexamen.getExamens().isEmpty()) {
	            sexamen.setOccupe("non");  
	        } else {
	            sexamen.setOccupe("oui");  
	        }

	        
	        sexamens.add(sexamen);

	        
	        salleExamenRepositories.saveAll(sexamens);

	        msg = "SalleExamen ajouté avec succès.";
	        return msg;
	    }
	    

	    
	////////
	    
	    public String updateSalleExamen(int id,int choix,Object nouvelleValeur) {
	      List<SalleExamen> salleexamens = salleExamenRepositories.findAll();
	     String msg = "";
	     SalleExamen SalleExamenTrouve = null;
	       for (SalleExamen salleExamen : salleexamens) {
	           if (salleExamen.getId() == id) {
	        	   SalleExamenTrouve = salleExamen;  
	               break;  
	           }
	       }

	      
	       if (SalleExamenTrouve != null) {
	        
	      
	      
	     for (SalleExamen sexamen : salleexamens) {
	         if (sexamen.getId() == id) {
	              switch (choix) {
	              case 1:
	                  if (nouvelleValeur instanceof String) {
	                	  sexamen.setNomSalle((String) nouvelleValeur);
	                    msg=" La modification de date de rendez-vous est faite avec succès.";
	                       
	                  } else {
	                  	msg="Erreur : valeur incorrecte pour le champ 'de date de rendez-vous'.";
	                      
	                  }
	                  break;
	              case 2:
	                	 sexamen.setTypeExamen((Categorie) nouvelleValeur);
	                    msg=" La modification de type d'examen de cette salle est faite avec succès.";
	                       

	                  break;
	            

	                 
	              }

	              salleExamenRepositories.saveAll(salleexamens);
	              
	              
	              
	          }}}
           else {
           	msg = "Erreur : Aucun salle Examen trouvé avec l'ID " + id + ".";
           	
           
          
       }
			return msg;
	      
	      
	      
	  }


}
