package personnages;

public class Samourai extends Humain{
	private String seigneur;
	private int niveauTraitrise = 0;
	
	public Samourai(String seigneur, String nom, String boisson, int argent) {
		super(nom, boisson, argent);
		this.seigneur = seigneur;
	}

	@Override
	public void direBonjour() {
	    super.direBonjour();
	    System.out.println(parler("Je suis fier de servir le seigneur " + seigneur + "."));
	}
	
	public void boire(String boisson) {
		System.out.println(parler("Qu'est-ce que je vais choisir comme boisson ? Tiens je vais prendre " + boisson + "."));
	}
}
