package tests;
import java.util.Arrays;
import java.util.function.Predicate;

import entites.*;//!!

public class Test {
	public static void main(String[] args) {
		Destination d1 = new Destination("EuropeNord",30,40);
		Destination d2 = new Destination("TunisieQuest",11,15);
		
		Client c = new Client().setNom("manel").setTel("26523");
		
		Paquet [] tab = new Paquet[3];
		tab[0]=new Fabrique().creerPaquet(10,d1,"sfax",c,"nature",200f,true);
		tab[1]=new Fabrique().creerPaquet(2,d1,"sfax",c,"nature",0,false);
		tab[2]=new Fabrique().creerPaquet(20,d2,"sfax",c,"nature",20,true);

		Arrays.stream(tab)
		.filter(p->p.getMontant()>0 && p instanceof Lourd)
		.forEach(p->System.out.println(p));

		/*
		for(Paquet p : tab) {		
			//if(p.getMontant()>500 && p instanceof Lourd) 
				System.out.println(p);
			
		}
		*/
	}

 
}
