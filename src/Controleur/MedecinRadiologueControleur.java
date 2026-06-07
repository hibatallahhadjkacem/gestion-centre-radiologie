package Controleur;

import java.util.List;

import Entities.MedecinRadiologue;
import IHM.MedecinRadiologueIHM;
import Service.MedecinRadiologueService;

public class MedecinRadiologueControleur {
	MedecinRadiologueService medecinRadiologueService;

	public MedecinRadiologueControleur(MedecinRadiologueService medecinRadiologueService) {
		this.medecinRadiologueService = medecinRadiologueService;
	}
	public String add() {
		MedecinRadiologue m=MedecinRadiologueIHM.saisie();
		return this.medecinRadiologueService.addMedecinRadiologue(m);		
	}
	//
	public String update(int choix) {
		String msg="";
		if(choix !=6) {
		int id=MedecinRadiologueIHM.saisieId();
		
		switch (choix) {
		case 1:
			int objet=MedecinRadiologueIHM.saisieCIN();
			msg= this.medecinRadiologueService.updateMedecinRadiologue(id, choix, objet);
			break;
		case 2: 
			String objet2=MedecinRadiologueIHM.saisieNom();
			msg= this.medecinRadiologueService.updateMedecinRadiologue(id, choix, objet2);
			break;
			
		case 3:
			String objet3=MedecinRadiologueIHM.saisiePrenom();
			msg= this.medecinRadiologueService.updateMedecinRadiologue(id, choix, objet3);
			break;

		case 4:
			String objet4=MedecinRadiologueIHM.saisieTel();
			msg= this.medecinRadiologueService.updateMedecinRadiologue(id, choix, objet4);
			break;
		
		case 5:
			float objet5=MedecinRadiologueIHM.saisieSalaire();
			msg= this.medecinRadiologueService.updateMedecinRadiologue(id, choix, objet5);
			break;


		}
		}

		return msg;
	}
	
	public String deleteMedecinRadiologue() {
		int id=MedecinRadiologueIHM.saisieId();
		return this.medecinRadiologueService.deleteMedecinRadiologueById(id);
	}
	
	public String getMedecinRadiologue() {
		int id=MedecinRadiologueIHM.saisieId();
		return this.medecinRadiologueService.getMedecinRadiologueById(id);
	}
	
	public List<MedecinRadiologue> getAll() {
		return this.medecinRadiologueService.getAllMedecinRadiologue();
	}
	
	public String deleteAll() {
		return this.medecinRadiologueService.deleteAllMedecinRadiologue();
		
	}
	
    public void associerCptMed() {
    	this.medecinRadiologueService.associerCpMedecin();
    	
    }
	

}
