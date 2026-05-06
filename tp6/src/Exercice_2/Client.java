package Exercice_2;

public class Client {
	protected int numero ;
	protected String nom;
	public Client(int numero,String nom) {
		this.numero = numero;
		this.nom = nom;
	}
	
	public String toString() {
		return 	numero +"      | "+nom;
	}
	

}
