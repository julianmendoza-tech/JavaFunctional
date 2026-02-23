package Generics;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Predicado<Integer> numPares=(num)->num%2==0;
        List<Integer> listaPares = SuperFunciones.filtrar(generateList(10), numPares);
        System.out.println(listaPares);
        Predicado<Character> containsA=(c)->c.equals('a');
        List<Character> listaAes= SuperFunciones.filtrar(generateListChar("polalaloca"),containsA);
        System.out.println(listaAes);

    }

    public static List<Integer> generateList(int size){
        List<Integer> resul= new ArrayList<>();
        for(int i=0;i<size;i++){
            resul.add(new Random().nextInt(200));
        }
        return resul;
    }

    public static List<Character> generateListChar(String frase){
        return frase.chars().mapToObj(c->(char) c).collect(Collectors.toList());
    }
    
}
