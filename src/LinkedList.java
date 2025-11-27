public class LinkedList {
    private Nodo head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Object data) {
        Nodo newNode = new Nodo(data);
        if (head == null) {
            head = newNode;
        } else {
            Nodo current = head;
            while (current.getSiguiente() != null) {
                current = current.getSiguiente();
            }
            current.setSiguiente(newNode);
        }
        size++;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) return null;
        Nodo current = head;
        for (int i = 0; i < index; i++) {
            current = current.getSiguiente();
        }
        return current.getDato();
    }

    public boolean remove(Object data) {
        if (head == null) return false;
        
        if (head.getDato().equals(data)) {
            head = head.getSiguiente();
            size--;
            return true;
        }
        
        Nodo current = head;
        while (current.getSiguiente() != null) {
            if (current.getSiguiente().getDato().equals(data)) {
                current.setSiguiente(current.getSiguiente().getSiguiente());
                size--;
                return true;
            }
            current = current.getSiguiente();
        }
        return false;
    }

    // --- REQUISITOS FALTANTES AGREGADOS ---
    public boolean contains(Object data) {
        Nodo current = head;
        while (current != null) {
            if (current.getDato().equals(data)) {
                return true;
            }
            current = current.getSiguiente();
        }
        return false;
    }

    public void clear() {
        head = null;
        size = 0;
    }
    // --------------------------------------

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}