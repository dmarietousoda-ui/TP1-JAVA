public class Condition {
    public static void main(String[] args){
        int age = 20;
        boolean inscrit = true;
        boolean boursier = false;
        System.out.println("L étudiant est majeur et inscrit :" + (age>18 && inscrit));
         System.out.println("L étudiant est boursier ou inscrit :" + (boursier || inscrit));
          System.out.println("L étudiant est majeur, non boursier et inscrit :" + (age>18 && inscrit && ! boursier));
    }
}