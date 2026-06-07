package BankOperation;

public class AccountHolder {
	
	String firstName;
	String lastName;
	int age;
	float accountBalance;
	boolean eligibleForCreditCard = false;
	
	public boolean eligibiltyForCreditCard() {
	
		if (this.age>=21 && this.accountBalance >=10000)
			this.eligibleForCreditCard = true;	
		return this.eligibleForCreditCard;
	}

}
