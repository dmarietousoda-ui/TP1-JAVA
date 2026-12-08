public class GestionFacture {
	public static void main(String[] args) {
		String nomProduit = args[0];
		String TypeClient = args[3];
		int Quantite = Integer.parseInt(args[2]);
		double Prix = Double.parseDouble(args[1]);
	    nomProduit = normaliserNomProduit(nomProduit);
	    int produitlength = nomProduit.length();
	    Boolean donneesverifies = verifierDonnees(TypeClient,Prix,Quantite);
	    if(donneesverifies == false || produitlength == 0){
	    	System.out.println("Les valeurs renseignées sont incorrectes ou incomplétes");
	    }else{
	    double montantinitial = calculerMontantInitial(Prix, Quantite);
	    int tauxremisecommerciale = determinerTauxRemiseCommerciale(montantinitial);
	    int tauxremiseclient = determinerTauxRemiseClient(TypeClient);	
	    double montantremiseclient = calculRemiseClient(montantinitial, tauxremiseclient);
	    double montantremisecommerciale = calculRemiseCommerciale(montantinitial, tauxremisecommerciale);
	    afficherResultat(Prix,nomProduit,TypeClient,Quantite,tauxremiseclient,tauxremisecommerciale,montantinitial,montantremisecommerciale,montantremiseclient);
	    } 
	}
	public static String normaliserNomProduit(String nomProduit){
		String nomnettoyer = nomProduit.trim();
		return nomnettoyer;
	}
	public static Boolean verifierDonnees(String TypeClient, double Prix, int Quantite){
	  if(TypeClient.equalsIgnoreCase("Standard") || TypeClient.equalsIgnoreCase("Premium") || TypeClient.equalsIgnoreCase("Fidele")){
	  	if(Prix <= 0 && Quantite <= 0){
	  		return false;
	  	}else{
	  		return true;
	  	}
	  	}else{
	  	return false;
	  	}
	  }	
   public static double calculerMontantInitial(double Prix, int Quantite){
   	return Prix * Quantite;
   }
   public static int determinerTauxRemiseCommerciale(double montantinitiale){
   	if(montantinitiale<25000){
   		return 0;
   	}else if(montantinitiale>= 25000 && montantinitiale<50000){
   		return 5;
   		
   	}else if(montantinitiale>=50000 && montantinitiale<100000){
   		return 10;
   	}else{
   		return 15;
   	}
   }
   public static int determinerTauxRemiseClient(String TypeClient){
   	if(TypeClient.equalsIgnoreCase("Standard")){
   		return 0;
   	}else if(TypeClient.equalsIgnoreCase("Fidele")){
   		return 5;
   	}else{
   		return 10;
   	}
   }
   public static double calculRemiseClient( double montantinitiale, int remiseClient){
   	return montantinitiale * remiseClient/100;
   }
   public static double calculRemiseCommerciale(double montantinitiale, int remiseCommerciale){
   	return montantinitiale * remiseCommerciale/100;
   }
   public static void afficherResultat(double Prix, String nomProduit, String TypeClient, int Quantite, int remiseClient, int remiseCommerciale, double montantinitiale, double montantremisecommerciale, double montantremiseclient){
   System.out.println("Vous avez acheté " + nomProduit);
   System.out.println("Vous en avez acheté  " + Quantite);
   System.out.println("Il coûte " + Prix + " à l unité");
   System.out.println("Vous devez payé " + montantinitiale + " ,vous avez droit à une remise de  " + remiseCommerciale + "%");
   System.out.println("Vous êtes un client :  " + TypeClient + " , vous avez droit à une remise de  " + remiseClient + "%");	
   System.out.println("Remise commerciale :  " + montantremisecommerciale);
   System.out.println("Remise client " + montantremiseclient);
   double remiseTotal = montantremiseclient  + montantremisecommerciale;
   System.out.println("Votre remise finale est de " + remiseTotal);
   double montantFinal = montantinitiale - remiseTotal;
   System.out.println("Votre montant finale est de " + montantFinal);
   }
}		
	
		

