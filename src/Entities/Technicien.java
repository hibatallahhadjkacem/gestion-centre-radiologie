package Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Technicien extends Staff {
	@JsonProperty("competence")
	private String competence;
	@JsonProperty("idExamen")
	private int idExamen;

	public Technicien() {
	}
	
	

	public Technicien(int id, int cIN, String nom, String prenom, String tel, float salaire, String competence,int idExamen) {
		super(id, cIN, nom, prenom, tel, salaire);
		this.competence = competence;
		this.idExamen=idExamen;
	}
	
	

	public Technicien(int cIN, String nom, String prenom, String tel, float salaire, String competence,int idExamen) {
		super(cIN, nom, prenom, tel, salaire);
		this.competence = competence;
		this.idExamen=idExamen;
	}



	public int getIdExamen() {
		return idExamen;
	}



	public void setIdExamen(int idExamen) {
		this.idExamen = idExamen;
	}



	public String getCompetence() {
		return competence;
	}

	public void setCompetence(String competence) {
		this.competence = competence;
	}

	@Override
	public String toString() {
		return " ~ Technicien ~"+super.toString()+" competence ~> " + competence +" idExamen ~> " + idExamen;
	}
	
	
	
	

}
