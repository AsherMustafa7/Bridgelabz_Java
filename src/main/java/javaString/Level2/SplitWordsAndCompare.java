package javaString.Level2;
/*
Question:
2. Write a program to split the text into words, compare the result with the split method, and display the result.

Hints:
1. Take user input using Scanner nextLine.
2. Create a method to find the length of the String without using the built-in length method.
3. Create a method to split the text into words using charAt without using String split.
4. First count the words and create an array to store the indexes of the spaces.
5. Then create an array to store the words and use the indexes to extract the words.
6. Create a method to compare two String arrays and return a boolean.
7. The main function calls the user-defined method and the built-in split method and compares the arrays.

Author: Asher Mustafa
Date: 25 - 09 - 2026
*/
// Import Scanner class to read user input
import java.util.Scanner;
// Define the SplitWordsAndCompare class
public class SplitWordsAndCompare
{
    // Method to find the length of a string without using the built-in length() method
    public static int len(String text)
    {
        // Initialize character counter to 0
        int count=0;
        // Loop until accessing an out-of-bounds index throws a runtime exception
        while(true)
        {
            // Try accessing the character at the current index
            try
            {
                // Access the character at index count
                text.charAt(count);
                // Increment the counter for each valid character
                count++;
            }
            // Catch the runtime exception when the end of the string is exceeded
            catch(RuntimeException  e)
            {
                // Exit the loop once the string length has been counted
                break;
            }
        }
        // Return the computed string length
        return count;
    }
    // Method to count the number of words in the given text
    public static int word(String text)
    {
        // Get the length of the text using the custom len method
        int l = len(text);
        // Append a trailing space to the text
        text=text+" ";
        // Initialize word counter to 0
        int count=0;
       // Iterate through each character index of the original text
       for(int i = 0; i < l; i++)
        {
            // Get the character at the current index
            char ch = text.charAt(i);

            // Check if the character marks the beginning of a word
            if(ch != ' ' && (i == 0 || text.charAt(i - 1) == ' '))
            {
                // Increment the word counter
                count++;
            }
        }
        // Return the total number of words found
        return count;
    }
    // Method to split text into an array of words without using String.split()
    public static String[] words(String text)
    {
        // Remove leading and trailing spaces from the text
        text=text.trim();
        // Compute length plus one for the trailing space sentinel
        int l=len(text)+1;
        // Count the total number of words to size the result array
        int lw=word(text);

        // Append a trailing space so the last word is finalized in the loop
        text= text+" ";
        // Accumulator string for building each word character by character
        String str="";
        // Index pointer for inserting extracted words into the array
        int p =0;
        // Create a String array to store all extracted words
        String[] strp=new String[lw];
        // Loop through each character of the padded text
        for(int i =0; i <l;i++)
        {
            // Extract the character at index i
            char ch = text.charAt(i);
            // If the character is not a space, add it to the current word
            if(ch!=' ')
            {
                // Append the character to the current word
                str=str+ch;
            }
            // Otherwise, store the completed word and handle spaces
            else
            {
                // Skip any consecutive spaces between words
                while (i + 1 < l && text.charAt(i + 1) == ' ') {
                    // Advance the index past extra spaces
                    i++;
                }
                // Save the completed word into the result array
                strp[p]=str;
                // Advance to the next array position
                p++;
                // Reset the word accumulator for the next word
                str="";
            }
        }
        // Return the array of extracted words
        return strp;
    }

    // Main method to execute the program
    public static void main(String[] args)
    {
        // Create a Scanner object to read input from the console
        Scanner sc=new Scanner(System.in);
        // Prompt the user to enter a line of text
        System.out.println("Enter a text");
        // Read the full line of text from the user
        String text=sc.nextLine();
        // Trim leading and trailing whitespace from the input
        text=text.trim();
        // Split the text using the built-in String.split method
        String[] wordsinbuild = text.split(" ");
        // Split the text using the custom words method
        String[] wordsinuser = words(text);
        // Compare each word between the custom and built-in split arrays
        for(int i =0 ; i<wordsinuser.length;i++)
        {
            // Check if the corresponding words differ
            if(!wordsinuser[i].equals(wordsinbuild[i]))
            {
                // Report that the split results do not match
                System.out.println("The words are not same");
                // Exit the main method early
                return;
            }
        }
        // Report that all split words match
        System.out.println("The words are same");
        // Exit the main method
        return;
    }
}