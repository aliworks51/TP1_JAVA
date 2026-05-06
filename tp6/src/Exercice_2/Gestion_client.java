package Exercice_2;
import java.util.LinkedList;
public class Gestion_client {

	public static void main(String[] args) {
		//1
		LinkedList<Client> file = new LinkedList<>();
		file.add(new Client(1,"ali"));
		file.add(new Client(2,"kaerim"));
		file.add(new Client(3,"sofuan"));
		file.add(new Client(4,"hassan"));
		//2
		System.out.println("La file des Client:");
		System.out.println("Nomero | Nom");
		for(Client e:file) {
			System.out.println(e);
		}
		//3
		System.out.println("Premier Client");
		System.out.println(file.get(0));
		//4
		file.add(new Client(5,"MOH"));
		//affichage
		System.out.println("Nomero | Nom");
		for(Client e:file) {
			System.out.println(e);
		}
		//5
		System.out.println("Le client en tete de file:");
		System.out.print(file.getFirst());

	}

}
