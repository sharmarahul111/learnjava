public class Bank {
	private String accNo;
	private String name;
	private double balance;
	public Bank(){
		this.accNo = "0000";
		this.name = "User";
		this.balance = 0;
	}
	public String getName(){
		return this.name;
	}
	public void setName(String name){
		this.name = name;
	}
}