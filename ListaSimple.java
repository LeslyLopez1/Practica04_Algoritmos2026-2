package eightoff.practica4_alg20262.Modelo.Listas;

public class ListaSimple<T> {
    private Nodo<T> inicio;
    private int size;

    public ListaSimple() {
        inicio = null;
        size = 0;
    }

    public void insertaInicio(T dato) {
        Nodo<T> n = new Nodo<>();
        n.setInfo(dato);
        n.setSig(inicio);
        inicio = n;
        size++;
    }

    public void insertaFinal(T dato) {
        Nodo<T> n = new Nodo<>();
        n.setInfo(dato);
        if (inicio == null) {
            inicio = n;
        } else {
            Nodo<T> r = inicio;
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(n);
            n.setSig(null);
        }
        size++;
    }

     public T eliminaInicio() {
        if (inicio == null) {
            return null;
        }
        T dato = inicio.getInfo();
        inicio = inicio.getSig();
        size--;
        return dato;
    }

    public T eliminaFinal() {
        if (inicio == null) {
            return null;
        }
        T dato;
        if (inicio.getSig() == null) {
            dato = inicio.getInfo();
            inicio = null;
        } else {
            Nodo<T> r = inicio;
            Nodo<T> a = r;
            while (r.getSig() != null) {
                a = r;
                r = r.getSig();
            }
            dato = r.getInfo();
            a.setSig(null);
        }
        size--;
        return dato;
    }

    public T verInicio() {
        if (inicio == null) {
            return null;
        }
        return inicio.getInfo();
    }

    public T verFinal() {
        if (inicio == null) {
            return null;
        }
        Nodo<T> r = inicio;
        while (r.getSig() != null) {
            r = r.getSig();
        }
        return r.getInfo();
    }


    public T obtener(int posicion) {
        if (posicion < 0 || posicion >= size) {
            return null;
        }
        Nodo<T> r = inicio;
        for (int i = 0; i < posicion; i++) {
            r = r.getSig();
        }
        return r.getInfo();
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public int size() {
        return size;
    }

    public String mostrarLista() {
        String texto = "";
        Nodo<T> r = inicio;
        while (r != null) {
            texto = texto + r.getInfo() + " ";
            r = r.getSig();
        }
        return texto;
    }

    @Override
    public String toString() {
        return mostrarLista();
    }
}
