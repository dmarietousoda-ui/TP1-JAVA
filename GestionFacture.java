public class GestionFacture {
	public static void main(String[] args) {
		String nomProduit = args[0];
		int Quantite = Integer.parseInt(args[2]);
		double Prix = Double.parseDouble(args[1]);
		double PrixTotal = Quantite * Prix;
		System.out.println("Le produit acheté est un " + nomProduit);	
			System.out.println("Il coûte " + Prix + " à l unité");
			System.out.println("Le client en a pris " + Quantite);
				System.out.println("Le total est de " + PrixTotal);
				
	}
}
