package Week3Day3;

public class Arraysclass {
	public static void main(String[] args) {
		int[] number = {90,99,98,83,94,95};
		//find the length of the array
		int arrlength = number.length;
		System.out.println(arrlength);
		
		//find the last index value
		System.out.println("Last array value is : " + "" + number[arrlength-1]);
		
		//find the first index value
		System.out.println("First index value of Array" + "" + number[0]);
		
		//Sort the array value
		Arrays.sort(number);
		System.out.println("After sorting the array value" + "" + number[0]);
		
		//iterate the Array values - ForLoop
		for (int i = 0; i < number.length; i++) {
			System.out.println(number[i]);
		}
		
	}

	private static void sort(int[] number) {
		// TODO Auto-generated method stub
		
	}
}
