import java.util.Scanner;

public class SmallestSwap {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		//Let the looping begin! (and declare the array)
		//While this can be done in two loops,
		//if you're not sure, do the three
		//steps that require loops as separate loops.
		//Always remember, working is better than
		//perfect.

		int[] listOfNumbers = new int[n];
		for (int x = 0; x < n; x++){
			listOfNumbers[x] = sc.nextInt();
		};

		int smallestnumberindex = 0;
		for (int index = 1; index < listOfNumbers.length; index++ ){
			if(listOfNumbers[index] < listOfNumbers[smallestnumberindex]){
				smallestnumberindex = index;
			}
		}
		int c;
		c = listOfNumbers[0];
		listOfNumbers[0] = listOfNumbers[smallestnumberindex];
		listOfNumbers[smallestnumberindex] = c;

		for (int number : listOfNumbers){
			System.out.println(number);
		}
	}
}
