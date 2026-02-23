package Streams;

import java.util.Arrays;
import java.util.List;

public class Ex2 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eva");
        Integer maxLenght=names.stream().map(word->word.length()).max(Integer::compareTo).orElse(0);
        System.out.println(maxLenght);
    }
}
