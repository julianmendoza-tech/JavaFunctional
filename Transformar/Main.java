package Transformar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        IGenerar genPares=(()->2*(new Random().nextInt(10)));
        List<Integer> listaPares= Generador.generateList(10, genPares);
        //Definimos en que queremos transofmrar
        ITransformer elevarCuad=(num)->num*num;
        List<Integer> cuadrados = generateTransformation(listaPares, elevarCuad);
        System.out.println(listaPares);
        System.out.println(cuadrados);
    }

    public static List<Integer> generateTransformation(List<Integer> numbs,ITransformer transf){
        List<Integer> newList= new ArrayList<>();
        for(Integer num:numbs){
            newList.add(transf.transform(num));
        }
        return newList;
    }
    
}
