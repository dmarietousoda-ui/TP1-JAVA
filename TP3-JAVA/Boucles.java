public class Boucles {
	public static void main(String[] args) {
	for( int i = 1; i<=10; i++){
		System.out.println(i);
	}
	System.out.println("Les nombres pairs de 1 à 20 sont");
	for (int i = 1; i<= 20; i++){
	if(i%2 == 0){
		System.out.println(i);	
	}
		}
	System.out.println("Les nombres de 10 à 1");
	int compteur = 10;
	while(compteur >= 1){
		System.out.println(compteur);
		compteur--;

	}
	int compteurDoWhile = 6;
	System.out.println("Les nombres de 1 à 5");
	do{
	  System.out.println(compteurDoWhile);
	  compteurDoWhile++;
	}while(compteurDoWhile<= 5);
	}
}
