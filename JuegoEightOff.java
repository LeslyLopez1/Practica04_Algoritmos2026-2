package eightoff.practica4_alg20262.Modelo;

import eightoff.practica4_alg20262.Modelo.DeckOfCards.CartaInglesa;
import eightoff.practica4_alg20262.Modelo.DeckOfCards.Mazo;
import eightoff.practica4_alg20262.Modelo.DeckOfCards.Palo;
import eightoff.practica4_alg20262.Modelo.Listas.ListaSimple;

import java.util.ArrayList;

public class JuegoEightOff {
    private Mazo mazo;
    private ArrayList<ListaSimple<CartaInglesa>> columnas;
    private ArrayList<ListaSimple<CartaInglesa>> fundaciones;
    private CartaInglesa[] celdas;
    private ListaSimple<Movimiento> historial;
    private boolean terminado;
    private boolean ganado;

    public JuegoEightOff() {
        iniciarNuevoJuego();
    }

    public void iniciarNuevoJuego() {
        mazo = new Mazo();
        columnas = new ArrayList<>();
        fundaciones = new ArrayList<>();
        celdas = new CartaInglesa[8];
        historial = new ListaSimple<>();
        terminado = false;
        ganado = false;

        for (int i = 0; i < 4; i++) {
            fundaciones.add(new ListaSimple<>());
        }

        for (int i = 0; i < 8; i++) {
            ListaSimple<CartaInglesa> columna = new ListaSimple<>();
            for (int j = 0; j < 6; j++) {
                CartaInglesa carta = mazo.obtenerUnaCarta();
                carta.makeFaceUp();
                columna.insertaFinal(carta);
            }
            columnas.add(columna);
        }

        for (int i = 0; i < 4; i++) {
            CartaInglesa carta = mazo.obtenerUnaCarta();
            carta.makeFaceUp();
            celdas[i] = carta;
        }

        actualizarEstado();
    }

    public boolean moverAColumna(Lugar origen, int indiceOrigen, int columnaDestino) {
        if (terminado) {
            return false;
        }
        if (origen == Lugar.FUNDACION) {
            return false;
        }
        if (origen == Lugar.COLUMNA && indiceOrigen == columnaDestino) {
            return false;
        }
        CartaInglesa carta = verCarta(origen, indiceOrigen);
        if (carta == null) {
            return false;
        }
        if (!puedeIrAColumna(carta, columnaDestino)) {
            return false;
        }
        realizarMovimiento(origen, indiceOrigen, Lugar.COLUMNA, columnaDestino, carta);
        return true;
    }

    public boolean moverColumnaACelda(int columnaOrigen, int celdaDestino) {
        if (terminado) {
            return false;
        }
        CartaInglesa carta = verCarta(Lugar.COLUMNA, columnaOrigen);
        if (carta == null) {
            return false;
        }
        if (celdas[celdaDestino] != null) {
            return false;
        }
        realizarMovimiento(Lugar.COLUMNA, columnaOrigen, Lugar.CELDA, celdaDestino, carta);
        return true;
    }

    public boolean moverAFundacion(Lugar origen, int indiceOrigen) {
        if (terminado || origen == Lugar.FUNDACION) {
            return false;
        }
        CartaInglesa carta = verCarta(origen, indiceOrigen);
        if (carta == null) {
            return false;
        }
        if (!puedeIrAFundacion(carta)) {
            return false;
        }
        int fundacion = carta.getPalo().ordinal();
        realizarMovimiento(origen, indiceOrigen, Lugar.FUNDACION, fundacion, carta);
        return true;
    }

    public boolean deshacerMovimiento() {
        if (terminado || historial.estaVacia()) {
            return false;
        }
        Movimiento m = historial.eliminaInicio();
        quitarCarta(m.getDestino(), m.getIndiceDestino());
        ponerCarta(m.getOrigen(), m.getIndiceOrigen(), m.getCarta());
        return true;
    }

    private void realizarMovimiento(Lugar origen, int indiceOrigen, Lugar destino, int indiceDestino, CartaInglesa carta) {
        quitarCarta(origen, indiceOrigen);
        ponerCarta(destino, indiceDestino, carta);
        historial.insertaInicio(new Movimiento(origen, indiceOrigen, destino, indiceDestino, carta));
        actualizarEstado();
    }


    private boolean puedeIrAColumna(CartaInglesa carta, int columna) {
        CartaInglesa tope = columnas.get(columna).verFinal();
        if (tope == null) {
            return carta.esRey();
        }
        return carta.sePuedeColocarSobre(tope);
    }

    private boolean puedeIrAFundacion(CartaInglesa carta) {
        ListaSimple<CartaInglesa> fundacion = fundaciones.get(carta.getPalo().ordinal());
        return carta.getValorBajo() == fundacion.size() + 1;
    }

    public CartaInglesa verCarta(Lugar lugar, int indice) {
        if (lugar == Lugar.COLUMNA) {
            return columnas.get(indice).verFinal();
        }
        if (lugar == Lugar.CELDA) {
            return celdas[indice];
        }
        return fundaciones.get(indice).verInicio();
    }

    private void quitarCarta(Lugar lugar, int indice) {
        if (lugar == Lugar.COLUMNA) {
            columnas.get(indice).eliminaFinal();
        } else if (lugar == Lugar.CELDA) {
            celdas[indice] = null;
        } else {
            fundaciones.get(indice).eliminaInicio();
        }
    }

