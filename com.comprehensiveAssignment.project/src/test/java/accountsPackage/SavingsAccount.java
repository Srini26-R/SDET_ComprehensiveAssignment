package accountsPackage;

public class SavingsAccount extends Account {

	public SavingsAccount(double balance, double interestRate) {

		super(balance, interestRate);

	}

	@Override
	public void calculateInterest() {

		System.out.println("Calculating interest for Savings Account...");
		super.calculateInterest();

	}

}