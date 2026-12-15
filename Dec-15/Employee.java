public class Employee {
	public String name;
	public int salary;
	public Employee(String name, int salary){
		this.name = name;
		this.salary = salary;
	}
	public void promote(int increment){
		this.salary += increment;
	}
	public void display(){
		System.out.println("Name: "+this.name+", Salary: "+ this.salary);
	}
	public static void main(String[] args) {
		Employee e = new Employee("John", 18000);
		e.display();
		e.promote(1200);
		e.display();
	}
}
