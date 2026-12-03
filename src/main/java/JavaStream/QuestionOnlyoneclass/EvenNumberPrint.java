package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using Streams to filter and print all even numbers from a list of integers.

Hint =>
1. Create a List<Integer> containing numbers from 1 to 10.
2. Filter the stream using the predicate n -> n % 2 == 0 and collect the result into a list.
3. Print the list of even numbers.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;
public class EvenNumberPrint 
{
    public static void main(String[] args) 
    {
       // Initialize a list of integers from 1 to 10
       List <Integer> arr=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
       // Filter out only even numbers using Stream.filter() and collect to a list
       List<Integer> evenNumbers=arr.stream().filter(n->n%2==0).toList();
       // Print the resulting list of even numbers
       System.out.println(evenNumbers);
    }
}
