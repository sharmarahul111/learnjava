public class BankAccount {
	public double balance;
	public BankAccount(double balance){
		this.balance = balance;
	}
	public void withdraw(double amount) throws InsufficientBalanceException {
		if (amount > this.balance) {
			throw new InsufficientBalanceException("Cannot withdraw amount "+amount+
				", balance is "+this.balance
			);
		}
		balance -= amount;
		System.out.println("Withdrawn "+amount);
	}
	public double getBalance(){
		return this.balance;
	}
}
