package entites;

public class Destination {
	
	private String nom ; 
	private float tarifForfait ; 
	private float tarifKg ;
	
	public Destination(String nom, float tarifForfait, float tarifKg) {
		this.nom = nom;
		this.tarifForfait = tarifForfait;
		this.tarifKg = tarifKg;
	}
	
	public float getTarifForfait() {
		return tarifForfait;
	}
	public float getTarifKg() {
		return tarifKg;
	}
	public String getNom() {
		return nom;
	}

	@Override
	public String toString() {
		return nom + " [forfait=" + tarifForfait + ", tarifKg=" + tarifKg + "]";
	}

}
