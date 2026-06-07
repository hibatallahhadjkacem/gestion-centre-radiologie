package Controleur;

import java.util.List;

import Entities.Technicien;
import IHM.TechnicienIHM;
import Service.TechnicienService;


public class TechnicienControleur {
	TechnicienService technicienService;

	public TechnicienControleur(TechnicienService technicienService) {
		this.technicienService = technicienService;
	}
	public String add() {
		Technicien t=TechnicienIHM.saisie();
		return this.technicienService.addTechnicien(t);		
	}
	//
	public String update(int choix) {
		String msg="";
		if(choix !=7) {
		int id=TechnicienIHM.saisieId();
		
		switch (choix) {
		case 1:
			int objet=TechnicienIHM.saisieCIN();
			msg= this.technicienService.updateTechnicien(id, choix, objet);
			break;
		case 2: 
			String objet2=TechnicienIHM.saisieNom();
			msg= this.technicienService.updateTechnicien(id, choix, objet2);
			break;
			
		case 3:
			String objet3=TechnicienIHM.saisiePrenom();
			msg= this.technicienService.updateTechnicien(id, choix, objet3);
			break;

		case 4:
			String objet4=TechnicienIHM.saisieTel();
			msg= this.technicienService.updateTechnicien(id, choix, objet4);
			break;
		
		case 5:
			float objet5=TechnicienIHM.saisieSalaire();
			msg= this.technicienService.updateTechnicien(id, choix, objet5);
			break;
		case 6:
			String objet6=TechnicienIHM.saisieCompetence();
			msg= this.technicienService.updateTechnicien(id, choix, objet6);
			break;

		}
		}
		return msg;
	}
	
	public String deleteTechnicien() {
		int id=TechnicienIHM.saisieId();
		return this.technicienService.deleteTechnicienById(id);
	}
	
	public String getTechnicien() {
		int id=TechnicienIHM.saisieId();
		return this.technicienService.getTechnicienById(id);
	}
	
	public List<Technicien> getAll() {
		return this.technicienService.getAllTechnicien();
	}
	
	public String deleteAll() {
		return this.technicienService.deleteAllTechnicien();
		
	}
	

	

}
