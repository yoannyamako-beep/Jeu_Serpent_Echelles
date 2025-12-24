
public class Joueur {

	public static int compteurDeJoueurs =0;
	private  int  nom;
	private int position;

	Joueur(){
		this.nom= compteurDeJoueurs;
		this.position =0;
		System.out.println("Ajout du joueur " + nom);
	}


	int getNom() {

		return this.nom;
	}


	public int getPosition() {
		return this.position;
	}


	public void setPosition(int position) {
		this.position= position;
	}

	@Override
	public String toString(){
		return "Joueur"+nom;
	}

}
