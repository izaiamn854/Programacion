package clases;

public class Coordenada {
    private int fila;
    private int columna;

    public Coordenada(String coordenada) {
        char letra;


        if (coordenada.length() < 2) {
            throw new IllegalArgumentException("Formato de coordenada incorrecto.");
        }
        letra = coordenada.toUpperCase().charAt(0);
        if (letra < 'A' || letra > 'Z') {
            throw new IllegalArgumentException("Formato de coordenada incorrecto.");
        }

        this.columna = letra - 'A';
        this.fila = Integer.parseInt(coordenada.substring(1)) - 1;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

}
