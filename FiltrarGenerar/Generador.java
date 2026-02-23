package FiltrarGenerar;

import java.util.ArrayList;
import java.util.List;

public class Generador {
    public static List<Integer> generateList(int size,IGenerar generator){
        List<Integer> lista= new ArrayList<>();
        for (int i=0;i<size;i++){
            lista.add(generator.generate());
        }
        return lista;
        
    }
}
