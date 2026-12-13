package clases;

public class Partida {

    private String jugador;
    private int puntuacion;
    private Tablero tablero;
    private static final String LINEA_HORIZONTAL = "\u2500";
    private static final String TITULO = "CHROMA\u001b[92mTCH\u001b[0m";
    private  static final int PUNTOS_FICHA = 10;
    private int objetivo;
    private int movimientosRestantes;
    private int movimientosMaximos;

    public Partida(String nombre, int dimension, int objetivo, int movimientosMaximos) {
        this.jugador = nombre;
        this.puntuacion = 0;
        this.tablero = new Tablero(dimension);
        this.tablero.rellenarHuecos();
        this.tablero.resolverCombinacion();
        if(objetivo <= 0 || movimientosMaximos <= 0){
            throw new IllegalArgumentException("**Error: objetivo o numero de movimientos es 0 o menor");
        }
        this.objetivo = objetivo;
        this.movimientosMaximos = movimientosMaximos;
        this.movimientosRestantes = this.movimientosMaximos;

    }


    public void mostrar() {

        int ancho = this.tablero.getDimension() * 2;
        int espacios = 3 + (ancho - 9) / 2;
        int porcentaje = ancho;

        for (int i = 0; i < espacios; i++) {
            System.out.print(" ");
        }
        System.out.println(TITULO);

        System.out.print("   ");
        for (int i = 0; i < this.tablero.getDimension() * 2; i++) {
            if (i < (this.tablero.getDimension() * 2) - 1) {
                System.out.print(LINEA_HORIZONTAL);
            }
        }

        System.out.println();
        this.tablero.mostrarTablero();
        System.out.printf("Puntuacion: %d",puntuacion);



    }

    public int realizarMovimiento(Coordenada[] coordenadas){
        int fichasEliminadas;
        this.tablero.intercambiarFichas(coordenadas);
        fichasEliminadas = this.tablero.resolverCombinacion();
        if (fichasEliminadas > 0){
            this.movimientosRestantes--;
        }
        this.puntuacion += PUNTOS_FICHA * fichasEliminadas;
        return fichasEliminadas;
    }
    public boolean haGanado(){
        boolean haGanado = false;

        if (this.puntuacion>= this.objetivo){
            haGanado = true;
        }

        return haGanado;
    }

    public boolean haFinalizado(){
        boolean haFinalizado = false;

        if (haGanado() || movimientosRestantes == 0){
            haFinalizado = true;
        }
        return haFinalizado;
    }
}
