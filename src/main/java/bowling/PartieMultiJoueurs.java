package bowling;

public class PartieMultiJoueurs implements IPartieMultiJoueurs{
	private String[] noms ; 
	private PartieMonoJoueur[] parties; 
	private int courant;
	
	@Override
	public String demarreNouvellePartie(String[] nomsdesjoueurs){
		if (nomsdesjoueurs==null || nomsdesjoueurs.length == 0){
			throw new IllegalArgumentException("il faut au moins un joueur");
		}
		noms = nomsdesjoueurs.clone();
		parties = new PartieMonoJoueur[noms.length];
		for(int i =0; i< noms.length; i++){
			parties[i]=new PartieMonoJoueur();
		}
		courant = 0;
		return prochainTir();
	}
	
	@Override
	public String enregistreLancer(int nombreDeQuillesAbattues) {
		if(noms==null){
			throw new IllegalStateException("La partie n'est pas démarrée");
		}
		boolean rejoue = parties[courant].enregistreLancer(nombreDeQuillesAbattues);
		if(!rejoue){
			courant=(courant+1)% noms.length;
		}
		return prochainTir();
	}

	@Override
	public int scorePour(String nomDuJoueur) {
		if (noms != null) {
			for (int i = 0; i < noms.length; i++) {
				if (noms[i].equals(nomDuJoueur)) {
					return parties[i].score();
				}
			}
		}
		throw new IllegalArgumentException("Joueur inconnu");
	}

	private String prochainTir() {
		PartieMonoJoueur partie = parties[courant];
		if (partie.estTerminee()) {
			return "Partie terminée";
		}
		return "Prochain tir : joueur " + noms[courant]
			+ ", tour n° " + partie.numeroTourCourant()
			+ ", boule n° " + partie.numeroProchainLancer();
	}
	
}