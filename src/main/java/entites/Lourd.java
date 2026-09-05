package entites;

public class Lourd extends Paquet {
	private float poids ; 
	private String nature ;
	private float valeur ;
	
	public static final FormuleCalcul FORMULE = (p)-> p.avecAccuse ?  ((Lourd)p).poids*p.destination.getTarifKg()+Paquet.supplementAccuse :((Lourd)p).poids*p.destination.getTarifKg();
    Lourd(Client client, Destination destination, String adress, boolean avecAccuse, float poids,
			String nature,float valeur) {
		super(client, destination, adress, avecAccuse);
		this.poids = poids;
		this.nature = nature;
		this.valeur = valeur;

	}
	@Override
	public   float getMontant() {
		return FORMULE.calculer(this);
	}
			
	@Override
	public String toString() {
		return "Lourd [poids=" + poids + ", nature=" + nature + "/" + valeur+"]"+super.toString();
	}

}
