import java.util.*;
public class Special {
		
	public static void Special() { // Special method 
		Scanner scan = new Scanner(System.in);
		int bool = 1; // break variable for the Do-While loop
		do {
			System.out.println("Welcome to the special encryptions");
			System.out.println("1. text to morse \n2. Binary encryption\n3. return");
			int input = scan.nextInt(); // variable for user input
			if(input == 1) {
				System.out.println("You chose Morse Code");
				Morse(); // invokes the morse method
			}
			if(input == 2) {
				System.out.println("You chose binary encryption");
				Binary(); // invokes the binary method
			}
			if(input == 3) {
				choice.choice(); // invokes the choice method, Which returns back to the choice class
				bool = 0;
			}
		} while(bool == 1);
		
		Encryption.credits(); // invokes the credits method in the Encryption class
	}
	public static void Morse() { // Morse method for the morse code encryption
		
	    char[] english = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l',	// character array with all different characters in the ASCII table
	            'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 
	            'y', 'z', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0',
	            ',', '.', '?' };

	    String[] morse = { ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",  // character array with the morse code, which has the equivalent characters in the english array
	    		".---", "-.-", ".-..", "--", "-.", "---", ".---.", "--.-", ".-.",
	    		"...", "-", "..-", "...-", ".--", "-..-", "-.--", "--..", ".----",
	    		"..---", "...--", "....-", ".....", "-....", "--...", "---..", "----.",
	    		"-----", "--..--", ".-.-.-", "..--.." };
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Please enter the message you want to encrypt: ");
		String input = scan.nextLine();
		String convert = input.toLowerCase(); // converts all the characters in the inputed string to lowercase letters to match the characters in the array
		
		char[] chars = convert.toCharArray(); // converts the given string into a character array
	    String complete = ""; // an empty value string to input the completed translated string
	    for (int i = 0; i < chars.length; i++){ // for loop that takes the temporary variable "i" and creates a loop when i is smaller than the length of the character array, after every loop it increments by one
	        for (int j = 0; j < english.length; j++){ 

	            if (english[j] == chars[i]){ // if the temporary variable "j', which acts as the elements in the array, is equal to the elements in "i", if it is, then the elements in the morse array that is equal to the english array character is added to the empty string variable
	                complete = complete + morse[j] + " ";  
	            }
	        }
	    }
	    System.out.println(complete); // prints out the encrypted message
	}
		  public static void Binary() { // binary encryption method
			  System.out.println("Please enter a message you want to encrypt: ");
			  Scanner scan = new Scanner(System.in);
			    String input = scan.nextLine();
			    String result = ""; // empty string variable to store the finished encrypted message
			    char[] chars = input.toCharArray(); // makes a character array with the inputed string

			    for (int i = 0; i < chars.length; i++) {
			        result += Integer.toBinaryString(chars[i]) + " "; // Integer.toBinaryString returns the characters in the array in an integer in base 2, so the result returns the string in binary
			    }

			    System.out.println(result); // prints the final encrypted message
			}
}


