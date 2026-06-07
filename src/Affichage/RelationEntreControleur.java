package Affichage;

import Controleur.CompteRenduControleur;
import Controleur.DepenseControleur;
import Controleur.DossierControleur;
import Controleur.ExamenControleur;
import Controleur.MedecinPrescripteurControleur;
import Controleur.MedecinRadiologueControleur;
import Controleur.PatientControleur;
import Controleur.RendezVousControleur;
import Controleur.RevenuControleur;
import Controleur.SalleExamenControleur;
import Controleur.TechnicienControleur;
import IHM.IHMMENU;
import Service.CompteRenduService;
import Service.DepenseService;
import Service.DossierService;
import Service.ExamenService;
import Service.MedecinPrescripteurService;
import Service.MedecinRadiologueService;
import Service.PatientService;
import Service.RendezVousService;
import Service.RevenuService;
import Service.SalleExamenService;
import Service.TechnicienService;

public class RelationEntreControleur {
	///////
	public static void prog(int choix) {
		int r;
		//
		//
		switch (choix) {
		case 1: 
			r=IHMMENU.aff(" Patient");
			PatientControleur p=new PatientControleur(new PatientService());
			
			//
			switch(r) {
			case 1:
				System.out.println( p.add());
				p.associerDosPat();
				p.associerRendPat();
				p.associercptPat();
				
				break;
			case 2:
				System.out.println(p.deletePatient());
				break;
			case 3:
				choix=IHMMENU.menuUpdate();
				System.out.println(p.update(choix));
				if (choix == 7) {
					IHMMENU.progPrincipal();
				}
				break;
			case 4:
				System.out.println(p.getPatient());
				break;
			case 5:
				System.out.println(p.deleteAll());
				break;
			case 6:
				System.out.println("Liste des patients :");
				System.out.println(p.getAll());
				break;
			}
			//
			break;
		case 2: 
			MedecinPrescripteurControleur medp=new MedecinPrescripteurControleur(new MedecinPrescripteurService());
			r=IHMMENU.aff(" Medecin Prescripteur");
			//
			switch(r) {
			case 1:
				System.out.println( medp.add());
				medp.associerDosPat();
				
				
				break;
			case 2:
				System.out.println(medp.deleteMedecinPrescripteur());
				break;
			case 3:
				choix=IHMMENU.menuUpdatemed();
				System.out.println(medp.update(choix));
				if (choix == 6) {
					IHMMENU.progPrincipal();
				}
				break;
			case 4:
				System.out.println(medp.getMedecinPrescripteur());
				break;
			case 5:
				System.out.println(medp.deleteAll());
				break;
			case 6:
				System.out.println("Liste des MedecinPrescripteur :");
				System.out.println(medp.getAll());
				break;
			}
			//
			break;
		case 3: 
			MedecinRadiologueControleur medr=new MedecinRadiologueControleur(new MedecinRadiologueService());
			ExamenControleur e2=new ExamenControleur(new ExamenService());

			r=IHMMENU.aff(" Medecin Radiologue");
			//
			switch(r) {
			case 1:
				System.out.println( medr.add());
				medr.associerCptMed();
				e2.associermedEx();
				
				
				break;
			case 2:
				System.out.println(medr.deleteMedecinRadiologue());
				break;
			case 3:
				choix=IHMMENU.menuUpdate();
				System.out.println(medr.update(choix));
				e2.associermedEx();
				if (choix == 6) {
					IHMMENU.progPrincipal();
				}
				break;
			case 4:
				System.out.println(medr.getMedecinRadiologue());
				break;
			case 5:
				System.out.println(medr.deleteAll());
				break;
			case 6:
				System.out.println("Liste des Medecin Radiologues :");
				System.out.println(medr.getAll());
				break;
			}
			//
			break;
		case 4: 
			TechnicienControleur t=new TechnicienControleur(new TechnicienService());
			ExamenControleur e3=new ExamenControleur(new ExamenService());

			r=IHMMENU.aff(" Technicien");
			//
			switch(r) {
			case 1:
				System.out.println( t.add());
				e3.associertechEx();
				break;
			case 2:
				System.out.println(t.deleteTechnicien());
				break;
			case 3:
				choix=IHMMENU.menuUpdatetech();
				System.out.println(t.update(choix));
				e3.associertechEx();
				if (choix == 7) {
					IHMMENU.progPrincipal();
				}
				break;
			case 4:
				System.out.println(t.getTechnicien());
				break;
			case 5:
				System.out.println(t.deleteAll());
				break;
			case 6:
				System.out.println("Liste des MedecinPrescripteur :");
				System.out.println(t.getAll());
				break;
			}
			//
			break;
		case 5: 
			RendezVousControleur re=new RendezVousControleur(new RendezVousService());
			PatientControleur p3=new PatientControleur(new PatientService());
			r=IHMMENU.aff(" Rendez-vous");
			//
			switch(r) {
			case 1:
				System.out.println( re.add());
				p3.associerRendPat();
				
				break;
			case 2:
				System.out.println(re.deletRendezVous());
				break;
			case 3:
				choix=IHMMENU.menuUpdaterend();
				System.out.println(re.update(choix));
				p3.associerRendPat();
				if (choix == 7) {
					IHMMENU.progPrincipal();
				}
				break;
			case 4:
				System.out.println(re.getRendezVous());
				break;
			case 5:
				System.out.println(re.deleteAll());
				break;
			case 6:
				System.out.println("Liste des rendez-vous :");
				System.out.println(re.getAll());
				break;
			}
			
			//
			break;
		case 6: 
			r=IHMMENU.aff(" Dossier");
			DossierControleur dos=new DossierControleur(new DossierService());
			PatientControleur p2=new PatientControleur(new PatientService());
			MedecinPrescripteurControleur medp2=new MedecinPrescripteurControleur(new MedecinPrescripteurService());
			//
			switch(r) {
			case 1:
				System.out.println( dos.add());
				p2.associerDosPat();
				medp2.associerDosPat();
				
				break;
			case 2:
				System.out.println(dos.deleteDossier());
				break;
			case 3:
				choix=IHMMENU.menuUpdateDossier();
				System.out.println(dos.update(choix));
				p2.associerDosPat();
				medp2.associerDosPat();
				if (choix == 4) {
					IHMMENU.progPrincipal();
				}
				
				break;
				
			case 4:
				System.out.println(dos.getDossier());
				break;
			case 5:
				System.out.println(dos.deleteAll());
				break;
			case 6:
				System.out.println(dos.getAll());
				break;
			}
			//
			break;
		case 7: 
			CompteRenduControleur c=new CompteRenduControleur(new CompteRenduService());
			MedecinRadiologueControleur medr2=new MedecinRadiologueControleur(new MedecinRadiologueService());
			PatientControleur p4=new PatientControleur(new PatientService());
			r=IHMMENU.aff(" Compte-rendu");
			//
			switch(r) {
			case 1:
				System.out.println( c.add());
				medr2.associerCptMed();
				p4.associercptPat();
				break;
			case 2:
				System.out.println(c.deleteCompteRendu());
				break;
			case 3:
				choix=IHMMENU.menuUpdateCompteRendu();
				System.out.println(c.update(choix));
				medr2.associerCptMed();
				p4.associercptPat();
				if (choix == 5) {
					IHMMENU.progPrincipal();
				}
				
				break;
				
			case 4:
				System.out.println(c.getCompteRendu());
				break;
			case 5:
				System.out.println(c.deleteAll());
				break;
			case 6:
				System.out.println(c.getAll());
				break;
			}
			//
			break;
		case 8: 
			ExamenControleur e=new ExamenControleur(new ExamenService());
			r=IHMMENU.aff(" Examen");
			//
			switch(r) {
			case 1:
				System.out.println( e.add());
				e.associermedEx();
				e.associertechEx();
				break;
			case 2:
				System.out.println(e.deleteExamen());
				break;
			case 3:
				choix=IHMMENU.menuUpdateExamen();
				System.out.println(e.update(choix));
				if (choix == 6) {
					IHMMENU.progPrincipal();
				}
				
				break;
				
			case 4:
				System.out.println(e.getExamen());
				break;
			case 5:
				System.out.println(e.deleteAll());
				break;
			case 6:
				System.out.println(e.getAll());
				break;
			}
			//
			break;
		case 9: 
			SalleExamenControleur se=new SalleExamenControleur(new SalleExamenService());
			r=IHMMENU.aff("e Salle Examen");
			//
			switch(r) {
			case 1:
				System.out.println( se.add());
				break;
			case 2:
				System.out.println(se.deletSalleExamen());
				break;
			case 3:
				choix=IHMMENU.menuUpdateSalleExamen();
				System.out.println(se.update(choix));
				if (choix == 3) {
					IHMMENU.progPrincipal();
				}
				
				break;
				
			case 4:
				System.out.println(se.getSalleExamen());
				break;
			case 5:
				System.out.println(se.deleteAll());
				break;
			case 6:
				System.out.println(se.getAll());
				break;
			}
			//
			break;
		case 10:
			DepenseControleur dep=new DepenseControleur(new DepenseService());
			r=IHMMENU.aff("e Depense");
			//
			switch(r) {
			case 1:
				System.out.println( dep.add());

				break;
			case 2:
				System.out.println(dep.deleteDepense());
				break;
			case 3:
				choix=IHMMENU.menuUpdateDep();
				System.out.println(dep.update(choix));

				if (choix == 4) {
					IHMMENU.progPrincipal();
				}
				
				break;
				
			case 4:
				System.out.println(dep.getDepense());
				break;
			case 5:
				System.out.println(dep.deleteAll());
				break;
			case 6:
				System.out.println(dep.getAll());
				break;
			}
			//
			break;
		case 11: 
			RevenuControleur rev=new RevenuControleur(new RevenuService());
			r=IHMMENU.aff(" Revenu");
			//
			switch(r) {
			case 1:
				System.out.println( rev.add());

				break;
			case 2:
				System.out.println(rev.deleteRevenu());
				break;
			case 3:
				choix=IHMMENU.menuUpdateRev();
				System.out.println(rev.update(choix));

				if (choix == 4) {
					IHMMENU.progPrincipal();
				}
				
				break;
				
			case 4:
				System.out.println(rev.getRevenu());
				break;
			case 5:
				System.out.println(rev.deleteAll());
				break;
			case 6:
				System.out.println(rev.getAll());
				break;
			}
			//
			
			//
			break;
		case 12:
			RevenuControleur rev2=new RevenuControleur(new RevenuService());
			DepenseControleur dep2=new DepenseControleur(new DepenseService());
			System.out.println("Liste des Aspects Financiers :");
			System.out.println("Les Revenu :");
			System.out.println(rev2.getAll());
			System.out.println("Les depense :");
			System.out.println(dep2.getAll());
			
	}
		

		
}

}
