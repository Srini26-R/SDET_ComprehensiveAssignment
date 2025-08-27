package accountsPackage;

public class CurrentAccount extends Account {

	public CurrentAccount(double balance, double interestRate) {
		super(balance, interestRate);
	}

	@Override
	public void calculateInterest() {
		
		System.out.println("Calculating interest for Current Account...");
		// Assuming no interest is applied to Current Account
		System.out.println("No interest for Current Account.");
		
	}

}