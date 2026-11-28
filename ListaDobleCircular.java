package eightoff.practica4_alg20262.Modelo.Listas;


public class ListaDobleCircular<T> {
    private NodoDoble<T> inicio;
    private NodoDoble<T> fin;
    private int size;

    public ListaDobleCircular() {
        inicio = null;
        fin = null;
        size = 0;
    }

    public void insertaInicio(T dato) {
        NodoDoble<T> n = new NodoDoble<>();
        n.setInfo(dato);
        if (inicio == null) {
            inicio = n;
            fin = n;
            n.setSig(inicio);
            n.setAnt(inicio);
        } else {
            n.setSig(inicio);
            inicio.setAnt(n);
            inicio = n;
            fin.setSig(inicio);
            n.setAnt(fin);
        }
        size++;
    }

    public void insertaFin(T dato) {
        NodoDoble<T> n = new NodoDoble<>();
        n.setInfo(dato);
        if (inicio == null) {
            inicio = n;
            fin = n;
            n.setSig(inicio);
            n.setAnt(inicio);
        } else {
            n.setSig(inicio);
            inicio.setAnt(n);
            fin.setSig(n);
            n.setAnt(fin);
            fin = n;
        }
        size++;
    }

    public T eliminaInicio() {
        if (inicio == null) {
            return null;
        }
        T dato = inicio.getInfo();
        if (inicio == fin) {
            inicio = null;
            fin = null;
        } else {
            fin.setSig(inicio.getSig());
            inicio = inicio.getSig();
            inicio.setAnt(fin);
        }
        size--;
        return dato;
    }

    public T eliminaFin() {
        if (inicio == null) {
            return null;
        }
        T dato = fin.getInfo();
        if (inicio == fin) {
            inicio = null;
            fin = null;
        } else {
            NodoDoble<T> r = fin.getAnt();
            r.setSig(inicio);
            inicio.setAnt(r);
            fin = r;
        }
        size--;
        return dato;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public int size() {
        return size;
    }

    public String mostrarLista() {
        String texto = "";
        if (inicio == null) {
            return texto;
        }
        NodoDoble<T> r = inicio;
        do {
            texto = texto + r.getInfo() + " ";
            r = r.getSig();
        } while (r != inicio);
        return texto;
    }

    @Override
    public String toString() {
        return mostrarLista();
    }
}
