package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using Streams to compute the square of each integer in a list and display the resulting list.

Hint =>
1. Create a List<Integer> containing integers from 1 to 10.
2. Transform each element to its square using stream().map(n -> n * n).toList().
3. Print the list of squared numbers.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class SquareOfNumbes 
{
    public static void main(String[] args) 
    {
        // Initialize a list of integers from 1 to 10
        List<Integer> ls= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        // Compute the square of each number using Stream.map() and collect to a list
        List<Integer> square=ls.stream().map(n->n*n).toList();
        // Print the resulting list of squared numbers
        System.out.println(square);
        
    }
}
