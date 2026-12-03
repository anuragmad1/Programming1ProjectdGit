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

		int[] a = new int[n];
		int min = Integer.MAX_VALUE;
		int minpos = -1;

		for (int i = 0; i < n; i++){
			a[i] = sc.nextInt();

			if (a[i] <= min){
				min = a[i];
				minpos = i;
			}
		}

		if (minpos != -1){
			int temp = a[0];
			a[0] = min;
			a[minpos] = temp;
		}

		for (int k : a){
			System.out.println(k);
		}
	}
}
