package entites;

public abstract class Paquet {
	protected Client client ; 
	protected Destination destination ; 
	protected String adress ; 
	protected boolean avecAccuse; 
	protected  static float supplementAccuse=10 ;
	Paquet(Client client, Destination destination, String adress, boolean avecAccuse) {
		this.client = client;
		this.destination = destination;
		this.adress = adress;
		this.avecAccuse = avecAccuse;
	}
	public static void setSupplementAccuse(float supplementAccuse) {
		Paquet.supplementAccuse = supplementAccuse;
	} 
	public abstract  float getMontant();
	@Override
	public String toString() {
		return "Paquet [client=" + client + ", destination=" + destination + ", adress=" + adress + ", avecAccuse="
				+ avecAccuse + "]";
	}

}
