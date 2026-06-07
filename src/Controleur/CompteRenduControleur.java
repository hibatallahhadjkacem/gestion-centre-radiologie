package Controleur;

import java.util.List;

import Entities.CompteRendu;
import IHM.CompteRenduIHM;
import Service.CompteRenduService;

public class CompteRenduControleur {
	CompteRenduService compteRenduService;

	public CompteRenduControleur(CompteRenduService compteRenduService) {
		this.compteRenduService = compteRenduService;
	}
	
	public String add() {
		CompteRendu c=CompteRenduIHM.saisie();
		return this.compteRenduService.addCompteRendu(c);		
	}
	

	
	public String deleteCompteRendu() {
		int id=CompteRenduIHM.saisieId();
		return this.compteRenduService.deleteCompteRenduById(id);
	}
	
	public String getCompteRendu() {
		int id=CompteRenduIHM.saisieId();
		return this.compteRenduService.getCompteRenduById(id);
	}
	
	public List<CompteRendu> getAll() {
		return this.compteRenduService.getAllCompteRendus();
	}
	
	public String deleteAll() {
		return this.compteRenduService.deleteAllCompteRendus();
		
	}
	
	public String update(int choix) {
		String msg="";
		if(choix !=5) {
		int id=CompteRenduIHM.saisieId();
		
		switch (choix) {
		case 1:
			String objet=CompteRenduIHM.saisieResultat();
			msg= this.compteRenduService.updateCompteRendu(id, choix, objet);
			break;
		case 2:
			String objet2=CompteRenduIHM.saisieDate();
			msg= this.compteRenduService.updateCompteRendu(id, choix, objet2);
			break;
			
		case 3:
			int objet3=CompteRenduIHM.saisieidMedecin();
			msg= this.compteRenduService.updateCompteRendu(id, choix, objet3);
			break;
		case 4:
			int objet4=CompteRenduIHM.saisieidPatient();
			msg= this.compteRenduService.updateCompteRendu(id, choix, objet4);
			break;
			
		
		}

		}
		return msg;}

	}

	



