public class StringClassMethods {
	public static void main(String[] args) {
		String str1 = "Hello";
		String str2 = new String("Hello");
		String str3 = "Hello";
		System.out.println(str1==str2);
		System.out.println(str1==str3);
		System.out.println(str1.substring(1,4));

		System.out.println(str1.length());
		System.out.println(str1.charAt(2));
		System.out.println(str1.substring(2));
		System.out.println(str1.indexOf('l'));
		System.out.println(str1.lastIndexOf('l'));
		System.out.println(str1.toLowerCase());
		System.out.println(str1.toUpperCase());
		System.out.println(str1.trim());
		System.out.println(str1.replace('l', 'p'));
		System.out.println(str1.split("e")[0]);
		System.out.println(str1.contains("lo"));

	}
}
