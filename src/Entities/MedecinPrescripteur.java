package Entities;

import java.util.Arrays;
import java.util.List;

public class MedecinPrescripteur {
	private int id;
	private int CIN;
	private String nom;
	private String prenom;
	private String specialite;
	private String tel;
	private List< Dossier> dossier;
	
	
	
	public MedecinPrescripteur() {

	}

	public MedecinPrescripteur(int cIN, String nom, String prenom, String specialite, String tel) {
		CIN = cIN;
		this.nom = nom;
		this.prenom = prenom;
		this.specialite = specialite;
		this.tel = tel;
	}

	public MedecinPrescripteur(int id, int cIN, String nom, String prenom, String specialite, String tel,
			List<Dossier> dossier) {
		this.id = id;
		CIN = cIN;
		this.nom = nom;
		this.prenom = prenom;
		this.specialite = specialite;
		this.tel = tel;
		this.dossier = dossier;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCIN() {
		return CIN;
	}

	public void setCIN(int cIN) {
		CIN = cIN;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getSpecialite() {
		return specialite;
	}

	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public List<Dossier> getDossier() {
		return dossier;
	}

	public void setDossier(List<Dossier> dossier) {
		this.dossier = dossier;
	}

	@Override
	public String toString() {
		return " ~ MedecinPrescripteur ~  id ~> " + id + ", CIN ~> " + CIN + ", nom ~> " + nom + ", prenom ~> " + prenom
				+ ", specialite ~> " + specialite + ", tel ~> " + tel + ", dossier ~> " + dossier ;
	}
	
	
	

}
