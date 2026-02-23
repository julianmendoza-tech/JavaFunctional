package FiltrarGenerar;

import java.util.ArrayList;
import java.util.List;

public class Filtrador{

    public static List<Integer> filtrar(List<Integer> lista,IFiltrar filtro){
        List <Integer> resul = new ArrayList<>();
        for(Integer num:lista){
            if(filtro.filterNums(num)){
                resul.add(num);
            }
        }
        return resul;
    }
    
}
