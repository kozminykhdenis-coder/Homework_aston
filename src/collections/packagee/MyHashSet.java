package collections.packagee;

import java.util.HashSet;

public class MyHashSet {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    private Node[] table;
    private int size;
    private final float loadFactor;
    private int threshold;

    private static class Node {
        Object value;
        Node next;
        int hash;  // сохраненный хэш

        Node(int hash, Object value, Node next) {
            this.hash = hash;
            this.value = value;
            this.next = next;
        }
    }

    public MyHashSet() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public MyHashSet(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    public MyHashSet(int initialCapacity, float loadFactor) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Начальная емкость не может быть отрицательной: " + initialCapacity);
        }
        if (loadFactor <= 0 || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Некорректный коэффициент заполнения: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        this.table = new Node[initialCapacity > 0 ? initialCapacity : DEFAULT_CAPACITY];
        this.threshold = (int)(table.length * loadFactor);
    }
    public boolean insert(Object element) {
        int hash = hash(element);
        int index = indexFor(hash, table.length);

        Node current = table[index];
        while (current != null) {
            if (current.hash == hash && equals(current.value, element)) {
                return false;
            }
            current = current.next;
        }
        table[index] = new Node(hash, element, table[index]);
        size++;

        if (size > threshold) {
            resize();
        }
        return true;
    }

    public boolean delete(Object element) {
        int hash = hash(element);
        int index = indexFor(hash, table.length);

        Node current = table[index];
        Node prev = null;

        while (current != null) {
            if (current.hash == hash && equals(current.value, element)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }
    private int hash(Object element) {
        if (element == null)
            return 0;
        int h = element.hashCode();
        return h ^ (h >>> 16);
    }
    private int indexFor(int hash, int length) {
        return hash & (length - 1);
    }
    private boolean equals(Object a, Object b) {
        if (a == null) return b == null;
        return a.equals(b);
    }
    private void resize() {
        int newCapacity = table.length * 2;
        Node[] newTable = new Node[newCapacity];
        threshold = (int)(newCapacity * loadFactor);

        for (int i = 0; i < table.length; i++) {
            Node node = table[i];
            while (node != null) {
                Node next = node.next;
                int newIndex = indexFor(node.hash, newCapacity);
                node.next = newTable[newIndex];
                newTable[newIndex] = node;

                node = next;
            }
        }
        table = newTable;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return table.length;
    }

    public float getLoadFactor() {
        return loadFactor;
    }

    public int getThreshold() {
        return threshold;
    }
    public static void main(String[] args) {
        MyHashSet set = new MyHashSet(8, 0.75f);

        System.out.println("Начальные параметры:");
        System.out.println("Capacity: " + set.capacity());
        System.out.println("Load factor: " + set.getLoadFactor());
        System.out.println("Threshold: " + set.getThreshold());

        System.out.println("\nДобавляем элементы:");
        for (int i = 1; i <= 5; i++) {
            boolean added = set.insert(i);
            System.out.println("Добавлен " + i + ": " + added +
                    ", size: " + set.size() +
                    ", capacity: " + set.capacity());
        }


        System.out.println("\nПытаемся добавить существующий элемент 3: " + set.insert(3));

        // Удаляем элементы
        System.out.println("\nУдаляем элементы:");
        System.out.println("Удаляем 3: " + set.delete(3));
        System.out.println("Удаляем 10 (не существует): " + set.delete(10));
        System.out.println("Размер после удаления: " + set.size());


        MyHashSet set1 = new MyHashSet();

        System.out.println("\nНачальные параметры:");
        System.out.println("Capacity: " + set1.capacity());
        System.out.println("Load factor: " + set1.getLoadFactor());
        System.out.println("Threshold: " + set1.getThreshold());

    }
}