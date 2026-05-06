package Exercice_6;

public class livre {
	protected String ISBN;
	protected String titre;
	protected String auteur;
	protected int annee;
	public livre(String ISBN,String titre,String auteur,int annee) {
		this.ISBN = ISBN;
		this.titre = titre;
		this.auteur = auteur;
		this.annee = annee;
	}
	public String toString() {
		return ISBN + " | " + titre + " | " + auteur + " | " + annee;
	}

}
