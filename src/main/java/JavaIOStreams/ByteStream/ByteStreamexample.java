package JavaIOStreams.ByteStream;
/*
Demonstrate writing text to a file via FileOutputStream and reading it back byte-by-byte with FileInputStream while displaying each byte's integer value alongside its character representation.

Hint =>
1. Define the output file path.
2. Open a FileOutputStream, convert a string to bytes using getBytes(), and write it to the file.
3. Open a FileInputStream on the same file and read bytes in a loop until -1 is returned.
4. Print each byte's numeric ASCII value along with its cast char value.

* Author: Asher Mustafa
* Date: 22-10-2026
*/
// Import byte stream classes and IOException
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
// Class demonstrating basic FileOutputStream and FileInputStream operations
public class ByteStreamexample 
{
    public static void main(String[] args) 
    {
        // Define destination file path
        String FilePath="Outputfiles/ByteStreamexampleOutput.txt";
        // Open FileOutputStream to write data into the file
        try(FileOutputStream output=new FileOutputStream(FilePath))
        {
            // String content to write
            String data="This is Asher Mustafa";
            // Convert string to byte array
            byte[] array=data.getBytes();
            // Write byte array to the output stream
            output.write(array);
            System.out.println("Data has been written to the file");
        }
        catch(IOException e)
        {
            // Handle any error while writing
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
        // Input stream now
        // Open FileInputStream to read written bytes back from the file
        try(FileInputStream input=new FileInputStream(FilePath))
        {
            // Holds each byte value read from the stream
            int data;
            System.out.println("Now we will read the data from the file");
            // Read each byte until end of file (-1)
            while((data=input.read())!=-1)
            {
                // Display both numeric byte value and corresponding character
                System.out.print(data+" : "+(char)data+" ");
               // know that space is also a character and it has its own ASCII value which is 32
               // if you do this System.out.print((char)data); then it give you "This is Asher Mustafa" just like that.
            }
        }
        catch(IOException e)
        {
            // Handle any error while reading
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
    }
}
