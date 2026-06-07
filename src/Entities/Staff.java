package Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonIgnoreProperties(ignoreUnknown = true)






public class Staff {

	
    @JsonProperty("id")
    private int id;
    
    @JsonProperty("CIN")
    private int CIN;
    
    @JsonProperty("nom")
    private String nom;
    
    @JsonProperty("prenom")
    private String prenom;
    
    @JsonProperty("tel")
    private String tel;
    
    @JsonProperty("salaire")
    private float salaire;
    

	
	
	public Staff() {
	}
	
	

	public Staff(int cIN, String nom, String prenom, String tel, float salaire) {
		CIN = cIN;
		this.nom = nom;
		this.prenom = prenom;
		this.tel = tel;
		this.salaire = salaire;
	
	}
	


	public Staff(int id, int cIN, String nom, String prenom, String tel, float salaire) {
		this.id = id;
		CIN = cIN;
		this.nom = nom;
		this.prenom = prenom;
		this.tel = tel;
		this.salaire = salaire;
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
	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}

	public float getSalaire() {
		return salaire;
	}

	public void setSalaire(float salaire) {
		this.salaire = salaire;
	}
	
	





	@Override
	public String toString() {
		return " id ~> " + id + ", CIN ~> " + CIN + ", nom ~> " + nom + ", prenom ~> " + prenom + ", tel ~> " + tel
				+ ", salaire ~> " + salaire ;
	}




	
	
	
	
}
