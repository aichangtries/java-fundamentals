public class HelloBank {
	public static void main(String[] args) {

		double balance = 1000.00;
		double depositing = 250;
		double new_balance = balance + depositing;

		System.out.printf("Welcome to HelloBank");
		System.out.printf("Account Holder: Alessandra Dagdag");
		System.out.println("");
		System.out.printf("Balance: $%.2f%n", balance );
		System.out.printf("Depositing: $%.2f%n", depositing);
		System.out.printf("New Balance: $%.2f%n", new_balance);
	}
}