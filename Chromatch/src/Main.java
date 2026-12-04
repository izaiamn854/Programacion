//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import clases.Tablero;
import clases.Coordenada;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Tablero tablero = new Tablero(10);
        tablero.mostrarTablero();
    }

    private static void leerMovimiento(Scanner entrada) {
        String linea;
        boolean  acabar = false;

        do{
            linea = entrada.nextLine();
            acabar = linea.equalsIgnoreCase("Q");
            if(!acabar){

            }
        }while(acabar);
    }

}