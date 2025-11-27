public class Queue {
    private Nodo front; // Ahora sí reconocerá la clase Nodo
    private Nodo rear;
    private int size;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(Object data) {
        Nodo newNode = new Nodo(data);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setSiguiente(newNode);
            rear = newNode;
        }
        size++;
    }

    public Object dequeue() {
        if (isEmpty()) return null;
        
        Object data = front.getDato();
        front = front.getSiguiente();
        
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    // Método para ver quién está primero sin sacarlo (útil para validaciones)
    public Object peek() {
        if (isEmpty()) return null;
        return front.getDato();
    }

    public boolean isEmpty() {
        return size == 0;
    }
    
    public int size() {
        return size;
    }
}