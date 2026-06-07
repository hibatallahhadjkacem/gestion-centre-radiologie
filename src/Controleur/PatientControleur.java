package Controleur;

import java.util.List;

import Entities.Patient;
import IHM.PatientIHM;
import Service.PatientService;

public class PatientControleur {
	PatientService patientService;

	public PatientControleur(PatientService patientService) {
		this.patientService = patientService;
	}
	
	public String add() {
		Patient p=PatientIHM.saisie();
		return this.patientService.addPatient(p);		
	}
	//
	public String update(int choix) {
		String msg="";
		if(choix !=7) {
		int id=PatientIHM.saisieId();
		
		switch (choix) {
		case 1:
			int objet=PatientIHM.saisieCIN();
			msg= this.patientService.updatePatient(id, choix, objet);
			break;
		case 2: 
			String objet2=PatientIHM.saisieNom();
			msg= this.patientService.updatePatient(id, choix, objet2);
			break;
			
		case 3:
			String objet3=PatientIHM.saisiePrenom();
			msg= this.patientService.updatePatient(id, choix, objet3);
			break;
			
		case 4:
			String objet4=PatientIHM.saisieDate();
			msg= this.patientService.updatePatient(id, choix, objet4);
			break;
		case 5:
			String objet5=PatientIHM.saisieAdresse();
			msg= this.patientService.updatePatient(id, choix, objet5);
			break;
		case 6:
			String objet6=PatientIHM.saisieTel();
			msg= this.patientService.updatePatient(id, choix, objet6);
			break;

		}
		}

		return msg;
	}
	
	public String deletePatient() {
		int id=PatientIHM.saisieId();
		return this.patientService.deletePatientById(id);
	}
	
	public String getPatient() {
		int id=PatientIHM.saisieId();
		return this.patientService.getPatientById(id);
	}
	
	public List<Patient> getAll() {
		return this.patientService.getAllPatients();
	}
	
	public String deleteAll() {
		return this.patientService.deleteAllPatients();
		
	}
	
    public void associerDosPat() {
    	this.patientService.associerDossiersPatients();
    	
    }
    
    public void associerRendPat() {
    	this.patientService.associerRendezvousPatients();
    	
    }
    
    public void associercptPat() {
    	this.patientService.associerCpPatient();
    	
    }

}
