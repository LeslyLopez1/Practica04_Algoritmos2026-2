package eightoff.practica4_alg20262.Modelo.Listas;

public class NodoDoble<T> {
    private T info;
    private NodoDoble<T> sig;
    private NodoDoble<T> ant;

    public NodoDoble() {
        info = null;
        sig = null;
        ant = null;
    }

    public T getInfo() {
        return info;
    }

    public void setInfo(T info) {
        this.info = info;
    }

    public NodoDoble<T> getSig() {
        return sig;
    }

    public void setSig(NodoDoble<T> sig) {
        this.sig = sig;
    }

    public NodoDoble<T> getAnt() {
        return ant;
    }

    public void setAnt(NodoDoble<T> ant) {
        this.ant = ant;
    }

    @Override
    public String toString() {
        return "" + info;
    }
}
