package FiltrarGenerar;

import java.util.List;
import java.util.Random;

public class Main{
    public static void main(String[] args) {
        //Lista
        List <Integer> numeros=crearLista();
        //Filtrar por pares mediante lambdas
        IFiltrar esPar = (num->num%2==0);
        List<Integer> listaPares=Filtrador.filtrar(numeros, esPar);
        System.out.println(listaPares); 
        //Filtrar por pares pero implementando la interfaz
        List<Integer> listaPares2=Filtrador.filtrar(numeros, new FiltrarPares());
        System.out.println(listaPares2); 
        //Generemos los numeros de la lista
        //Generar solo numerso pares
        IGenerar genPares= (()->2*(new Random().nextInt(10)));
        List <Integer> listaGenerada= Generador.generateList(10, genPares);
        System.out.println(listaGenerada);
        
    }

    private static List<Integer> crearLista(){
        return List.of(0,1,1,2,3,5,8,13,21,34,55);
    }
}