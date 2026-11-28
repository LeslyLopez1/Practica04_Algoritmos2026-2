package eightoff.practica4_alg20262.Modelo.DeckOfCards;

import eightoff.practica4_alg20262.Modelo.Listas.ListaDobleCircular;

import java.util.ArrayList;
import java.util.Collections;

/*
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
public class Mazo {
    private ListaDobleCircular<CartaInglesa> cartas = new ListaDobleCircular<>();

    public Mazo() {
        llenar();
        mezclar();
    }

    /**
     * Saca la carta de arriba del mazo.
     * @return la carta, o null si ya no hay cartas
     */
    public CartaInglesa obtenerUnaCarta() {
        return cartas.eliminaInicio();
    }

    public int cantidadCartas() {
        return cartas.size();
    }

    /**
     * Mezcla el mazo: pasa las cartas a un ArrayList, las revuelve
     * y las vuelve a meter en la lista doble circular.
     */
    public void mezclar() {
        ArrayList<CartaInglesa> temporal = vaciarEnArrayList();
        Collections.shuffle(temporal);
        llenarDesdeArrayList(temporal);
    }

    /**
     * Ordena el mazo de menor a mayor usando compareTo de la carta.
     */
    public void ordenar() {
        ArrayList<CartaInglesa> temporal = vaciarEnArrayList();
        Collections.sort(temporal);
        llenarDesdeArrayList(temporal);
    }

    private void llenar() {
        for (int i = 2; i <= 14; i++) {
            for (Palo palo : Palo.values()) {
                CartaInglesa c = new CartaInglesa(i, palo, palo.getColor());
                cartas.insertaFin(c);
            }
        }
    }

    // saca todas las cartas de la lista y las regresa en un ArrayList
    private ArrayList<CartaInglesa> vaciarEnArrayList() {
        ArrayList<CartaInglesa> temporal = new ArrayList<>();
        while (!cartas.estaVacia()) {
            temporal.add(cartas.eliminaInicio());
        }
        return temporal;
    }

    // mete en la lista todas las cartas del ArrayList
    private void llenarDesdeArrayList(ArrayList<CartaInglesa> temporal) {
        for (CartaInglesa c : temporal) {
            cartas.insertaFin(c);
        }
    }

    @Override
    public String toString() {
        return cartas.toString();
    }
}
