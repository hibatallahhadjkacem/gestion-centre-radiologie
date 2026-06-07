package Entities;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Patient {
	private int id;
	private int CIN;
	private String nom;
	private String prenom;
	//private LocalDate dateNaissance;
	private String dateNaissance;
	private String adresse;
	private String tel;
	private List<RendezVous> rendezVous;
	private List<Dossier> dossiers;
	private List<CompteRendu> compteRendu;

	
	public Patient() {
		
	}
	
	public Patient( int cIN, String nom, String prenom, String dateNaissance, String adresse, String tel) {
		CIN = cIN;
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.adresse = adresse;
		this.tel = tel;
	}

	

	public Patient(int id, int cIN, String nom, String prenom, String dateNaissance, String adresse, String tel,
			List<RendezVous> rendezVous, List<Dossier> dossiers, List<CompteRendu> compteRendu) {
		this.id = id;
		CIN = cIN;
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.adresse = adresse;
		this.tel = tel;
		this.rendezVous = rendezVous;
		this.dossiers = dossiers;
		this.compteRendu = compteRendu;
	}

	public List<CompteRendu> getCompteRendu() {
		return compteRendu;
	}

	public void setCompteRendu(List<CompteRendu> compteRendu) {
		this.compteRendu = compteRendu;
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

	public String getDateNaissance() {
		return dateNaissance;
	}

	public void setDateNaissance(String dateNaissance) {
		this.dateNaissance = dateNaissance;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public List<RendezVous> getRendezVous() {
		return rendezVous;
	}

	public void setRendezVous(List<RendezVous> rendezVous) {
		this.rendezVous = rendezVous;
	}

	public List<Dossier> getDossiers() {
		return dossiers;
	}

	public void setDossiers(List<Dossier> dossiers) {
		this.dossiers = dossiers;
	}

	@Override
	public String toString() {
		return " ~ Patient ~ id ~> " + id + ", CIN ~> " + CIN + ", nom ~> " + nom + ", prenom ~> " + prenom + ", dateNaissance ~> "
				+ dateNaissance + ", adresse ~> " + adresse + ", tel ~> " + tel + ", rendezVous ~> " + rendezVous + ", dossiers ~> "
				+ dossiers + ", compteRendu ~> " + compteRendu ;
	}
	
	
	
	
	
	
}
	
	