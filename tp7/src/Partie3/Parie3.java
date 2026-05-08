package Partie3;

public class Parie3 {
	//7
	 public double lireMontant(String valeur)
	            throws NumberFormatException, IllegalArgumentException {
	        double montant = Double.parseDouble(valeur);
	        if (montant < 0) {
	            throw new IllegalArgumentException("Montant négatif interdit");
	        }
	        return montant;
	    }
	 //8
	    public static void main(String[] args) {
	    	Parie3 p = new Parie3();
	        try {
	            double m = p.lireMontant("aaa");
	            System.out.println("Montant : " + m);
	        } catch (NumberFormatException e) {
	            System.out.println("Erreur : valeur non numérique");
	        } catch (IllegalArgumentException e) {
	            System.out.println("Erreur : montant négatif");
	        }
	    }
	}
