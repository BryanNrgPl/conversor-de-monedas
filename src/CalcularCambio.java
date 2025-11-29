
public class CalcularCambio {

    private String monedaOrigen;
    private String monedaDestino;
    private double monto;


    public CalcularCambio(String monedaOrigen, String monedaDestino, double monto){
        this.monedaOrigen = monedaOrigen;
        this.monedaDestino = monedaDestino;
        this.monto = monto;
    }

    public String getMonedaOrigen() {
        return monedaOrigen;
    }

    public String getMonedaDestino() {
        return monedaDestino;
    }

    public double getMonto() {
        return monto;
    }
}
