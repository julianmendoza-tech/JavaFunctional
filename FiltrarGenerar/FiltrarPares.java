package FiltrarGenerar;

public class FiltrarPares implements IFiltrar {

    @Override
    public boolean filterNums(int num) {
        return num%2==0;
    }
    
}
