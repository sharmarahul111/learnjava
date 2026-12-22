public class Main {
	public static void main(String[] args) {
		BankAccount bankAcc = new BankAccount(1000);
		try {
			bankAcc.withdraw(500);
			bankAcc.withdraw(1100);
		} catch (InsufficientBalanceException e){
			System.out.println("Error "+e.getMessage());
		}
	}
}
