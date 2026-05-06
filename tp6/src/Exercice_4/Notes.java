package Exercice_4;
import java.util.*;
public class Notes {

	public static void main(String[] args) {
		//1
		Map<String,Double> note = new HashMap();
		//2
		note.put("Ali", 14.5);
		note.put("Sara", 16.0);
		note.put("Yassine", 12.0);
		note.put("khalid", 15.0);
		//3
		System.out.println("La liste des notes:");
		for(Map.Entry<String,Double> T : note.entrySet()) {
		    System.out.println(T.getKey()+": "+T.getValue());
		}
		//4
		System.out.println("La note de etudiant ali :"+note.get("Ali"));
		//5
		note.put("Yassine",13.5);
		//affichage
		System.out.println("Aprer la modification de note:");
		for(Map.Entry<String,Double> T : note.entrySet()) {
		System.out.println(T.getKey()+": "+T.getValue());
		}
		//6
		note.remove("Yassine");
		//affichage
		System.out.println("Aprer la la supprision :");
		for(Map.Entry<String,Double> T : note.entrySet()) {
		System.out.println(T.getKey()+": "+T.getValue());
		}//7
		double Tmoyenne = 0;
		for(Double T : note.values()) {
			Tmoyenne += T/note.size();
		}
		System.out.println("La moyenne generale de la class est: "+Tmoyenne);

	}

}
