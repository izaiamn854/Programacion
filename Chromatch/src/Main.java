//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import clases.Tablero;
import clases.Coordenada;
import clases.Partida;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Partida partida;
        Scanner entrada = new Scanner(System.in);

        partida = iniciarPartida(entrada);
        jugarPartida(entrada, partida);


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
                    coordenadaOrigenDestino[1] = new Coordenada(coordenadas[1]);
                    acabar = true;
                } else {
                    throw new IllegalArgumentException("Formato de coordenada incorrecto solo se pueden poner dos cordenadas.");
                }
            } else {
                coordenadaOrigenDestino = null;
            }



        }while(!acabar);


        return coordenadaOrigenDestino;
    }
    public static Partida iniciarPartida(Scanner entrada) {

        String nombre;

        System.out.println("Iniciando partida");
        System.out.print("Nombre del jugador: ");
        nombre = entrada.nextLine();

        Partida partida = new Partida(nombre,8);

        return partida;
    }
    public static void  jugarPartida(Scanner entrada,Partida partida){
        Coordenada[] movimiento;
        boolean  acabar = false;
        do {
            movimiento = leerMovimiento(entrada);

            if(movimiento != null){}
            else{
                acabar = true;
            }

        }while (!acabar);
    }

}