package Exercice_6;
import java.util.*;
public class bibliothèque{

	public static void main(String[] args) {
		//1
		ArrayList<livre> livre = new ArrayList<>();
		livre.add(new livre("11-11","Java","ali",2026));
		livre.add(new livre("11-10","IA","suaad",2024));
		livre.add(new livre("22-1","anti","rib",2023));
		livre.add(new livre("15-101","3id","lamiss",2022));
		//2
		HashSet<String> categor = new HashSet<>();
		categor.add("Programmation");
		categor.add("IA");
		categor.add("francais");
		categor.add("arabic");
		//3
		Map<String,livre> etudiant = new HashMap<>();
		etudiant.put("Said",livre.get(0));
		etudiant.put("sara",livre.get(1));
		//4
		String serch = "11-11";
		for(livre S : livre) {
			if(S.ISBN.equals(serch)) {
			   System.out.println("Livre: "+S);
			}
		}
		//5
		livre.remove(2);
		//6
		System.out.println("liste des livres");
		for(livre l : livre) {
			System.out.println(l);
		}
        System.out.println("Emprunts :");
	    for (Map.Entry<String, livre> e : etudiant.entrySet()) {
	         System.out.println(e.getKey() + " -> " + e.getValue());
	        }
	}

}
