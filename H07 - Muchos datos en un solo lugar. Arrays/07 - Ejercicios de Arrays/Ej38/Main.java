import java.util.Scanner;

public class Main {

    public static char[] COLUMNA = {'a','b','c','d','e','f','g','h'};
    public static int[] FILA = {1,2,3,4,5,6,7,8};

    public static void main(String[] args) {
        int fil = 0;
        int col = 0;

        String posicionAfil;
        String[][] tablero = new String[FILA.length][COLUMNA.length];

        for (int i = 0; i < FILA.length; i++) {
            for (int j = 0; j < COLUMNA.length; j++) {
                tablero[i][j] = COLUMNA[j] + String.valueOf(FILA[i]);
            }
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca la posición del alfil: ");
        posicionAfil = sc.nextLine().toLowerCase();

        for (int i = 0; i < FILA.length; i++) {
            for (int j = 0; j < COLUMNA.length; j++) {
                if (tablero[i][j].equals(posicionAfil)) {
                    fil = i;
                    col = j;
                }
            }
        }
        System.out.println("El afil puede moverse a las siguientes posiciones: ");
        for (int i = tablero.length; i > 0; i--) {
            if (fil - i >= 0 && col - i >= 0) {
                System.out.print(tablero[fil - i][col - i] + " ");
            }
            if (fil - i >= 0 && col + i <= COLUMNA.length - 1) {
                System.out.print(tablero[fil - i][col + i] + " ");
            }
            if (fil + i <= FILA.length - 1 && col - i >= 0) {
                System.out.print(tablero[fil + i][col - i] + " ");
            }
            if (fil + i <= FILA.length - 1 && col + i <= COLUMNA.length - 1) {
                System.out.print(tablero[fil + i][col + i] + " ");
            }
        }
        sc.close();
    }
}