public class GestionFacture {
	public static void main(String[] args) {
		String nomProduit = args[0];
		String TypeClient = args[3];
		int Quantite = Integer.parseInt(args[2]);
		double Prix = Double.parseDouble(args[1]);
		double MontantFinal = 0;
		double Remisecommerciale = 0;
		double Remisesupp = 0;
		double RemiseTotal = 0;
         switch(TypeClient){
         case "Standard","standard","fidèle","Fidèle","Premium","premium":
		if(Quantite>0 && Prix>0){
	    	double PrixTotal = Quantite * Prix;
	    	System.out.println("Le produit acheté est un " + nomProduit);	
			System.out.println("Il coûte " + Prix + " à l unité");
			System.out.println("Le client en a pris " + Quantite);
			System.out.println("Le total est de " + PrixTotal);
		    if(Prix<25000){
		    	System.out.println("Pas de remise");
			}else if(Prix>=25000 && Prix<50000){
			    System.out.println("Vous avez droit à une remise de 5%");
			    Remisecommerciale = PrixTotal*0.05;
			}else if(Prix>=50000 && Prix<100000){
				System.out.println("Vous avez droit à une remise de 10%");
				  Remisecommerciale = PrixTotal*0.10;
			}else if(Prix>=100000){
				System.out.println("Vous avez droit à une remise de 15%");
				  Remisecommerciale = PrixTotal*0.15;
			}
			switch(TypeClient){
				case "Standard","standard":
				System.out.println("Pas de remise");
				 Remisesupp = 0;
				 MontantFinal = PrixTotal - Remisecommerciale;
				System.out.println("Votre montant final est de :" + MontantFinal);
				break;
				case "Fidèle","fidèle":
				System.out.println("Vous avez droit à une remise supplémentaire de 5%");
				  Remisesupp = PrixTotal*0.05;
				  RemiseTotal = Remisesupp + Remisecommerciale;
				  MontantFinal = PrixTotal - RemiseTotal;
				 System.out.println("Votre montant final est de : " + MontantFinal);
				break;
				case "Premium","premium":
				System.out.println("Vous avez droit à une remise supplémentaire de 10%");
				 Remisesupp = PrixTotal*0.10;
				 RemiseTotal = Remisesupp + Remisecommerciale;
				  MontantFinal = PrixTotal - RemiseTotal;
				   System.out.println("Votre montant final est de : " + MontantFinal);
				break;	
			} 
			}else{
				System.out.println("Ces valeurs sont invalides");
			}
	    	;
	    	break;
	    	default:
	    	System.out.println("Ces status n existent pas");
		}			
	}
}		
	
		

