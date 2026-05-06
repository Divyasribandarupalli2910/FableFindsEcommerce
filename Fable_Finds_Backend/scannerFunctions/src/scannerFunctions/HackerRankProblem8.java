package scannerFunctions;

import java.util.Scanner;

public class HackerRankProblem8 {
	/*
	 * chat gpt suggested this answer
	 * public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lineNumber = 1;
        
        // Keep reading until EOF is reached
        while (sc.hasNext()) {  // hasNext checks if there's more input
            String line = sc.nextLine(); // Read the next line of input
            System.out.println(lineNumber + " " + line); // Print the line number and content
            lineNumber++;  // Increment the line number for the next line
        }
        
        sc.close();  // Close the scanner when done
    }
	 */

	    public static void main(String[] args) {
	        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
	        Scanner sc= new Scanner(System.in);
	        for(int i=1;sc.hasNext();i++){
	            System.out.println(i+" "+sc.nextLine());
	        }
	    }


}
