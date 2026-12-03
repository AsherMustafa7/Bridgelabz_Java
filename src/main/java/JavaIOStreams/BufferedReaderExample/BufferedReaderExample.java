package JavaIOStreams.BufferedReaderExample;
/*
Demonstrate reading a text file line-by-line efficiently using BufferedReader wrapping a FileReader.

Hint =>
1. Open InputFiles/Inputfile1.txt using BufferedReader and FileReader inside a try-with-resources block.
2. Read lines repeatedly using br.readLine() until it returns null.
3. Print each line to the console and handle any IOException.

* Author: Asher Mustafa
* Date: 22-10-2026
*/

// Import I/O classes for reading files
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
// Example class showing BufferedReader usage
public class BufferedReaderExample 
{
    public static void main(String[] args) 
    {
        // Open the input file with BufferedReader for efficient line-by-line reading
        try(BufferedReader br = new BufferedReader(new FileReader("InputFiles/Inputfile1.txt")))
        {
            // Variable to hold each line read from the file
            String line;
            // Read until end-of-file (null) is reached
            while((line=br.readLine())!=null)
            {
                // Print the current line to the console
                System.out.println(line);
            }
        }
        catch(IOException e)
        {
            // Print error message if reading fails
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
    }   
}
