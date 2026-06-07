package Controleur;

import java.util.List;
import java.util.Locale.Category;

import Entities.Categorie;
import Entities.RendezVous;
import IHM.RendezVousIHM;
import Service.RendezVousService;

public class RendezVousControleur {
	RendezVousService rendezVousService;

	public RendezVousControleur(RendezVousService rendezVousService) {
		this.rendezVousService = rendezVousService;
	}
	public String add() {
		RendezVous r=RendezVousIHM.saisie();
		return this.rendezVousService.addRendezVous(r);		
	}
	//
	public String update(int choix) {
		String msg="";
		if(choix !=4) {
		int id=RendezVousIHM.saisieId();
		
		switch (choix) {
		case 1:
			String objet=RendezVousIHM.saisieDate();
			msg= this.rendezVousService.updateRendezVousId(id, choix, objet);
			break;
		case 2: 
			int objet2=RendezVousIHM.saisieidPatient();
			msg= this.rendezVousService.updateRendezVousId(id, choix, objet2);
			break;
			
		case 3:
			Categorie objet3=RendezVousIHM.saisieExamen();
			msg= this.rendezVousService.updateRendezVousId(id, choix, objet3);
			break;
			
		

		}
		}
		return msg;
	}
	
	public String deletRendezVous() {
		int id=RendezVousIHM.saisieId();
		return this.rendezVousService.deleteRendezVousById(id);
	}
	
	public String getRendezVous() {
		int id=RendezVousIHM.saisieId();
		return this.rendezVousService.getRendezVousById(id);
	}
	
	public List<RendezVous> getAll() {
		return this.rendezVousService.getAllRendezVous();
	}
	
	public String deleteAll() {
		return this.rendezVousService.deleteAllRendezVous();
		
	}



}
