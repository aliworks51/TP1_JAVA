package Partie1;

public class Erreurs {

	    // 1
	    public static double effectuerPaiement(double montant, double solde) {
	        if (montant <= 0) {
	            throw new IllegalArgumentException("Montant invalide");
	        }
	        if (montant > solde) {
	            throw new ArithmeticException("Solde insuffisant");
	        }
	        return solde - montant;
	    }
	    //2
	    public static void main(String[] args) {
	        double solde = 1000;
	        try {
	            double nouveauSolde = effectuerPaiement(2000, solde);
	            System.out.println("Nouveau solde : " + nouveauSolde);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Erreur : montant invalide");
	        } catch (ArithmeticException e) {
	            System.out.println("Erreur : solde insuffisant");
	        //3
	        } finally {
	            System.out.println("Fin de la transaction");
	        }
	    }
	

}
