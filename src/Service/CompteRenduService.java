package Service;

import java.util.List;

import Entities.CompteRendu;
import Repositories.CompteRenduRepositories;

public class CompteRenduService {
	private CompteRenduRepositories compteRenduRepositories=new CompteRenduRepositories();
	

 
 public List<CompteRendu> getAllCompteRendus() {
        
        return this.compteRenduRepositories.findAll();
    }
 
    public String getCompteRenduById(int id) {
    	CompteRendu compteRendu = this.compteRenduRepositories.findById(id);
        if (compteRendu != null) {
            return ("Compte-rendu trouvé : " + compteRendu);
        } else {
            return ("Aucun compte-rendu trouvé avec l'ID : " + id);
        }
    }
    
    public String deleteCompteRenduById(int id) {
        if (this.compteRenduRepositories.deleteById(id)) {
            return("Compte-rendu supprimé avec succès.");
        } else {
            return("Aucun compte-rendu trouvé avec l'ID : " + id);
        }
    }

  
    public String deleteAllCompteRendus() {
    	this.compteRenduRepositories.deleteAll();
        return("Tous les compte-rendu ont été supprimés.");
    }
    
 
    
    /////////
    
    public String addCompteRendu(CompteRendu compterendu) {

        List<CompteRendu> compteRendu = compteRenduRepositories.findAll();

        int nextId;

        if (compteRendu.isEmpty()) {
            nextId = 1;
        } else {
            nextId = compteRendu.get(compteRendu.size() - 1).getId() + 1;
        }

        compterendu.setId(nextId);
        compteRendu.add(compterendu);
        compteRenduRepositories.saveAll(compteRendu);
        return "Compte-rendu ajouté avec succès.";
    }
    
////////
    
public String updateCompteRendu(int id, int champ, Object nouvelleValeur) {
    List<CompteRendu> compteRendus = compteRenduRepositories.findAll();
   String msg = "";
   CompteRendu compteRenduTrouve = null;
   for (CompteRendu compteRendu : compteRendus) {
       if (compteRendu.getId() == id) {
    	   compteRenduTrouve = compteRendu;  
           break;  
       }
   }

  
   if (compteRenduTrouve != null) {
    
    
   for (CompteRendu compteRendu : compteRendus) {
       if (compteRendu.getId() == id) {
            switch (champ) {
            case 1:
                if (nouvelleValeur instanceof String) {
                	compteRendu.setResultat((String) nouvelleValeur);
                  msg=" La modification du Resultat est faite avec succès.";
                     
                } else {
                	msg="Erreur : valeur incorrecte pour le champ 'Resultat'.";
                    
                }
                break;
          
            case 2:
                if (nouvelleValeur instanceof String) {
                	compteRendu.setDateCompteRendu((String) nouvelleValeur);
                  msg=" La modification de date de compte-rendu est faite avec succès.";
                     
                } else {
                	msg="Erreur : valeur incorrecte pour le champ 'de date de compte-rendu'.";
                     
                }
                break;
            case 3:
            	compteRendu.setIdMedcin((int) nouvelleValeur); 
                    msg=" La modification d'ID medecin est faite avec succès.";

                break;
            case 4:
            	compteRendu.setIdPatient((int) nouvelleValeur); 
                    msg=" La modification d'ID patient est faite avec succès.";

                break;
               
            }

            compteRenduRepositories.saveAll(compteRendus);
            
            
            
        }}}
else {
	msg = "Erreur : Aucun compte-rendu trouvé avec l'ID " + id + ".";
	


}
		return msg;
    
    
    
}

/////////
 
    


}
