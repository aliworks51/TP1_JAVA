package Exercice_1;
import java.util.*;
public class Gestion {

	public static void main(String[] args) {
		
		//1
		ArrayList<Etudiant> list = new ArrayList<>();
		list.add(new Etudiant(1,"ali",16));
		list.add(new Etudiant(2,"khald",16));
		list.add(new Etudiant(3,"sara",14.5));
		list.add(new Etudiant(4,"saad",13));
		list.add(new Etudiant(5,"nadya",12));
		//2
		System.out.println("La list des etudiant:");
		for(Etudiant e : list) {
			System.out.println(e);
		}
		//3
		String nomRech = "sad";
		boolean exist = false;

		for(Etudiant e : list) {

			if(e.rech(nomRech)) {
				exist = true;
				break;
			}
		}

		if(exist) {
			System.out.println(nomRech + " exist");
		}else {
			System.out.println(nomRech + " no exist");
		}
		//4
		for(Etudiant e : list) {
			if(e.Id==5) {
				list.remove(e);
				break;
			}
		}
		//pour verifier la suppresion
		System.out.println("La list aprer la supprision:");
		for(Etudiant e : list) {
			System.out.println(e);
		}
		//5
		for(int i=0;i<list.size();i++) {
			for(int j=i+1;j<list.size();j++) {
				if(list.get(i).moyenne > list.get(j).moyenne) {
					Etudiant temp = list.get(i);
					list.set(i, list.get(j));
					list.set(j, temp);
				}
			}
		}
		//affichage
		System.out.println("La list trie:");
		for(Etudiant e : list) {
			System.out.println(e);
		}
		//6
		double max =0;
		for(int i=0;i<list.size();i++) {
			if(list.get(i).moyenne > max) {
				max = list.get(i).moyenne;
			}
		}
		//affichage
		System.out.println("Les etudiant ayant la meilleur moyenne:");
		for(Etudiant e :list) {
			if(e.moyenne == max) {
				System.out.println(e);
			}
		}
		
	}

}
