package lesson18;

public class Storage<K> {

    private Object[] array = new Object[10];
    private int size = 0;

    public void add(K t) {
        if (size == array.length) {
            extend();
        }
        array[size++] = t;
    }

    private void extend() {
        Object[] tmp = new Object[array.length + 10];
        System.arraycopy(array, 0, tmp, 0, array.length);
        array = tmp;
    }

    public K getByIndex(int index) {
        if (index >= 0 && index < size) {
            return (K) array[index];
        }
        return null;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.println(array[i]);
        }
    }

}
