//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import clases.Tablero;
import clases.Coordenada;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

    }

    private static String[] leerMovimiento(Scanner entrada) {
        String linea;
        String[] coordenadas;
        boolean  acabar = false;

        do{
            System.out.println("Ingrese dos coordenadas (ej. C2 C3) o Q para salir ");
            linea = entrada.nextLine().toUpperCase();
            acabar = linea.equalsIgnoreCase("Q");

            if(!acabar){
                coordenadas = linea.split(" ");
                if (coordenadas.length == 2) {
                    for(String coordenada : coordenadas){
                        try {
                            if (coordenada.charAt(0) <= 'A' || coordenada.charAt(0) >= 'Z' &&  Integer.parseInt(coordenada.substring(1)) <= 0 ) {
                                throw new IllegalArgumentException("Formato de coordenada incorrecto no es una letra valida.");
                            } else {
                                acabar = true;
                            }
                        } catch (NumberFormatException e){
                            System.out.println("Formato de coordenada incorrecto no son numeros.");
                        }

                    }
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