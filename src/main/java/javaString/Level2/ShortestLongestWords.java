package javaString.Level2;
/*
Question:
4. Write a program to split the text into words and find the shortest and longest strings in a given text.

Hints:
1. Take user input using Scanner nextLine.
2. Create a method to split the text into words using charAt without using split.
3. Create a method to find and return a string's length without using length.
4. Create a method to return a 2D String array containing each word and its length.
5. Create a method that takes the 2D array and returns the shortest and longest string positions in a 1D int array.
6. The main function calls the methods and displays the result.

Author: Asher Mustafa
Date: 25 - 09 - 2026
*/
// Import Scanner class to read user input
import java.util.Scanner;
// Define the ShortestLongestWords class
public class ShortestLongestWords
{
    // Method to find the length of a string without using the built-in length() method
    public static int len(String text)
    {
        // Initialize character counter to 0
        int count=0;
        // Loop indefinitely until accessing an out-of-bounds index throws an exception
        while(true)
        {
            // Try accessing the character at the current index
            try
            {
                // Access the character at position count
                text.charAt(count);
                // Increment the character count if access succeeds
                count++;
            }
            // Catch the runtime exception thrown when index reaches the end of the string
            catch(RuntimeException  e)
            {
                // Exit the loop once the end of the string is reached
                break;
            }
        }
        // Return the total number of characters counted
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
            // Get the current character
            char ch = text.charAt(i);

            // Check if the current character starts a new word
            if(ch != ' ' && (i == 0 || text.charAt(i - 1) == ' '))
            {
                // Increment the word count
                count++;
            }
        }
        // Return the total number of words found
        return count;
    }
    // Method to split text into words and print the longest and shortest words
    public static String[] words(String text)
    {
        // Remove leading and trailing spaces from the text
        text=text.trim();
        // Compute length including one extra trailing space to flush the last word
        int l=len(text)+1;
        // Count the total number of words in the text
        int lw=word(text);
        // Track the index of the longest word
        int maxi=-1;
        // Track the index of the shortest word
        int mini=-1;
        // Track the maximum word length found so far
        int maxl=Integer.MIN_VALUE;
        // Track the minimum word length found so far
        int minl=Integer.MAX_VALUE;
        // Track the length of the current word being built
        int len=0;
        // Append a trailing space so the final word is processed in the loop
        text= text+" ";
        // Accumulator string for building the current word
        String str="";
        // Index pointer for storing words in the result array
        int p =0;
        // Create an array to hold all extracted words
        String[] strp=new String[lw];
        // Loop through every character of the padded text
        for(int i =0; i <l;i++)
        {
            // Extract the character at index i
            char ch = text.charAt(i);
            // If the character is not a space, append it to the current word
            if(ch!=' ')
            {
                // Append character to the current word string
                str=str+ch;
                // Increment the current word's length
                len++;
            }
            // Otherwise, finalize the current word at the space boundary
            else
            {
                // Skip any consecutive spaces
                while (i + 1 < l && text.charAt(i + 1) == ' ') {
                    // Advance the index past extra spaces
                    i++;
                }
                // Store the completed word in the array
                strp[p]=str;
                // Update longest word tracking if the current word is longer
                if(len>maxl)
                {
                    // Record the new maximum length
                    maxl=len;
                    // Record the index of the longest word
                    maxi=p;
                }
                // Update shortest word tracking if the current word is shorter
                if(len<minl)
                {
                    // Record the new minimum length
                    minl=len;
                    // Record the index of the shortest word
                    mini=p;
                }
                // Move to the next slot in the words array
                p++;
                // Reset the current word string for the next word
                str="";
                // Reset the current word length counter
                len=0;
            }
        }
        // Display the longest word and its length
        System.out.println("The longest word is {"+strp[maxi] +"} and its length is "+maxl);
        // Display the shortest word and its length
        System.out.println("The shortest word is {"+strp[mini] +"} and its length is "+minl);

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
        // Trim leading and trailing whitespace from the input text
        text=text.trim();
        // Split the text into words using the built-in String.split method
        String[] wordsinbuild = text.split(" ");
        // Split the text into words using the custom words method
        String[] wordsinuser = words(text);
        // Compare each word from both arrays
        for(int i =0 ; i<wordsinuser.length;i++)
        {
            // Check if the words at index i do not match
            if(!wordsinuser[i].equals(wordsinbuild[i]))
            {
                // Print mismatch message and exit
                System.out.println("The words are not same");
                // Terminate the main method early
                return;
            }
        }
        // Print match confirmation if all words are identical
        System.out.println("The words are same");
        // Exit the main method
        return;
    }
}