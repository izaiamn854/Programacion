package clases;
/**
 * The type Tablero.
 */
public class Tablero {
    private static final int VACIO = 0;

    private  static final String SIMBOLO_FICHA = "\u25CF";
    private static final String SIMBOLO_VACIO = "\u25A1";

    private static final String RESET = "\u001B[0m";
    private static final String BORRAR = "\u001B[H\u001B[2J";

    private static final String[] COLORES = {
            "\u001b[90m",
            "\u001b[91m",
            "\u001b[92m",
            "\u001b[93m",
            "\u001b[94m",
            "\u001b[95m"};
    private static final String[] MARCO_TABLERO = {
            "\u250C", // 0: Esquina superior izquierda ┌
            "\u2510", // 1: Esquina superior derecha  ┐
            "\u2514", // 2: Esquina inferior izquierda  └
            "\u2518", // 3: Esquina inferior derecha  ┘
            "\u2500", // 4: Línea horizontal          ─
            "\u2502", // 5: Línea vertical            │
            "\u251C", // 6: Separador izquierdo       ├
            "\u2524", // 7: Separador derecho         ┤
            "\u252C", // 8: Separador superior        ┬
            "\u2534", // 9: Separador inferior        ┴
            "\u253C"  // 10: Cruce central            ┼
    };
    private static final String[] MARCO_TABLERO_LETRAS = {
            "A",
            "B",
            "C",
            "D",
            "E",
            "F",
            "G",
            "H",
            "I",
            "J",
            "K",
            "L",
            "M",
            "N",
            "Ñ",
            "P",
            "Q",
            "R",
            "S",
            "T",
            "U",
            "V",
            "W",
            "X",
            "Y",
            "Z"
    };
    private static final int[][] DIRECCIONES = { {-1, 0}, {1, 0}, {0, -1}, {0,1} };

    private int[][] tablero;


    /**
     * Instantiates a new Tablero.
     *
     * @param dimension the dimension
     */
    public Tablero(int dimension) {
        if ((dimension >= 5) && (dimension <= 10)) {
            this.tablero = new int[dimension][dimension];

            for (int i = 0; i < this.tablero.length; i++) {
                for (int j = 0; j < this.tablero[i].length; j++) {
                    this.tablero[i][j] = VACIO;
                }
            }
        } else  {
            throw  new IllegalArgumentException("**Error: la dimensión del tablero debe estar comprendida entre 5 y 10.");
        }

    }

    /**
     * Rellenar huecos.
     *
     * @return the int [ ]
     */
    public int getDimension() {
        return this.tablero.length;
    }

    /**
     * Check coordenadas boolean.
     *
     * @param f the f
     * @param c the c
     * @return the boolean
     */
    public boolean checkCoordenadas(int f, int c){
        int dim = this.getDimension();
        return f >= 0 && f < dim && c >= 0 && c < dim;
    }

    /**
     * Es vacia boolean.
     *
     * @param f the f
     * @param c the c
     * @return the boolean
     */
    public boolean esVacia(int f, int c){
        return this.checkCoordenadas(f,c) && this.tablero[f][c] == VACIO;
    }

    private void colocarFicha(int f, int c){
        if(this.checkCoordenadas(f,c) && this.esVacia(f,c)){
            this.tablero[f][c] = (int) (Math.random() * (COLORES.length-1) + 1);
        }
    }

