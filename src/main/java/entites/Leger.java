package entites;

public class Leger extends Paquet {

	public static final FormuleCalcul FORMULE =(p) -> p.avecAccuse ?  p.destination.getTarifForfait()+Paquet.supplementAccuse :   p.destination.getTarifForfait();

	Leger(Client client, Destination destination, String adress, boolean avecAccuse) {
		super(client, destination, adress, avecAccuse);
	} 
	
	@Override
	public   float getMontant() {
		return FORMULE.calculer(this);
	}
	@Override
	public String toString() {
		return "leger"+super.toString();
	}
		
	
	
	

}
