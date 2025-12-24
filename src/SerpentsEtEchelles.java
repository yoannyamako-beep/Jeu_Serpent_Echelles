import java.util.Random;

public class SerpentsEtEchelles {
	public static void main(String[] args) {
		Joueur joueurCourrant;
		CircularlyLinkedList<Joueur> joueurs = new CircularlyLinkedList<>();

		TableauDeJeu Tableau = new TableauDeJeu();

		boolean finDepartie = false;

		if (args.length == 0) {
			return;
		}

		int nombres_joueurs = 0;
		try {
			nombres_joueurs = Integer.parseInt(args[0]);
			System.out.println("nombre de Joueurs = " + args[0]);
			if (nombres_joueurs < 1 || nombres_joueurs > 6) {
				System.out.println("Entrez un nombre de joueurs entre 1 et 6");
				return;
			}
		} catch (NumberFormatException e) {
			System.out.println("Argument invalide : " + args[0]);
			return;
		}

		// Création des joueurs
		for (int i = 0; i < nombres_joueurs; i++) {
			joueurs.addLast(new Joueur());
			Joueur.compteurDeJoueurs++;
		}

		// Boucle de jeu
		while (!finDepartie) {
			joueurCourrant = joueurs.first();
			System.out.println("Tour de " + joueurCourrant.getNom());

			int de = rouleLeDe();
			System.out.println("Le joueur " + joueurCourrant.getNom() + " lance le dé et obtient: " + de);

			int pos = joueurCourrant.getPosition();
			int posActuelle = pos + de;
			System.out.println("Le joueur " + joueurCourrant.getNom() + " se retrouve à la case: " + posActuelle);

			// Vérification dépassement
			if (posActuelle > 99) {
				int depassement = posActuelle - 99;
				posActuelle = 99 - depassement; // rebond
				System.out.println("Le joueur " + joueurCourrant.getNom() +
						" dépasse la case 99 et rebondit à la case " + posActuelle);
			}

			// Vérification victoire
			if (posActuelle == 99) {
				joueurCourrant.setPosition(99);
				finDepartie = true;
				System.out.println("Le joueur " + joueurCourrant.getNom() + " a gagné !");
				break;
			}

			// Vérification serpents / échelles
			Tuile caseActuelle = Tableau.getTableau()[posActuelle];
			/*System.out.println("DEBUG: tuile[" + posActuelle + "] = " + caseActuelle +
					" isType=" + caseActuelle.isType() +
					" dest=" + caseActuelle.getDestination());*/

			if (caseActuelle.isType()) {
				int destination = caseActuelle.getDestination();
				joueurCourrant.setPosition(destination);
				System.out.println("Le joueur " + joueurCourrant.getNom() + " se retrouve à la case: " + destination);
			} else {
				joueurCourrant.setPosition(posActuelle);
				System.out.println("Le joueur " + joueurCourrant.getNom() + " se retrouve à la case: " + posActuelle);
			}

			// Passage au joueur suivant
			joueurs.rotate();
		}
	}

	public static int rouleLeDe() {
		Random rand = new Random();
		return rand.nextInt(6) + 1;
	}
}
