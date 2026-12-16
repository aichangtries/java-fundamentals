public class HelloBank {
	public static void main(String[] args) {

		double balance = 1000.00;
		double depositing = 250.50;
		double newBalance = balance + depositing;

		System.out.println("Welcome to HelloBank");
		System.out.println("Account Holder: Alessandra Dagdag");
		System.out.printf("Balance: $%.2f%n", balance );
		System.out.printf("Depositing: $%.2f%n", depositing);
		System.out.printf("New Balance: $%.2f%n", newBalance);
	}
}