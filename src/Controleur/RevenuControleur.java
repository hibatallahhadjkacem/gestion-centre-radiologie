package Controleur;

import java.util.List;

import Entities.Revenu;
import IHM.RevenuIHM;
import Service.RevenuService;

public class RevenuControleur {
	RevenuService revenuService;

	public RevenuControleur(RevenuService revenuService) {
		this.revenuService = revenuService;
	}
	public String add() {
		Revenu r=RevenuIHM.saisie();
		return this.revenuService.addRevenu(r);		
	}
	

	
	public String deleteRevenu() {
		int id=RevenuIHM.saisieId();
		return this.revenuService.deleteRevenuById(id);
	}
	
	public String getRevenu() {
		int id=RevenuIHM.saisieId();
		return this.revenuService.getRevenuById(id);
	}
	
	public List<Revenu> getAll() {
		return this.revenuService.getAllRevenus();
	}
	
	public String deleteAll() {
		return this.revenuService.deleteAllRevenus();
		
	}
	
	public String update(int choix) {
		String msg="";
		if(choix !=4) {
		int id=RevenuIHM.saisieId();
		
		switch (choix) {
		case 1:
			float objet=RevenuIHM.saisieMontant();
			msg= this.revenuService.updateRevenu(id, choix, objet);
			break;
		case 2:
			String objet2=RevenuIHM.saisieDate();
			msg= this.revenuService.updateRevenu(id, choix, objet2);
			break;
			
		case 3:
			String objet3=RevenuIHM.saisieSource();
			msg= this.revenuService.updateRevenu(id, choix, objet3);
			break;

		}

		}
		return msg;}

}
