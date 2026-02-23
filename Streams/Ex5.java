package Streams;

import java.util.Arrays;
import java.util.List;

public class Ex5 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Integer resulSum=numbers.stream().filter(num->num%2==0).mapToInt(num->num*num).sum();
        System.out.print(resulSum);

    }
    
}
