package clases;

public class Partida {

    private String jugador;
    private int puntuacion;
    private Tablero tablero;
    private static final String LINEA_HORIZONTA = "\u2500";
    private static final String TITULO = "CHROMA\u001b[92mTCH\u001b[0m";

    public Partida(String nombre, int dimension) {
    this.jugador = nombre;
    this.puntuacion = 0;
    this.tablero = new Tablero(dimension);
    }

    public void mostrar() {
        int ancho = this.tablero.getDimension() * 2;
        int espacios = (ancho - 9) / 2;

        System.out.print("   ");
        System.out.printf("%" + (espacios + 9) + "s%n", TITULO);

        System.out.print("   ");
        for (int i = 0; i < this.tablero.getDimension() * 2; i++) {
            if (i < (this.tablero.getDimension() * 2) - 1) {
                System.out.print(LINEA_HORIZONTA);
            }
        }

        System.out.println();
        this.tablero.mostrarTablero();
    }


}
