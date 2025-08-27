package accountsPackage;

public class Account {

	protected double balance;
	protected double interestRate;

	public Account(double balance, double interestRate) {

		this.balance = balance;
		this.interestRate = interestRate;

	}

	public void calculateInterest() {

		double interest = balance * interestRate / 100;
		balance += interest;
		System.out.println("Interest added: " + interest);
		System.out.println("Updated Balance: " + balance);

	}

	public void displayBalance() {

		System.out.println("Current Balance: " + balance);

	}

}