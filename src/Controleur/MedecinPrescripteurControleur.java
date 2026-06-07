package Controleur;

import java.util.List;

import Entities.MedecinPrescripteur;
import IHM.MedecinPrescripteurIHM;
import Service.MedecinPrescripteurService;

public class MedecinPrescripteurControleur {
	MedecinPrescripteurService medecinPrescripteurService;

	public MedecinPrescripteurControleur(MedecinPrescripteurService medecinPrescripteurService) {
		this.medecinPrescripteurService = medecinPrescripteurService;
	}
	
	public String add() {
		MedecinPrescripteur m=MedecinPrescripteurIHM.saisie();
		return this.medecinPrescripteurService.addMedecinPrescripteur(m);		
	}
	//
	public String update(int choix) {
		String msg="";
		if(choix !=6) {
		int id=MedecinPrescripteurIHM.saisieId();
		
		switch (choix) {
		case 1:
			int objet=MedecinPrescripteurIHM.saisieCIN();
			msg= this.medecinPrescripteurService.updateMedecinPrescripteur(id, choix, objet);
			break;
		case 2: 
			String objet2=MedecinPrescripteurIHM.saisieNom();
			msg= this.medecinPrescripteurService.updateMedecinPrescripteur(id, choix, objet2);
			break;
			
		case 3:
			String objet3=MedecinPrescripteurIHM.saisiePrenom();
			msg= this.medecinPrescripteurService.updateMedecinPrescripteur(id, choix, objet3);
			break;

		case 4:
			String objet4=MedecinPrescripteurIHM.saisieTel();
			msg= this.medecinPrescripteurService.updateMedecinPrescripteur(id, choix, objet4);
			break;
		
		case 5:
			String objet5=MedecinPrescripteurIHM.saisieSpecialite();
			msg= this.medecinPrescripteurService.updateMedecinPrescripteur(id, choix, objet5);
			break;

		}
		}

		return msg;
	}
	
	public String deleteMedecinPrescripteur() {
		int id=MedecinPrescripteurIHM.saisieId();
		return this.medecinPrescripteurService.deleteMedecinPrescripteurById(id);
	}
	
	public String getMedecinPrescripteur() {
		int id=MedecinPrescripteurIHM.saisieId();
		return this.medecinPrescripteurService.getMedecinPrescripteurById(id);
	}
	
	public List<MedecinPrescripteur> getAll() {
		return this.medecinPrescripteurService.getAllMedecinPrescripteur();
	}
	
	public String deleteAll() {
		return this.medecinPrescripteurService.deleteAllMedecinPrescripteur();
		
	}
	
    public void associerDosPat() {
    	this.medecinPrescripteurService.associerDossiersMedecinPrescripteur();
    	
    }

	
	

}
