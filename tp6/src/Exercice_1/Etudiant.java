package Exercice_1;

public class Etudiant {
	protected int Id;
	protected String nom;
	protected double moyenne;
	public Etudiant(int Id,String nom,double moyenne){
		this.nom = nom;
		this.Id = Id;
		this.moyenne = moyenne;
	}
	public String toString() {
		return Id+" | " + nom +" | " + moyenne;	
	}
	public boolean rech(String nom) {
		return this.nom.equals(nom);
	}

}
