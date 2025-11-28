import java.util.Scanner;

public class ConversionMenu{

    Scanner scanner = new Scanner(System.in);

    boolean running = true;

    public void start(){
        while(running){



            if (scanner.nextLine().equalsIgnoreCase("salir")){
                running = false;
            }
        }
    }
}