    /**
     * Rellenar huecos.
     */
    public void rellenarHuecos(){
        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[i].length; j++) {
                colocarFicha(i,j);
            }
        }
    }

    /**
     * Mostrar tablero.
     */
    public void mostrarTablero(){
        System.out.print("   ");

        for (int i = 0; i < this.tablero.length; i++) {
            System.out.print(MARCO_TABLERO_LETRAS[i] + " ");
        }
        System.out.println();

        System.out.print("  "+ MARCO_TABLERO[0]);
        for (int i = 0; i < this.tablero.length; i++) {
            if (i < this.tablero.length - 1) {
                System.out.print(MARCO_TABLERO[4] + MARCO_TABLERO[8]);
            } else  {
                System.out.print(MARCO_TABLERO[4] + MARCO_TABLERO[1]);
            }
        }
        System.out.println();
        for (int i = 0; i < this.tablero.length; i++) {
            System.out.printf("%2d", i+1);
            System.out.print(MARCO_TABLERO[5]);
            for (int j = 0; j < this.tablero.length; j++) {
                if (this.tablero[i][j] != VACIO) {
                    System.out.print(COLORES[this.tablero[i][j]] + SIMBOLO_FICHA + RESET + MARCO_TABLERO[5]);
                } else {
                    System.out.print(COLORES[this.tablero[i][j]] + SIMBOLO_VACIO + RESET + MARCO_TABLERO[5]);
                }
            }

            System.out.println();
            if (i < this.tablero.length - 1) {
                System.out.print("  ");
                System.out.print(MARCO_TABLERO[6]);

                for (int j = 0; j < this.tablero.length; j++) {
                    if (j < this.tablero.length - 1) {
                        System.out.print(MARCO_TABLERO[4] + MARCO_TABLERO[10]);
                    } else {
                        System.out.print(MARCO_TABLERO[4] + MARCO_TABLERO[7]);
                    }
                }
                System.out.println();
            }
        }
        System.out.print("  "+ MARCO_TABLERO[2]);
        for (int i = 0; i < this.tablero.length; i++) {
            if (i < this.tablero.length - 1) {
                System.out.print(MARCO_TABLERO[4] + MARCO_TABLERO[9]);
            } else  {
                System.out.print(MARCO_TABLERO[4] + MARCO_TABLERO[3]);
            }
        }

    }

    /**
     * Obtener ficha int.
     *
     * @param f the f
     * @param c the c
     * @return the int
     */
    public int obtenerFicha(int f, int c){
        int ficha = -1;

        if(checkCoordenadas(f,c)){
            ficha = this.tablero[f][c];
        }
        return ficha;
    }

    private boolean checkCoordenada(Coordenada coordenada) {
        boolean coordenadaValida = false;

        if (coordenada.getFila() >= 0 &&
                coordenada.getFila() < this.tablero.length &&
                coordenada.getColumna() >= 0 &&
                coordenada.getColumna() < this.tablero.length) {

            coordenadaValida = true;
        }

        return coordenadaValida;
    }

    private int obtenerFicha(Coordenada coordenada) {
        int ficha ;
        ficha = this.tablero[coordenada.getFila()][coordenada.getColumna()];
        return ficha;
    }

    private void colocarFicha(Coordenada coordenada, int ficha){
        this.tablero[coordenada.getFila()][coordenada.getColumna()] = ficha;
    }
    private boolean sonAdyacentes(Coordenada[] coordenadas) {
        Coordenada coordenada1 = coordenadas[0];
        Coordenada coordenada2 = coordenadas[1];

        boolean adyacentes = false;
        int i = 0;

        while (i < DIRECCIONES.length && !adyacentes) {
            if (coordenada1.getFila() + DIRECCIONES[i][0] == coordenada2.getFila()
            && coordenada1.getColumna() + DIRECCIONES[i][1] == coordenada2.getColumna()) {
                adyacentes = true;
            }
            i++;
        }
        return adyacentes;
    }
    public void intercambiarFichas(Coordenada[] coordenadas){
        Coordenada coordenada1 = coordenadas[0];
        Coordenada coordenada2 = coordenadas[1];
        int ficha1;
        int ficha2;

        if(sonAdyacentes(coordenadas)){
            ficha1 = obtenerFicha(coordenada1);
            ficha2 = obtenerFicha(coordenada2);

            colocarFicha(coordenada1, ficha2);
            colocarFicha(coordenada2, ficha1);
        } else {
            throw new IllegalArgumentException("**Error: Las fichas no son adyacentes.");
        }
    }

    private boolean[][] detectarCombinacionHorizontales() {
        boolean[][] combinacionHorizontales = new boolean[getDimension()][getDimension()];

        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[i].length - 2; j++) {

                if (this.tablero[i][j] != VACIO
                        && this.tablero[i][j] == this.tablero[i][j + 1]
                        && this.tablero[i][j] == this.tablero[i][j + 2]) {

                    combinacionHorizontales[i][j] = true;
                    combinacionHorizontales[i][j + 1] = true;
                    combinacionHorizontales[i][j + 2] = true;
                }
            }
        }

        return combinacionHorizontales;
    }
    private boolean[][] detectarCombinacionVerticales() {
        boolean[][] combinacionVerticales = new boolean[getDimension()][getDimension()];

        for (int i = 0; i < this.tablero.length - 2; i++) {
            for (int j = 0; j < this.tablero[i].length; j++) {

                if (this.tablero[i][j] != VACIO
                        && this.tablero[i][j] == this.tablero[i + 1][j]
                        && this.tablero[i][j] == this.tablero[i + 2][j]) {

                    combinacionVerticales[i][j] = true;
                    combinacionVerticales[i + 1][j] = true;
                    combinacionVerticales[i + 2][j] = true;
                }
            }
        }

        return combinacionVerticales;
    }

    private boolean[][] detectarCombinaciones(){
        boolean[][] combinacion = new boolean[getDimension()][getDimension()];
        boolean[][] combinacionHorizontales = detectarCombinacionHorizontales();
        boolean[][] combinacionVerticales = detectarCombinacionVerticales();


        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[i].length; j++) {

                if (combinacionHorizontales[i][j] || combinacionVerticales[i][j]) {
                    combinacion[i][j] = true;
                }
            }
        }

        return combinacion;
    }

    private int eliminarFichas(boolean[][] combinaciones){
        int fichasEliminadas = 0;

        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[i].length; j++) {

                if (combinaciones[i][j]) {
                    this.tablero[i][j] = VACIO;
                    fichasEliminadas++;
                }
            }
        }
        return fichasEliminadas;
    }

    public int resolverCombinacion(){
        int fichasEliminadas = 0;
        boolean[][] combinaciones;
        boolean combinacion;
        do {
            int fila = 0;
            int columna = 0;
            combinacion = false;

            combinaciones = detectarCombinaciones();
            fichasEliminadas += eliminarFichas(combinaciones);
            aplicarGravedad();
            rellenarHuecos();
            combinaciones = detectarCombinaciones();

            while (fila < this.tablero.length && !combinacion) {
                columna = 0;
                while (columna < this.tablero.length && !combinacion ){
                    if (combinaciones[fila][columna]){
                        combinacion = true;
                    }
                    columna++;
                }
                fila++;
            }

        }while(combinacion);

        return fichasEliminadas;
    }

    public void aplicarGravedad() {
        for (int j = 0; j < this.tablero.length; j++) {
            for (int i = this.tablero.length - 1; i > 0; i--) {

                if (this.tablero[i][j] == VACIO) {

                    int k = i - 1;

                    while (k >= 0 && this.tablero[k][j] == VACIO) {
                        k--;
                    }

                    if (k >= 0) {
                        this.tablero[i][j] = this.tablero[k][j];
                        this.tablero[k][j] = VACIO;
                    }
                }
            }
        }
    }

}

