package eightoff.practica4_alg20262.Modelo.DeckOfCards;

/*
 * Carta de la baraja inglesa.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
public class CartaInglesa extends Carta {

    public CartaInglesa(int valor, Palo figura, String color) {
        super(valor, figura, color);
    }

    /*
     * Compara dos cartas. Primero se compara el valor (el As es la más baja)
     * y si el valor es igual, se compara el palo (según su peso).
     * @return negativo si esta carta es menor, 0 si son iguales, positivo si es mayor
     */
    @Override
    public int compareTo(Carta otra) {
        if (getValorBajo() != otra.getValorBajo()) {
            return getValorBajo() - otra.getValorBajo();
        }
        return palo.getPeso() - otra.palo.getPeso();
    }
}
