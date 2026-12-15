public class Produit{
	private String nom;
	private double prixUnitaire;
	private int quantite;
	public Produit(String nnom, double nprixUnitaire, int nquantite){
		nom = nnom;
		quantite = nquantite;
		prixUnitaire = nprixUnitaire;
	}
	public String getNom(){
		return nom;
	}
	public int getQuantite(){
		return quantite;
	}
	public double getprixUnitaire(){
		return prixUnitaire;
	}
	public double calculerMontant(double prixUnitaire, int quantite){
		return prixUnitaire*quantite;
	}

}
