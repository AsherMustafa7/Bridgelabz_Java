package JavaIOStreams.ByteStream;
/*
Compare reading a text file using a byte stream (FileInputStream) versus a character stream (FileReader) by printing the numeric values and character representations of the first 100 units read.

Hint =>
1. Define the path to InputFiles/Inputfile1.txt.
2. Open the file with FileInputStream, read up to 100 bytes, and print each byte's numeric value and char form (wrapping every 9 items).
3. Open the same file with FileReader, read up to 100 characters, and print each character's Unicode integer value and char form (wrapping every 9 items).
4. Catch and report any exceptions during file reading.

* Author: Asher Mustafa
* Date: 24-10-2026
*/
// Import byte stream and character stream reader classes
import java.io.FileInputStream;
import java.io.FileReader;
// Class comparing FileInputStream and FileReader behavior
public class FileReaderandFileInputStream 
{
    public static void main(String[] args) 
    {
        // Path of the text file to read
        String filePath= "InputFiles/Inputfile1.txt";
        // Read file byte-by-byte using FileInputStream
        try(FileInputStream input = new FileInputStream(filePath);)
        {
            // Stores current byte read from stream
            int data;
            // Tracks number of bytes printed
            int count=1;
            System.out.println("Using FileInputStream to read the data from the file");
            // Loop until end of stream (-1) or 100 bytes printed
            while((data=input.read())!=-1)
            {
                // Print byte value alongside its cast character
                System.out.print(data+" : "+(char)data+" ");
                // Stop after printing 100 items
                if(count==100)
                {
                    break;
                }
                // Insert a line break after every 9 items
                if(count%9==0)
                {
                    System.out.println();
                }
                // Increment item counter
                count++;
            }
            System.out.println();
            
        }
        catch(Exception e)
        {
            // Print any error encountered during FileInputStream reading
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
        // Read file character-by-character using FileReader
        try(FileReader fr= new FileReader(filePath))
        {
            // Stores current character code read from stream
            int data;
            // Tracks number of characters printed
            int count=1;
            System.out.println("Using FileReader to read the data from the file");
            // Loop until end of stream (-1) or 100 characters printed
            while((data=fr.read())!=-1)
            {
                // Print character code alongside its character representation
                System.out.print(data+" : "+(char)data+" ");
                // Stop after printing 100 items
                if(count==100)
                {
                    break;
                }
                // Insert a line break after every 9 items
                if(count%9==0)
                {
                    System.out.println();
                }
                // Increment item counter
                count++;
            }
            System.out.println();
            
        }
        catch(Exception e)
        {
            // Print any error encountered during FileReader reading
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
    }
}
