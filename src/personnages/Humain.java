package personnages;

public class Humain {
	private static final int MEMOIRE_MAX = 30;

	private String nom;
	private String boisson;
	protected int argent;
	protected int nbConnaissance;
	protected Humain[] memoire;

	public Humain(String nom, String boisson, int argent) {
		super();
		this.nom = nom;
		this.boisson = boisson;
		this.argent = argent;
		this.nbConnaissance = 0;
		this.memoire = new Humain[MEMOIRE_MAX];
	}

	public String getNom() {
		return nom;
	}

	public int getArgent() {
		return argent;
	}

	protected String parler(String texte) {
		return "(" + nom + ") - " + texte;
	}

	public void direBonjour() {
		System.out.println(parler("Bonjour ! Je m\'appelle " + nom + " et j'aime boire du " + boisson + "."));
		;
	}

	public void boire() {
		System.out.println(parler("Mmmm, un bon verre de " + boisson + "! GLOUPS !"));
	}

	public void acheter(String bien, int prix) {
		if (argent >= prix) {
			System.out.println(parler(
					"J\'ai " + argent + " en poche. Je vais pouvoir m'offrir " + bien + " à " + prix + " sous."));
			perdreArgent(prix);
		} else {
			System.out.println(parler("Je n\'ai plus que " + argent + " en poche. Je ne peux même pas m'offrir " + bien
					+ " à " + prix + " sous."));
		}
	}

	protected void gagnerArgent(int sommeGagnee) {
		argent += sommeGagnee;
	}

	protected void perdreArgent(int sommePerdue) {
		argent -= sommePerdue;
	}

	public void faireConnaissanceAvec(Humain humain) {
		direBonjour();
		humain.repondre(this);
		memoriser(humain);
	}

	private void memoriser(Humain humain) {
	    if (nbConnaissance < MEMOIRE_MAX) {
	        memoire[nbConnaissance] = humain;
	        nbConnaissance = nbConnaissance + 1;
	    } else {
	        for (int i = 0; i < MEMOIRE_MAX - 1; i++) {
	            memoire[i] = memoire[i + 1];
	        }
	        memoire[MEMOIRE_MAX - 1] = humain;
	    }
	}

	private void repondre(Humain humain) {
		direBonjour();
		memoriser(humain);
	}

	public void listerConnaissance() {
		if (nbConnaissance == 0) {
			System.out.println(parler("Je ne connais personne :'("));
		} else {
			System.out.print(parler("Je connais beaucoup de monde : "));

			for (int i = 0; i < nbConnaissance; i++) {
				Humain h = memoire[i];

				if (i < nbConnaissance - 1) {
					System.out.print(h.nom + ", ");
				} else {
					System.out.println(h.nom + ".");
				}
			}
		}
	}

}