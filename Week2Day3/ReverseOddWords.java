package Week2Day3;

public class ReverseOddWords {
	public static void main(String[] args) {
		String test = "I am a software tester";
		String[] splitName = test.split(" ");
		System.out.println(splitName);
		for (int i = 0; i < splitName.length; i++)
			if (i % 2 == 1) {
				char[] charArray = splitName[i].toCharArray();
				for (int j = charArray.length - 1; j >= 0; j--) {
					System.out.print(charArray[j]);
				}
			} else {
				System.out.print(splitName[i]);
			}
		System.out.println(" ");
	}

}
