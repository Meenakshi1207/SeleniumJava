package Week1Day1;

import Week2Day1.Methods;

public class LearnOperators {
	public static void main(String[] args) {
		//Arithmetic operators
		System.out.println(12+10);
		System.out.println(12-10);
		System.out.println(12*10);
		System.out.println(122/10);
		
		//Assignment operators
		int a = 5;
		int b = 10;
		a+=5;    //now the a valule is turned to 10
		a=a+5;  //so 10+5=15
		System.out.println(a);
		
		//Comparison operators
		//Logical operators
		//Unary Operators
		
		Methods Obj = new Methods();//Need to provide the import statement when the another package code is inserted in the another package
		String method2 = Obj.method2("Testleaf ",16);
		System.out.println(method2);
				
				
		
		
		
		
			
	}

}
