package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using Streams to sort a list of integers in both ascending and descending order.

Hint =>
1. Create a List<Integer> with unsorted numbers including duplicates.
2. Sort the stream in ascending order using sorted((a, b) -> (int)(a - b)) and print each element.
3. Sort the stream in descending order using sorted((a, b) -> (int)(b - a)) and print each element on the next line.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.Arrays;
import java.util.List;

public class AssendingDescending {
    public static void main(String[] args) 
    {
        // Initialize a list of integers to sort
        List<Integer> nums=Arrays.asList(1,2,3,10,5,5,6,6,7,8,8);
        // Sort numbers in ascending order and print them space-separated
        nums.stream().sorted((a,b)->(int)(a-b)).forEach(e->System.out.print(e+" "));
        // Move to a new line before printing descending order
        System.out.println();
        // Sort numbers in descending order and print them space-separated
        nums.stream().sorted((a,b)->(int)(b-a)).forEach(e->System.out.print(e+" "));
    }
}
