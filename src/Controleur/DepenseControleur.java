package Controleur;

import java.util.List;

import Entities.Depense;
import IHM.DepenseIHM;
import Service.DepenseService;

public class DepenseControleur {
	DepenseService depenseService;

	public DepenseControleur(DepenseService depenseService) {
		this.depenseService = depenseService;
	}
	public String add() {
		Depense d=DepenseIHM.saisie();
		return this.depenseService.addDepense(d);		
	}
	

	
	public String deleteDepense() {
		int id=DepenseIHM.saisieId();
		return this.depenseService.deleteDepenseById(id);
	}
	
	public String getDepense() {
		int id=DepenseIHM.saisieId();
		return this.depenseService.getDepenseId(id);
	}
	
	public List<Depense> getAll() {
		return this.depenseService.getAllDepenses();
	}
	
	public String deleteAll() {
		return this.depenseService.deleteAllDepenses();
		
	}
	
	public String update(int choix) {
		String msg="";
		if(choix !=4) {
		int id=DepenseIHM.saisieId();
		
		switch (choix) {
		case 1:
			float objet=DepenseIHM.saisieMontant();
			msg= this.depenseService.updateDepense(id, choix, objet);
			break;
		case 2:
			String objet2=DepenseIHM.saisieDate();
			msg= this.depenseService.updateDepense(id, choix, objet2);
			break;
			
		case 3:
			String objet3=DepenseIHM.saisieDescription();
			msg= this.depenseService.updateDepense(id, choix, objet3);
			break;

		}

		}
		return msg;}


}
