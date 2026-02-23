package Streams;

import java.util.Arrays;
import java.util.List;

public class Ex3 {
    public static void main(String[] args) {
        List<String> sentences = Arrays.asList(
                "Java Stream API provides a fluent interface for processing sequences of elements.",
                "It supports functional-style operations on streams of elements, such as map-reduce transformations.",
                "In this exercise, you need to count the total number of words in all sentences."
        );
        var distWords=sentences.stream().flatMap(f->Arrays.stream((f.split(("\\s+"))))).map(String::toLowerCase).distinct().count();
        System.out.println(distWords);
    }
}
