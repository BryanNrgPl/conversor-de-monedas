import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class CalcularCambio {

    private Scanner scanner;
    private Request request;
    private String monedaOrigen;
    private String monedaDestino;
    private double monto;
    private double result;

    public CalcularCambio(Scanner scanner, Request request){
        this.scanner = scanner;
        this.request = request;
    }

    public void start(){

        System.out.print("Origen: ");
        monedaOrigen = scanner.nextLine().trim().toUpperCase();

        if(monedaOrigen.isEmpty()){
            System.out.println("El campo no debe estar vacio");
            return;
        }

        //Solicitar tasa de cambios

        ExchangeRates tasaOrigen = request.solicitar(monedaOrigen);

        if (tasaOrigen == null || tasaOrigen.conversion_rates == null){
            System.out.println("Moneda origen invalida.");
            return;
        }

        System.out.print("Destino: ");
        monedaDestino = scanner.nextLine().trim().toUpperCase();

        Double tasaDestino = tasaOrigen.conversion_rates.get(monedaDestino);

        if (tasaDestino == null){
            System.out.println("Moneda destino invalida");
            return;
        }

        monto = verificarMonto();

        result = monto * tasaDestino;
        System.out.println(this);

    }

    private double verificarMonto(){

        while (true){
            System.out.print("Monto: ");

            try{
                Double monto = Double.parseDouble(scanner.nextLine());
                if (monto <= 0){
                    System.out.println("Monto debe ser mayor que 0.");
                    continue;
                }

                return monto;

            }catch (NumberFormatException e){
                System.out.println("Escribe un número valido");
            }

        }
    }

    private String mostrar2Decimales(double valor){
        BigDecimal bd = new BigDecimal(Double.toString(valor));
        bd = bd.setScale(2, RoundingMode.DOWN);
        return bd.toPlainString();
    }


    @Override
    public String toString(){
        return monto + " " + monedaOrigen + " a " + monedaDestino + ": " + mostrar2Decimales(result) + " (" + monedaDestino + ")";
    }






}
