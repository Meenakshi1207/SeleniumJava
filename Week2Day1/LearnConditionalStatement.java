package Week2Day1;

public class LearnConditionalStatement {

	public static void main(String[] args) {
		int number = -10;
		if (number>0) { //to check the condition is positive or not.
			System.out.println("The given number is Positive");
		}else {
			System.out.println("The given number is Negative");
		}
		
		//Classroom Activity
		int score = 67;
		if(score>=90) {
			System.out.println("Print Grade S");
		}else if (score>=80) {
			System.out.println("Print Grade A");
		}else if (score>=70) {
			System.out.println("Print Grade B");
		}else if (score>=60) {
			System.out.println("Print Grade A");
		}else {
			System.out.println("Print Grade D");
	}


	}

}

