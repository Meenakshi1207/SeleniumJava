package Week2Day3;

public class LearnString {
	public static void main(String[] args) {
		
		//String Literal
		String name ="Testleaf";
		
		//String Instantiation
		String varname = new String("Testlea");
		
		//.length(); -- To Find the no of char in the value
		System.out.println("No of char in name = " + name.length());
		
		//equals(); -- to compare two string two values
		if(name.equals(varname)) {
			System.out.println("Both the values are equal");
		}else {
			System.out.println("Both the values are not equal");
		}
		
		//.equalignorecase -- compare the string value, not the case sensitive
		
		String refname = "Family";
		String newRefName = "FaMiLy";
		if(refname.equalsIgnoreCase(newRefName)) {
			System.out.println("RefValue is equal");
		}else {
			System.out.println("Refvalue is not equal");
		}
		
		//.Contains(); -- Check the char is present or not
		//returntype is Boolean
		boolean contains = refname.contains("m");
		System.out.println(contains);
		
		//.toChararray(); -- to convert the String too Character array
		String data = "Meenakshi";
		char[] charArray  = data.toCharArray();
		
		for (int i = charArray.length-1; i >=0 ; i--) { //Reverse String
			System.out.println(charArray[i]);
		}
		
		//.charat(); -- Index value starts from '0'
		System.out.println("Index value of 3 is " +data.charAt(3));
	
		
	}

}