package Partie4;

public class Transactions {
    public double lireTransaction(double[] tab, int index) {
        return tab[index];
    }
    public static void main(String[] args) {
        Transactions t = new Transactions();
        double[] transactions = {100, 200, 300};
        try {
            double valeur = t.lireTransaction(transactions, 0);
            System.out.println("Transaction : " + valeur);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : indice invalide");
        } catch (NullPointerException e) {
            System.out.println("Erreur : tableau non initialisé");
        }
    }
}

