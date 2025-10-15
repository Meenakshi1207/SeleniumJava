package Week3Day3;

import java.util.Arrays;

public class ArrayClassroomActivity {
	public static void main(String[] args) {
		int[] num = {2,2,5,7,7,5,9,3};
		
		Arrays.sort(num);
		System.out.println("After sorting the array value : " + "" + Arrays.toString(num));

		for (int i = 0; i < num.length-1; i++) {
			if(num[i] == num[i+1]) {
				System.out.println("The Duplicate Array value is : " + num[i]);

			}
		}

		
	}

}
