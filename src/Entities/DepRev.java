package Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)

public class DepRev {
    @JsonProperty("id")

	protected int id;
    @JsonProperty("montant")

	protected float montant;
	//private LocalDateTime date;
    @JsonProperty("date")

	protected String date;
	public DepRev() {
		
	}
	public DepRev(float montant, String date) {
		this.montant = montant;
		this.date = date;
	}
	public DepRev(int id, float montant, String date) {
		this.id = id;
		this.montant = montant;
		this.date = date;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public float getMontant() {
		return montant;
	}
	public void setMontant(float montant) {
		this.montant = montant;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return " id ~> " + id + ", montant ~> " + montant + ", date ~> " + date ;
	}
	
	
	
	
	

	
}
