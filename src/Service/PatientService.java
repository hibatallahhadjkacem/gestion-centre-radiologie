package Service;

import java.util.List;


import Entities.Patient;

import Repositories.PatientRepositories;

public class PatientService {
    private  PatientRepositories patientRepositories = new PatientRepositories();

    
 

    
    public List<Patient> getAllPatients() {
        return this.patientRepositories.findAll();
    }

    
    public String getPatientById(int id) {
        Patient patient = this.patientRepositories.findById(id);
        if (patient != null) {
            return ("Patient trouvé : " + patient);
        } else {
            return ("Aucun patient trouvé avec l'ID : " + id);
        }
    }


    
    public String deletePatientById(int id) {
        if (this.patientRepositories.deleteById(id)) {
            return("Patient supprimé avec succès.");
        } else {
            return("Aucun patient trouvé avec l'ID : " + id);
        }
    }

  
    public String deleteAllPatients() {
    	this.patientRepositories.deleteAll();
        return("Tous les patients ont été supprimés.");
    }
    //
    public void associerDossiersPatients() {
    	this.patientRepositories.associerDossiersAuxPatients();
    	
    }
    //
    
    public void associerRendezvousPatients() {
    	this.patientRepositories.associerRendezVousAuxPatients();
    	
    }
    
    //
    
    public void associerCpPatient() {
    	this.patientRepositories.associerCompteRendusAuxPatient();
    	
    }
    
    public String addPatient(Patient patient) {

        List<Patient> patients = patientRepositories.findAll();

        int nextId;

        if (patients.isEmpty()) {
            nextId = 1;
        } else {
            nextId = patients.get(patients.size() - 1).getId() + 1;
        }

        patient.setId(nextId);
        patients.add(patient);
        patientRepositories.saveAll(patients);
        return "Patient ajouté avec succès.";
    }
    
    ////////
    
    public String updatePatient(int id, int champ, Object nouvelleValeur) {
       
        List<Patient> patients = patientRepositories.findAll();
       String msg = "";
       Patient patientTrouve = null;
       for (Patient patient : patients) {
           if (patient.getId() == id) {
        	   patientTrouve = patient;  
               break;  
           }
       }

      
       if (patientTrouve != null) {
        
        
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                
                switch (champ) {
                case 1:
                        patient.setCIN((int) nouvelleValeur); 
                        msg=" La modification du cin est faite avec succès.";
 
                    break;
                   case 2:
                        if (nouvelleValeur instanceof String) {
                            patient.setNom((String) nouvelleValeur);
                            msg=" La modification du nom est faite avec succès.";
                             
                        } else {
                        	msg="Erreur : valeur incorrecte pour le champ 'nom'.";
                            
                        }
                        break;
                   case 3:
                       if (nouvelleValeur instanceof String) {
                           patient.setPrenom((String) nouvelleValeur);
                           msg=" La modification du prenom est faite avec succès.";
                            
                       } else {
                       	msg="Erreur : valeur incorrecte pour le champ 'prenom'.";
                           
                       }
                       break;
                    case 4:
                        if (nouvelleValeur instanceof String) {
                            patient.setDateNaissance((String) nouvelleValeur);
                            msg=" La modification de la date de naissance est faite avec succès.";
                            
                        } else {
                            msg="Erreur : valeur incorrecte pour le champ 'date_de_naissance'.";
                            
                        }
                        break;
                    case 5:
                        if (nouvelleValeur instanceof String) {
                            patient.setAdresse((String) nouvelleValeur);
                            msg=" La modification d'adresse est faite avec succès.";
                            
                        } else {
                            msg="Erreur : valeur incorrecte pour le champ 'adresse'.";
                            
                        }
                        break;
                        
                    case 6:
                        if (nouvelleValeur instanceof String) {
                            patient.setTel((String) nouvelleValeur);
                            msg=" La modification de numero de telephone est faite avec succès.";
                            
                        } else {
                            msg="Erreur : valeur incorrecte pour le champ 'numero de telephone'.";
                            
                        }
                        break;
                    
                       
                }

                
                patientRepositories.saveAll(patients);
                
                
                
            }}}
    else {
    	msg = "Erreur : Aucun patient trouvé avec l'ID " + id + ".";
    	
    
   
}
		return msg;
        
        
        
    }

/////////
}
