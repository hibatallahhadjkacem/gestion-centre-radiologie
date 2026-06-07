package Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Revenu extends DepRev {
    @JsonProperty("source")

	private String source;

	public Revenu() {
	}

	public Revenu(float montant, String date, String source) {
		super(montant, date);
		this.source = source;
	}

	public Revenu(int id, float montant, String date, String source) {
		super(id, montant, date);
		this.source = source;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	@Override
	public String toString() {
		return " ~ Revenu ~ "+super.toString()+" source ~> " + source ;
	}
	
	
	
	
	
}
