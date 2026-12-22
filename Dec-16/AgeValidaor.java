public class AgeValidaor {
	public static void setAge(int age) throws IllegalArgumentException {
		if (age < 0 || age > 150) {
			throw new IllegalArgumentException("Invalid Age "+ age);
		} else {
			System.out.println("Age is: "+ age);
		}
	}
	public static void main(String[] args) {
		try {
			setAge(20);
			setAge(-2);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
}
