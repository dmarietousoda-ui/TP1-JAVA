public class TestProduit{
	public static void main(String[] args){
		Produit cahier = new Produit("Cahier",1500,4);
		Produit stylo = new Produit("Stylo",500,10);
		double montantcahier = cahier.calculerMontant(cahier.getprixUnitaire(),cahier.getQuantite());
		double montantstylo = stylo.calculerMontant(stylo.getprixUnitaire(),stylo.getQuantite());
		System.out.println("Vous avez acheté un " + cahier.getNom());
		System.out.println("Vous en avez acheté " + cahier.getQuantite());
		System.out.println("Il coûte " + cahier.getprixUnitaire());
		System.out.println("Vous devez payé" + montantcahier);
		System.out.println("Vous avez acheté un " + stylo.getNom());
		System.out.println("Vous en avez acheté " + stylo.getQuantite());
		System.out.println("Il coûte " + stylo.getprixUnitaire());
		System.out.println("Vous devez payé " + montantstylo);
	}
}
