package entites;

public class Client {
	@Override
	public String toString() {
		return "Client [nom=" + nom + ", tel=" + tel + "]";
	}
	private String nom ; 
	private String tel ;
	public Client setNom(String nom) {
		this.nom = nom;
		return this ; 
		
	}
	public Client setTel(String tel) {
		this.tel = tel;
		return this ; 
	} 
	

}
