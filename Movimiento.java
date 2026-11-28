package eightoff.practica4_alg20262.Modelo;

import eightoff.practica4_alg20262.Modelo.DeckOfCards.CartaInglesa;

public class Movimiento {
    private Lugar origen;
    private int indiceOrigen;
    private Lugar destino;
    private int indiceDestino;
    private CartaInglesa carta;

    public Movimiento(Lugar origen, int indiceOrigen, Lugar destino, int indiceDestino, CartaInglesa carta) {
        this.origen = origen;
        this.indiceOrigen = indiceOrigen;
        this.destino = destino;
        this.indiceDestino = indiceDestino;
        this.carta = carta;
    }

    public Lugar getOrigen() {
        return origen;
    }

    public int getIndiceOrigen() {
        return indiceOrigen;
    }

    public Lugar getDestino() {
        return destino;
    }

    public int getIndiceDestino() {
        return indiceDestino;
    }

    public CartaInglesa getCarta() {
        return carta;
    }

    @Override
    public String toString() {
        return carta + ": " + origen + " " + (indiceOrigen + 1)
                + " -> " + destino + " " + (indiceDestino + 1);
    }
}
