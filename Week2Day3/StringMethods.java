package Week2Day3;

public class StringMethods {
	private static final char O = 0;
	private static final char[] Replaced = null;
	private static final String UpCase = null;

	public static void main(String[] args) {
		
		//.Split(); -- to split the given string using delimiter
		String name = "Today is Tuesday";
		String[] splitName = name.split(" ");
		System.out.println(splitName);
		//using for loop
		for (int i = 0; i < splitName.length; i++) {
			System.out.println(splitName[i]);
		}
		//.replace();-- to replace a char in string with another character
		String replaceval = "Good Morning";
		String replaced = replaceval.replace('o', 'O');
		System.out.println(replaced);
		
		//.replaceall(); -- to replace each char in a string
		String repall = "Welcome to Test @2025";
		String replacedAll = repall.replaceAll("[a-z A-Z 0-9]","*");
		System.out.println(replacedAll);
		
		//.toLowercase(); -- To convert the char to Lowercase
		String lowerCase = "MEENAKSHI";
		System.out.println(lowerCase.toLowerCase());
		
		//.toUppercase(); -- To convert the char to Uppercase
		String upCase = "meenakshi";
		System.out.println(upCase.toUpperCase());
		
		//.parseInt(); -- Convert a string into an integer
		String price = "234";
		int int1 = Integer.parseInt(price);
		System.out.println(int1);
		
	}

}
