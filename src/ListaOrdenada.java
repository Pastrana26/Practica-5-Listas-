import Excepciones.ExcepcionDeListaVacia;

public class ListaOrdenada<E extends Comparable<E>> implements Lista<E> {

    private static class Nodo<E> {
        E dato;
        Nodo<E> sig;
        Nodo(E dato) { this.dato = dato; }
    }

    private Nodo<E> cabeza;
    private int size;

    @Override
    public void addOrd(E item) {
        Nodo<E> nuevo = new Nodo<>(item);

        if (cabeza == null || item.compareTo(cabeza.dato) <= 0) {
            nuevo.sig = cabeza;
            cabeza = nuevo;
        } else {
            Nodo<E> aux = cabeza;
            while (aux.sig != null && item.compareTo(aux.sig.dato) > 0)
                aux = aux.sig;

            nuevo.sig = aux.sig;
            aux.sig = nuevo;
        }

        size++;
    }

    @Override public void addLast(E item) {}
    @Override public void addFirst(E item) {}
    @Override public void addEnesima(E item, int i) {}

    @Override
    public E removeLast() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        if (size == 1) {
            E temp = cabeza.dato;
            cabeza = null;
            size--;
            return temp;
        }
        Nodo<E> aux = cabeza;
        while (aux.sig.sig != null) aux = aux.sig;
        E temp = aux.sig.dato;
        aux.sig = null;
        size--;
        return temp;
    }

    @Override
    public E removeFirst() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        E temp = cabeza.dato;
        cabeza = cabeza.sig;
        size--;
        return temp;
    }

    @Override
    public E removeEnesima(int i) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();

        if (i == 0) return removeFirst();

        Nodo<E> aux = cabeza;
        for (int j = 0; j < i - 1; j++) aux = aux.sig;

        E temp = aux.sig.dato;
        aux.sig = aux.sig.sig;
        size--;
        return temp;
    }

    @Override
    public E removeItem(E item) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        if (cabeza.dato.equals(item)) return removeFirst();
        Nodo<E> aux = cabeza;
        while (aux.sig != null && !aux.sig.dato.equals(item)) aux = aux.sig;
        if (aux.sig == null) return null;
        E temp = aux.sig.dato;
        aux.sig = aux.sig.sig;
        size--;
        return temp;
    }

    @Override
    public E first() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        return cabeza.dato;
    }

    @Override
    public E last() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        Nodo<E> aux = cabeza;
        while (aux.sig != null) aux = aux.sig;
        return aux.dato;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public boolean isFull() { return false; }

    @Override
    public E getItem(int i) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        Nodo<E> aux = cabeza;
        for (int j = 0; j < i; j++) aux = aux.sig;
        return aux.dato;
    }

    @Override
    public int search(E item) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        Nodo<E> aux = cabeza;
        int pos = 0;
        while (aux != null) {
            if (aux.dato.equals(item)) return pos;
            pos++;
            aux = aux.sig;
        }
        return -1;
    }

    @Override
    public void clear() {
        cabeza = null;
        size = 0;
    }
}
