public class ExceptionHandling {
	public static void main(String[] args) {
		// ArithmeticException
		try {
			int x = 10/0;
			System.out.println(x);
		} catch (ArithmeticException e) {
			System.out.println("Can't divide by Zero.");
			System.out.println(e.getMessage());
		}
		// ArrayIndexOutOfBoundsException
		try {
			int[] arr = {0,1,2};
			System.out.println(arr[20]);

		
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid array index");
			System.out.println(e.getMessage());
		}

		// NullPointerException
		try {
			String s = null;
			System.out.println(s.length());
		} catch (NullPointerException e) {
			System.out.println("Can't access null object");
			System.out.println(e.getMessage());
		}
	}
}
