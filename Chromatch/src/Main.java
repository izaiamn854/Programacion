//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import clases.Tablero;
import clases.Coordenada;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

    }

    private static Coordenada[] leerMovimiento(Scanner entrada) {
        String linea;
        String[] coordenadas;

        Coordenada[] coordenadaOrigenDestino  = new Coordenada[2];


        boolean  acabar = false;

        do{
            System.out.println("Ingrese dos coordenadas (ej. C2 C3) o Q para salir ");
            linea = entrada.nextLine().toUpperCase();
            acabar = linea.equalsIgnoreCase("Q");

            if(!acabar){
                coordenadas = linea.split(" ");
                if (coordenadas.length == 2) {
                    coordenadaOrigenDestino[0] = new Coordenada(coordenadas[0]);
                    coordenadaOrigenDestino[0] = new Coordenada(coordenadas[1]);
                } else {
                    throw new IllegalArgumentException("Formato de coordenada incorrecto solo se pueden poner dos cordenadas.");
                }
            } else {
                coordenadas = null;
            }



        }while(acabar);


        return coordenadas;
    }

}