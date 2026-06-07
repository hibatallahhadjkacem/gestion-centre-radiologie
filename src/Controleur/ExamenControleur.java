package Controleur;


import java.util.List;
import java.util.Locale.Category;

import Entities.Categorie;
import Entities.Examen;
import IHM.ExamenIHM;
import Service.ExamenService;

public class ExamenControleur {
	ExamenService examenService;

	public ExamenControleur(ExamenService examenService) {
		this.examenService = examenService;
	}
	
	public String add() {
		Examen e=ExamenIHM.saisie();
		return this.examenService.addExamen(e);		
	}
	

	
	public String deleteExamen() {
		int id=ExamenIHM.saisieId();
		return this.examenService.deleteExamenById(id);
	}
	
	public String getExamen() {
		int id=ExamenIHM.saisieId();
		return this.examenService.getExamenById(id);
	}
	
	public List<Examen> getAll() {
		return this.examenService.getAllExamen();
	}
	
	public String deleteAll() {
		return this.examenService.deleteAllExamen();
		
	}
	
	public String update(int choix) {
		String msg="";
		if(choix !=5) {
		int id=ExamenIHM.saisieId();
		
		switch (choix) {
		case 1:
			Categorie objet=ExamenIHM.saisieExamen();
			msg= this.examenService.updateExamenById(id, choix, objet);
			break;
		case 2:
			String objet2=ExamenIHM.saisieDate();
			msg= this.examenService.updateExamenById(id, choix, objet2);
			break;
			
		case 3:
			int objet3=ExamenIHM.saisieidSalleExamen();
			msg= this.examenService.updateExamenById(id, choix, objet3);
			break;
		case 4:
			long objet4=ExamenIHM.saisiedureeExamen();
			msg= this.examenService.updateExamenById(id, choix, objet4);
			break;
			


		}

		}
		return msg;}
	
    public void associertechEx() {
    	this.examenService.associertechExamen();
    	
    }
    
    public void associermedEx() {
    	this.examenService.associermedExamen();
    	
    }
    

	

	
}
