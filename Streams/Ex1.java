package Streams;

import java.util.Arrays;
import java.util.List;

public class Ex1{
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> sqNumbs=numbers.stream().map(numb->numb*numb).toList();
        sqNumbs.stream().forEach(num->System.out.println(num));
    }
}