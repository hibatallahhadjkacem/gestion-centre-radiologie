package Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)


public class Depense extends DepRev {
    @JsonProperty("description")
	private String description;

	public Depense() {
	}

	public Depense(float montant, String description, String date) {
		super(montant, date);
		this.description = description;
	}

	public Depense(int id, float montant, String date, String description) {
		super(id, montant, date);
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return " ~ Depense ~" +super.toString()+"description ~> " + description ;
	}
	
	
}
