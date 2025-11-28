import Excepciones.ExcepcionDeListaLlena;
import Excepciones.ExcepcionDeListaVacia;

public class ListaEstatica<E> implements Lista<E> {

    private E[] datos;
    private int size;

    @SuppressWarnings("unchecked")
    public ListaEstatica(int capacidad) {
        datos = (E[]) new Object[capacidad];
        size = 0;
    }

    @Override
    public void addLast(E item) throws ExcepcionDeListaLlena {
        if (isFull()) throw new ExcepcionDeListaLlena("La lista está llena.");
        datos[size++] = item;
    }

    @Override
    public void addFirst(E item) throws ExcepcionDeListaLlena {
        if (isFull()) throw new ExcepcionDeListaLlena("La lista está llena.");
        for (int i = size; i > 0; i--) datos[i] = datos[i - 1];
        datos[0] = item;
        size++;
    }

    @Override
    public void addEnesima(E item, int i) throws ExcepcionDeListaLlena {
        if (isFull()) throw new ExcepcionDeListaLlena("La lista está llena.");
        if (i < 0 || i > size) throw new IndexOutOfBoundsException();
        for (int j = size; j > i; j--) datos[j] = datos[j - 1];
        datos[i] = item;
        size++;
    }

    @Override
    public void addOrd(E item) throws ExcepcionDeListaLlena {
        // Se deja vacío por instrucción de la práctica
    }

    @Override
    public E removeLast() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        E temp = datos[--size];
        return temp;
    }

    @Override
    public E removeFirst() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        E temp = datos[0];
        for (int i = 0; i < size - 1; i++) datos[i] = datos[i + 1];
        size--;
        return temp;
    }

    @Override
    public E removeEnesima(int i) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        E temp = datos[i];
        for (int j = i; j < size - 1; j++) datos[j] = datos[j + 1];
        size--;
        return temp;
    }

    @Override
    public E removeItem(E item) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        int pos = search(item);
        if (pos == -1) return null;
        return removeEnesima(pos);
    }

    @Override
    public E first() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        return datos[0];
    }

    @Override
    public E last() throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        return datos[size - 1];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == datos.length;
    }

    @Override
    public E getItem(int i) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        return datos[i];
    }

    @Override
    public int search(E item) throws ExcepcionDeListaVacia {
        if (isEmpty()) throw new ExcepcionDeListaVacia("Lista vacía.");
        for (int i = 0; i < size; i++)
            if (datos[i].equals(item)) return i;
        return -1;
    }

    @Override
    public void clear() {
        size = 0;
    }
}
