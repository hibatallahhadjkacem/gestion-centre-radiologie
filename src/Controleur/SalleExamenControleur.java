package Controleur;

import java.util.List;

import Entities.Categorie;
import Entities.SalleExamen;
import IHM.SalleExamenIHM;
import Service.SalleExamenService;

public class SalleExamenControleur {
	SalleExamenService salleExamenService;

	public SalleExamenControleur(SalleExamenService salleExamenService) {
		this.salleExamenService = salleExamenService;
	}
	public String add() {
		SalleExamen s=SalleExamenIHM.saisie();
		return this.salleExamenService.addSalleExamen(s);		
	}
	//
	public String update(int choix) {
		String msg="";
		if(choix !=3) {
		int id=SalleExamenIHM.saisieId();
		
		switch (choix) {
		case 1:
			String objet=SalleExamenIHM.saisieNomSalle();
			msg= this.salleExamenService.updateSalleExamen(id, choix, objet);
			break;
		case 2:
			Categorie objet2=SalleExamenIHM.saisieExamen();
			msg= this.salleExamenService.updateSalleExamen(id, choix, objet2);
			break;

		}
		}
		return msg;
	}
	
	public String deletSalleExamen() {
		int id=SalleExamenIHM.saisieId();
		return this.salleExamenService.deleteSalleExamenById(id);
	}
	
	public String getSalleExamen() {
		int id=SalleExamenIHM.saisieId();
		return this.salleExamenService.getSalleExamenId(id);
	}
	
	public List<SalleExamen> getAll() {
		return this.salleExamenService.getAllSalleExamens();
	}
	
	public String deleteAll() {
		return this.salleExamenService.deleteAllSalleExamens();
		
	}



}
