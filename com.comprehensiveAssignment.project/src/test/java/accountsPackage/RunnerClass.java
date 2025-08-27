package accountsPackage;

public class RunnerClass {

	public static void main(String[] args) {

		SavingsAccount savings = new SavingsAccount(10000, 5); // 5% interest
		CurrentAccount current = new CurrentAccount(15000, 0); // 0% interest

		System.out.println("---Savings Account---");
		savings.displayBalance();
		savings.calculateInterest();

		System.out.println("\n---Current Account---");
		current.displayBalance();
		current.calculateInterest();
		
	}

}