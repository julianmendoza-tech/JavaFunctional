package Generics;

import java.util.ArrayList;
import java.util.List;

//La idea es volver genericas nuestra funciones
public class SuperFunciones {
    public static <T> List<T> filtrar(List<T> valores, Predicado<T> predicado){
        List<T> resul= new ArrayList<>();
        for(T valor:valores){
            if(predicado.test(valor)){
                resul.add(valor);
            }
        }
        return resul;
    }   

    public static <T,R> List<R> transformar (List<T> valores,ITransofmer<T,R> transformer){
        List<R> resul= new ArrayList<>();
        for (T num:valores){
            resul.add(transformer.aplicar(num));
        }
        return resul;
    }
}
