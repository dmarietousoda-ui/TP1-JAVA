public class Methodes {
	public static void main(String[] args){
		double montant = calculerMontant(1500, 4);
		double montantremise = calculerRemise(montant,5);
	    afficherResultat(montant, montantremise);
		System.out.println(montant);
		System.out.println(montantremise);
	}
	public static double calculerMontant(double prix, int quantite){
		return prix * quantite;
	}
	public static double calculerRemise(double prix, int tauxremise){
		return prix * tauxremise/100;
	}
	public static void afficherResultat(double montant, double montantremise){
		System.out.println("Votre montant initial est de " + montant);
		System.out.println("Vous avez droit a une remise de  " + montantremise);
		double finalmontant = montant - montantremise;
		System.out.println("Votre montant final est de " + finalmontant);	
	}
}