    private void ponerCarta(Lugar lugar, int indice, CartaInglesa carta) {
        if (lugar == Lugar.COLUMNA) {
            columnas.get(indice).insertaFinal(carta);
        } else if (lugar == Lugar.CELDA) {
            celdas[indice] = carta;
        } else {
            fundaciones.get(indice).insertaInicio(carta);
        }
    }

    private int primeraCeldaVacia() {
        for (int i = 0; i < 8; i++) {
            if (celdas[i] == null) {
                return i;
            }
        }
        return -1;
    }

    private ArrayList<Movimiento> listarMovimientos() {
        ArrayList<Movimiento> lista = new ArrayList<>();

        //1.a fundation
        for (int c = 0; c < 8; c++) {
            CartaInglesa carta = verCarta(Lugar.COLUMNA, c);
            if (carta != null && puedeIrAFundacion(carta)) {
                lista.add(new Movimiento(Lugar.COLUMNA, c, Lugar.FUNDACION, carta.getPalo().ordinal(), carta));
            }
        }
        for (int i = 0; i < 8; i++) {
            CartaInglesa carta = celdas[i];
            if (carta != null && puedeIrAFundacion(carta)) {
                lista.add(new Movimiento(Lugar.CELDA, i, Lugar.FUNDACION, carta.getPalo().ordinal(), carta));
            }
        }

        //2.de celda a columna
        for (int i = 0; i < 8; i++) {
            CartaInglesa carta = celdas[i];
            if (carta == null) {
                continue;
            }
            for (int c = 0; c < 8; c++) {
                if (puedeIrAColumna(carta, c)) {
                    lista.add(new Movimiento(Lugar.CELDA, i, Lugar.COLUMNA, c, carta));
                }
            }
        }

        //3.columna a columna
        for (int c = 0; c < 8; c++) {
            CartaInglesa carta = verCarta(Lugar.COLUMNA, c);
            if (carta == null) {
                continue;
            }
            for (int d = 0; d < 8; d++) {
                if (d == c || !puedeIrAColumna(carta, d)) {
                    continue;
                }
                boolean destinoVacio = columnas.get(d).estaVacia();
                boolean reySolo = columnas.get(c).size() == 1;
                if (destinoVacio && reySolo) {
                    continue;
                }
                lista.add(new Movimiento(Lugar.COLUMNA, c, Lugar.COLUMNA, d, carta));
            }
        }

        //4.columna a celda
        int celdaVacia = primeraCeldaVacia();
        if (celdaVacia != -1) {
            for (int c = 0; c < 8; c++) {
                CartaInglesa carta = verCarta(Lugar.COLUMNA, c);
                if (carta != null && !estaEnSecuencia(c)) {
                    lista.add(new Movimiento(Lugar.COLUMNA, c, Lugar.CELDA, celdaVacia, carta));
                }
            }
            for (int c = 0; c < 8; c++) {
                CartaInglesa carta = verCarta(Lugar.COLUMNA, c);
                if (carta != null && estaEnSecuencia(c)) {
                    lista.add(new Movimiento(Lugar.COLUMNA, c, Lugar.CELDA, celdaVacia, carta));
                }
            }
        }
        return lista;
    }

    public Movimiento buscarMovimiento() {
        Movimiento ultimo = historial.verInicio();
        for (Movimiento m : listarMovimientos()) {
            boolean regresaLaMismaCarta = ultimo != null
                    && m.getCarta() == ultimo.getCarta()
                    && m.getOrigen() == ultimo.getDestino()
                    && m.getDestino() == ultimo.getOrigen();
            if (!regresaLaMismaCarta) {
                return m;
            }
        }
        return null;
    }

    private boolean estaEnSecuencia(int columna) {
        ListaSimple<CartaInglesa> lista = columnas.get(columna);
        if (lista.size() == 1) {
            return lista.verFinal().esRey();
        }
        if (lista.size() < 2) {
            return false;
        }
        CartaInglesa ultima = lista.obtener(lista.size() - 1);
        CartaInglesa anterior = lista.obtener(lista.size() - 2);
        return ultima.sePuedeColocarSobre(anterior);
    }

    public Movimiento darPista() {
        if (terminado) {
            return null;
        }
        return buscarMovimiento();
    }

    private void actualizarEstado() {
        if (getCantidadEnFundaciones() == 52) {
            ganado = true;
            terminado = true;
        } else if (buscarMovimiento() == null) {
            terminado = true;
        }
    }

    public ListaSimple<CartaInglesa> getColumna(int indice) {
        return columnas.get(indice);
    }

    public CartaInglesa getCelda(int indice) {
        return celdas[indice];
    }

    public CartaInglesa getTopeFundacion(int indice) {
        return fundaciones.get(indice).verInicio();
    }

    public Palo getPaloFundacion(int indice) {
        return Palo.values()[indice];
    }

    public int getCantidadEnFundaciones() {
        int total = 0;
        for (ListaSimple<CartaInglesa> fundacion : fundaciones) {
            total = total + fundacion.size();
        }
        return total;
    }

    public int getCantidadMovimientos() {
        return historial.size();
    }

    public boolean hayMovimientos() {
        return !historial.estaVacia();
    }

    public boolean isTerminado() {
        return terminado;
    }

    public boolean isGanado() {
        return ganado;
    }
}