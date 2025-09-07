package collections.packagee;

public class UltraSimpleLinkedList {

    private class Node {
        Object data;
        Node next;

        Node(Object data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public UltraSimpleLinkedList() {
        head = null;
        size = 0;
    }


    public void add(Object element) {
        Node newNode = new Node(element);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }


    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }


    public Object remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            Object data = head.data;
            head = head.next;
            size--;
            return data;
        }

        Node previous = head;
        for (int i = 0; i < index - 1; i++) {
            previous = previous.next;
        }

        Object data = previous.next.data;
        previous.next = previous.next.next;
        size--;
        return data;
    }


    public void addAll(Object[] elements) {
        for (Object element : elements) {
            add(element);
        }
    }

    public int size() {
        return size;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.append("]").toString();
    }
}
class Main {
    public static void main(String[] args) {
        UltraSimpleLinkedList list = new UltraSimpleLinkedList();


        list.add("Apple");
        list.add(123);
        list.add(45.67);

        System.out.println("Список: " + list);
        System.out.println("Размер: " + list.size());


        System.out.println("Элемент 0: " + list.get(0));
        System.out.println("Элемент 1: " + list.get(1));
        System.out.println("Элемент 2: " + list.get(2));


        Object removed = list.remove(1);
        System.out.println("Удалили: " + removed);
        System.out.println("После удаления: " + list);


        Object[] newElements = {"Banana", 999, true};
        list.addAll(newElements);
        System.out.println("После добавления массива: " + list);


        list.remove(0);
        list.remove(2);
        System.out.println("После удалений: " + list);
        System.out.println("Размер: " + list.size());
    }
}