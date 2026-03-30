
public class CustomVector {

    private Object[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROWTH_FACTOR = 2;


    public CustomVector() {
        this(DEFAULT_CAPACITY);
    }


    public CustomVector(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Початкова ємність не може бути від'ємною: " + initialCapacity);
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }


    public void add(Object element) {
        ensureCapacity(size + 1);
        elements[size] = element;
        size++;
    }


    public void add(int index, Object element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Індекс поза межами: " + index + ", розмір: " + size);
        }

        ensureCapacity(size + 1);


        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        size++;
    }


    public void addFirst(Object element) {
        add(0, element);
    }


    public Object get(int index) {
        checkIndex(index);
        return elements[index];
    }


    public int size() {
        return size;
    }


    public int capacity() {
        return elements.length;
    }


    public Object remove(int index) {
        checkIndex(index);

        Object removedElement = elements[index];

        // Зсуваємо елементи вліво
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[size - 1] = null; // Звільняємо посилання
        size--;

        return removedElement;
    }


    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }


    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс поза межами: " + index + ", розмір: " + size);
        }
    }


    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            grow(minCapacity);
        }}


    private void grow(int minCapacity) {
        int newCapacity = elements.length * GROWTH_FACTOR;

        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }

        Object[] newElements = new Object[newCapacity];

        // Копіюємо існуючі елементи
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[i];
        }

        elements = newElements;
    }


    public boolean isEmpty() {
        return size == 0;
    }

    public int indexOf(Object element) {
        if (element == null) {
            for (int i = 0; i < size; i++) {
                if (elements[i] == null) {
                    return i;
                }
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (element.equals(elements[i])) {
                    return i;
                }
            }
        }
        return -1;
    }


    public Object[] toArray() {
        Object[] result = new Object[size];
        for (int i = 0; i < size; i++) {
            result[i] = elements[i];
        }
        return result;
    }


    public Object set(int index, Object element) {
        checkIndex(index);
        Object oldElement = elements[index];
        elements[index] = element;
        return oldElement;
    }


    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}