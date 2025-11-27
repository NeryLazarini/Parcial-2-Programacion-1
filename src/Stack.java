public class Stack {
    private Nodo top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    public void push(Object data) {
        Nodo newNode = new Nodo(data);
        newNode.setSiguiente(top);
        top = newNode;
        size++;
    }

    public Object pop() {
        if (isEmpty()) return null;
        Object data = top.getDato();
        top = top.getSiguiente();
        size--;
        return data;
    }

    public Object peek() {
        if (isEmpty()) return null;
        return top.getDato();
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
}