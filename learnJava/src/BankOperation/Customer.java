package BankOperation;

public class Customer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccountHolder customer1 = new AccountHolder();
		//AccountHolder customer2 = new AccountHolder();
		//AccountHolder customer3 = new AccountHolder();
		
		//tom
		customer1.firstName = "tom";
		customer1.lastName = "smith";
		customer1.age = 20;
		customer1.accountBalance = 10000;
		System.out.println(customer1.eligibiltyForCreditCard());
	}
	

}
