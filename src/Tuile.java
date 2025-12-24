public class Tuile {

	private int position;      // de 0 à 99, la position
	private boolean type;      // false = normale, true = serpent ou échelle
	private int destination;   // 0 si tuile normale, sinon destination du serpent/échelle

	// Constructeur
	public Tuile(int position) {
		this.position = position;
		this.type = false;        // par défaut, la tuile est normale
		this.destination = 0;    // pas de destination
	}

	public int getPosition() {
		return this.position;
	}

	// Définir une tuile spéciale (serpent ou échelle)
	public void makeSpecialType(int destination) {
		this.type = true;
		this.destination = destination;
	}

	// Vérifie si la tuile est spéciale
	public boolean isType() {
		return this.type;
	}

	public int getDestination() {
		return this.destination;
	}

	public void setDestination(int destination) {
		this.destination = destination;
		this.type = true;
	}

	@Override
	public String toString() {
		if (type) {
			return "Tuile " + position + " -> " + destination;
		} else {
			return "Tuile " + position;
		}
	}
}