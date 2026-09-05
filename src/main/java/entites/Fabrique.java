package entites;

public class Fabrique {

	   public  Paquet creerPaquet(float poids ,  Destination destination, String adress, Client client, String nature , float valeur,boolean avecAccuse) {
        if (poids> 2) {
       return new Lourd(client, destination, adress, avecAccuse , poids,nature,valeur);
}  else {
     return new Leger(client, destination,adress, avecAccuse);
}
}
	

}
