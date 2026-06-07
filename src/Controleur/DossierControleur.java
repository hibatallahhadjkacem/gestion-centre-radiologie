package Controleur;

import java.util.List;

import Entities.Dossier;
import Entities.Patient;
import IHM.DossierIHM;
import IHM.PatientIHM;
import Service.DossierService;

public class DossierControleur {
	DossierService dossierService;

	public DossierControleur(DossierService dossierService) {
		this.dossierService = dossierService;
	}
	
	public String add() {
		Dossier d=DossierIHM.saisie();
		return this.dossierService.addDossier(d);		
	}
	

	
	public String deleteDossier() {
		int id=DossierIHM.saisieId();
		return this.dossierService.deleteDossierById(id);
	}
	
	public String getDossier() {
		int id=DossierIHM.saisieId();
		return this.dossierService.getDossierById(id);
	}
	
	public List<Dossier> getAll() {
		return this.dossierService.getAlldossiers();
	}
	
	public String deleteAll() {
		return this.dossierService.deleteAlldossiers();
		
	}
	
	//
	public String update(int choix) {
		String msg="";
		if(choix !=4) {
		int id=DossierIHM.saisieId();
		
		switch (choix) {
		case 1:
			String objet=DossierIHM.saisieOrdonnance();
			msg= this.dossierService.updateDossier(id, choix, objet);
			break;
		case 2: 
			int objet2=DossierIHM.saisieidPatient();
			msg= this.dossierService.updateDossier(id, choix, objet2);
			break;
			
		case 3:
			int objet3=DossierIHM.saisieidMedecin();
			msg= this.dossierService.updateDossier(id, choix, objet3);
			break;
			
		
		}

		}
		return msg;}

	}
