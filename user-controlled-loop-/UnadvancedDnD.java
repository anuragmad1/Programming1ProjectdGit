import java.util.Scanner;

public class UnadvancedDnD {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please enter an action: ");
		char userInput = scanner.next().toLowerCase().charAt(0);
		while (userInput != 'x'){
			if (userInput == 'u'){
				System.out.println("You go one square up.");
			}
			
			else if (userInput == 'd'){
				System.out.println("You go one square down.");
			}

			else if (userInput == 'l'){
				System.out.println("You go one square left.");
			}
			else if (userInput == 'r'){
				System.out.println("You go one square right.");
			}
			else if (userInput == 's'){
				System.out.println("You search the square for treasure. You find nothing.");
			}

			else if (userInput == 'h'){
				System.out.println("You hide, waiting for enemies to come by. It gets boring after about an hour and a half, so you give up.");
			}

			else if (userInput == 'e'){
				System.out.println("You eat some food. You regain 0 hit points.");
			}

			else{
				System.out.println("I don't understand.");
			}

			System.out.print("Please enter an action: ");
			userInput = scanner.next().toLowerCase().charAt(0);	
		}

		System.out.println("Bye!");
	}
}
