<<<<<<< HEAD:Arguments.java
public class Arguments {
	
	 public static void main(String[] args) {
		
		 System.out.println(args[0]);
		 System.out.println(args[1]);
		 System.out.println(args[2]);
		
	 }
	
 }

=======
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
>>>>>>> 1639ed61a22443f6071bff44ebe0e78be77507bb:GestionFacture.java
