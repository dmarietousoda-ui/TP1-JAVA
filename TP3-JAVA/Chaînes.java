public class Chaînes {
	public static void main(String[] args){
		String texte = args[0];
		String typeClient1 = "Premium";
		String typeClient2 = "premium";
		Boolean eq = typeClient2.equals(typeClient1);
		Boolean neq = typeClient2.equalsIgnoreCase(typeClient1);
		System.out.println("Les deux chaînes sont  identiques en prennant en compte les majuscules : " + eq);
		System.out.println("Les deux chaînes sont  identiques en ne prennant pas en compte les majuscules: " + neq);
        System.out.println(texte.trim());
        texte = texte.trim();
        System.out.println(texte.charAt(0));
        System.out.println(texte.charAt(17));
        System.out.println(texte.toLowerCase());
        System.out.println(texte.substring(0,4));
        System.out.println(texte.contains("Java"));
		System.out.println(texte);
		System.out.println(texte.length());
		System.out.println(texte.toUpperCase());
	}
}
