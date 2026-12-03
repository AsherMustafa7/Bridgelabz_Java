package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using Streams and Optional to find the minimum and maximum values in a list of integers.

Hint =>
1. Create a List<Integer> containing sample numbers.
2. Find the minimum value using stream().min((a, b) -> (int)(a - b)) and display it with ifPresent().
3. Find the maximum value using stream().min((a, b) -> (int)(b - a)) and display it with ifPresent().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxandMin 
{
    public static void main(String[] args) 
    {
        // Initialize a list of integers with duplicate and distinct values
        List<Integer> nums=Arrays.asList(1,2,3,10,5,5,6,6,7,8,8,12,13);
        // Find the minimum integer in the list using ascending comparator
        Optional<Integer>ops=nums.stream().min((a,b)->(int)(a-b));
        // Print the minimum value if present
        ops.ifPresent(n->System.out.println("Min: "+n));
        // Find the maximum integer in the list using descending comparator
        Optional<Integer>ops2=nums.stream().min((a,b)->(int)(b-a));
        // Print the maximum value if present
        ops2.ifPresent(n->System.out.println("Max: "+n));
        
    }
}
