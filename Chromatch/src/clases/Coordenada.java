package clases;

public class Coordenada {
    private int fila;
    private int columna;

    public Coordenada(String coordenada) {
        char letra;
        int numero;

        if (coordenada == null || coordenada.length() < 2) {
            throw new IllegalArgumentException("Formato de coordenada incorrecto.");
        } else {
            letra = coordenada.toUpperCase().charAt(0);
            try {
                numero = Integer.parseInt(coordenada.substring(1));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Formato de coordenada incorrecto.");
            }

            if (letra < 'A' || letra > 'Z' || numero < 1) {
                throw new IllegalArgumentException("Formato de coordenada incorrecto.");
            } else {
                this.columna = letra - 'A';
                this.fila = numero - 1;
            }
        }
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

}
