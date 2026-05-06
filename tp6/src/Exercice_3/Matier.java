package Exercice_3;
import java.util.*;
public class Matier {

	public static void main(String[] args) {
		//1
		Set<String> matier = new HashSet<>();
		matier.add("Math");
		matier.add("Machine learning");
		matier.add("Web");
		matier.add("English");
		matier.add("Java");
		matier.add("Java");
		//4
		Set<String> set = new HashSet<>(matier);
		if(set.size() == matier.size()) {
			System.out.println("Aucun doublon");
		}
		//3
		System.out.println(matier);
		//4
		Set<String> tree = new TreeSet<>(matier);
		//5
		Iterator<String> T =  tree.iterator();
		while(T.hasNext()) {
			System.out.println(T.next());
		}
		

	}

}
