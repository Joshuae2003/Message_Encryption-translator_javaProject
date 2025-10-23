import java.util.*;
public class Encryption {
	    public static void main(String[] args) {
	    	Scanner scan = new Scanner(System.in); // declaration of a Scanner variable
	    	int bool = 0;  // declaration of the break variable used in the do while loop
	    	
	    	do { // do while loop, will run once without any conditions needed, after that will ask for conditions and will keep on running until a condition is met
	    		System.out.println("enter 1 for encryption, 2 to exit"); // print statement that asks the user whether they want to encrypt or decrypt a message
	    		int input = scan.nextInt(); // input for user input
	    		if(input == 1) {// nested if statement within the do while loop, where if the input is equal to 1, it will open the prompt for the user to enter a message to encrypt
	    			choice decide = new choice(); 
	    			decide.choice();  		// calls the choice class invokes the choice method to open the while loop	
	    		}
	    		if(input == 2) {
	    			System.out.println("Goodbye");
	    			bool = 1; 
	    		}
	    	}while(bool == 0); // while statement that allows the loop to carry on indefinitely until the condition is met
	    	
	    		credits(); // invokes the credits method to display my credit

	    } // end main	
	    public static String Shuffler(String text) { // Shuffler method, which is one of many encryption methods and is only evoked through the encrypt1 method, this one swaps characters only, the parameter takes the input from the encrypt1 method
	        List<Character> charac = new LinkedList<>(); // this line creates a new list
	        for(char c:text.toCharArray()){ // for loop which adds the temporary variable "c" to each character of the user input
	            charac.add(c);
	        } // end of for loop
	        
	        StringBuilder finale = new StringBuilder(); // StringBuilder is a a class that is used to create modifiable successions of characters, this is because String classes only provide immutable succession of characters
	        for (int i=0;i<text.length();i++){ // for loop that takes the temporary variable "i" which is equal to 0, while i is smaller than the length of the character array, it increments by 1 and  this loops until i is bigger than the array length
	            int randomPosition = new Random().nextInt(charac.size()); 
	            finale.append(charac.get(randomPosition));		// these 3 lines of code randomly selects a position on the array and swaps the characters around in different positions
	            charac.remove(randomPosition);
	        }
	        return finale.toString(); // returns the final shuffled string
} // end Shuffler
	    
	    public static void encrypt1() { // Calling method that accepts user input and invokes the shuffle method above
	    	System.out.println("Enter a message to be encrypted: ");
	    	Scanner scan = new Scanner(System.in);
	    	String input = scan.nextLine();
	    	System.out.println(Shuffler(input)); // printing the shuffle method that prints the final shuffled message 
} // end encrypt1
	    
	    public static void encrypt2() { // Second method of encryption that changes the ASCII code of the string
	    	System.out.println("Enter a message to be encrypted: ");
	    	Scanner scan = new Scanner(System.in);
	    	String input = scan.nextLine();
	    	char[] chars = input.toCharArray(); // converts the string to a character array
	    	for(char c : chars) { // for loop that sets the temporary variable "c" to the characters in the character array, and adds a certain integer amount to each character, which changes its ASCII value and therefore its character
	    		c += 67;
	    		System.out.print(c);
	    	}
	    } // end encrypt2
	    
	    public static void credits() { // Credits method that prints out my credit 
	    	System.out.print("\n\nThis java project was made and planned by Joshua Els\nStudent ID: M00888392\n");
	    }
}// end class
