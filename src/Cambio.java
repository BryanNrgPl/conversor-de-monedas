
public class Cambio {


    /* TODO
    *
    *   variable origen
    *   variable monedaDestino
    *   variable monto
    *   variable result
    *   formula: request(origen)
    *           monto * monedaDestino = result
    *   toString(){return result}
    *
    * */

    private String monedaOrigen;
    private String monedaDestino;
    private double monto;


    public Cambio(String monedaOrigen, String monedaDestino, double monto){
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
