public class TypeClient{
	public static void main(String[] args){
		String client = args[0];
		switch(client){
			case "standard"," Standard":
			System.out.println("Vous êtes un client standard, vous ne recevrez pas de remise");
			break;
			case "Fidèle","fidèle":
			System.out.println("Vous êtes un client fidèle, vous recevrez une remise de 5%");
			break;
			case "Premium","premium":
			System.out.println("Vous êtes un client premium, vous recevrez une remise de 10%");
			break;
			default:
			System.out.println("Status non reconnue");
		
		}
	}
}
