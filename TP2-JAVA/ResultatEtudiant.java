public class ResultatEtudiant{
	public static void main(String[] args){
		double moyenne = Double.parseDouble(args[0]);
		if(moyenne<10){
				System.out.println("L etudient est ajourné");
		}else if(moyenne>= 10 && moyenne<12){
				System.out.println("L etudient a la mention passable");
		}else if(moyenne>=12 && moyenne<14){
				System.out.println("L etudient a la mention assez bien");
		}else if(moyenne>=14 && moyenne<16){
				System.out.println("L etudient a la mention bien");
		}else if(moyenne>=16 && moyenne<=20)
			System.out.println("L etudient a la mention Très bien");	}
}
