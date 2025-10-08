package Week2Day1;

public class Methods {
	
	private void method1() {
		System.out.println("I'm a private method");
	}
	public String method2(String name, int num) { //Passing as a Parameters
	System.out.println("i'm a public method");
	return name + num;
	}
	void method3() {
		System.out.println("I'm a Default method");
	}
	protected void method4() {
		System.out.println("I'm a protected method");

	}
	public static void main(String[] args) {
		//className objectName = new ClassName();---Method syntax
		Methods Thiya = new Methods();// we can add the object name as anything
		Thiya.method1();
		String method2 = Thiya.method2("Thiya", 06);
		System.out.println(method2);
		Thiya.method3();
		Thiya.method4();
		
		Methods Mitthra = new Methods();
		Mitthra.method1();
		System.out.println(Mitthra.method2("Mitthra",06));
		Mitthra.method3();
	}

}
