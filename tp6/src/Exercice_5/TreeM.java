package Exercice_5;
import java.util.*;
public class TreeM {

	public static void main(String[] args) {
		//1
		TreeMap<Integer,String> etudiant = new TreeMap<>();
		//2
		etudiant.put(111,"ali");
		etudiant.put(22,"hassan");
		etudiant.put(31,"sofyan");
		etudiant.put(412,"moh");
		etudiant.put(64,"karim");
		etudiant.put(50,"3omar");
		//3
		for(Map.Entry<Integer,String> T : etudiant.entrySet()) {
			System.out.println(T.getKey()+"- " + T.getValue() );
		}
		//4
		System.out.println("premier etudiat: "+etudiant.firstEntry());
		System.out.println("dernier etudiant: "+etudiant.lastEntry());
		//5
		System.out.println("les etudiant de numero > 100:");
		for(Map.Entry<Integer, String> T : etudiant.entrySet()) {
			if(T.getKey() > 100) {
				System.out.println(T.getKey()+"- "+T.getValue());
			}
			
		}

	}

}
