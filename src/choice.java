import java.util.*;
public class choice {

	public static void choice() { // choice method that is invoked in the other classes
		Scanner scan = new Scanner(System.in);
		int bool = 1; // break variable for the do while loop
		do { //Do-While loop that allows for different choices in different encryption methods
			System.out.println("Which encryption method would you like to use?");
			System.out.println("1. Character swapping \n2. ASCII character changing\n3. Special Encryptions\n4. Exit"); // Prompts the user to select what they want
			int input = scan.nextInt();
			if(input == 1) { // nested-if statements that allow the user to decide what encryption method they want
				System.out.println("You chose Character Swapping");
				Encryption.encrypt1();
				bool = 0;
			}
			if(input == 2) {
				System.out.println("You chose ASCII character Swapping");
				Encryption.encrypt2();
				bool = 0;
			}
			if(input == 3) {
				Special.Special(); // invokes the method in the Encryption class
				bool = 0;
			}
			if(input == 4) {
				Encryption.credits();
				System.exit(0); // exit() method terminates the whole java program
			}
		} while(bool == 1); // while that allows for the condition on the do while loop, which ends the loop if the condition is met
	}
}
