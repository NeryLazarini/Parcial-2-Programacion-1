public class Library {
    private String name;
    private LinkedList books;
    private Queue acquisitionQueue;
    private Stack returnedStack;

    public Library(String name) {
        this.name = name;
        this.books = new LinkedList();
        this.acquisitionQueue = new Queue();
        this.returnedStack = new Stack();
    }

    // --- Gestión Básica ---
    public void addBook(Book book) {
        if(book != null) books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    // --- Tarea 3: Cola de Adquisiciones ---
    public void addToAcquisitionQueue(Book book) {
        acquisitionQueue.enqueue(book);
        System.out.println("📦 Encolado en adquisiciones: " + book.getTitle());
    }

    public void processAcquisition() {
        if (!acquisitionQueue.isEmpty()) {
            Book book = (Book) acquisitionQueue.dequeue();
            books.add(book);
            System.out.println("✅ Procesado e ingresado al inventario: " + book.getTitle());
        } else {
            System.out.println("La cola de adquisiciones está vacía.");
        }
    }

    // --- Gestión de Devoluciones (Stack) ---
    public void returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null && !book.isAvailable()) {
            book.returnBook();
            returnedStack.push(book);
            System.out.println("🔄 Devuelto y añadido al historial: " + book.getTitle());
        }
    }

    // --- Búsquedas ---
    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i);
            if (b != null && b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    public LinkedList findBooksByTitle(String title) {
        LinkedList results = new LinkedList();
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i);
            if (b != null && b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    // --- REQUISITO FALTANTE AGREGADO: Búsqueda por Autor ---
    public LinkedList findBooksByAuthor(String author) {
        LinkedList results = new LinkedList();
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i);
            // Comprobamos null y usamos contains para búsqueda parcial
            if (b != null && b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    // --- REQUISITOS FALTANTES: Filtros de estado ---
    public LinkedList getAvailableBooks() {
        LinkedList available = new LinkedList();
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i);
            if (b != null && b.isAvailable()) {
                available.add(b);
            }
        }
        return available;
    }

    public LinkedList getLoanedBooks() {
        LinkedList loaned = new LinkedList();
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i);
            if (b != null && !b.isAvailable()) {
                loaned.add(b);
            }
        }
        return loaned;
    }

    // --- Estadísticas ---
    public void showStats() {
        System.out.println("\n📊 --- ESTADÍSTICAS DE: " + name.toUpperCase() + " ---");
        System.out.println("Total Libros: " + books.size());
        System.out.println("Disponibles: " + getAvailableBooks().size());
        System.out.println("Prestados: " + getLoanedBooks().size());
        System.out.println("En cola de espera: " + acquisitionQueue.size());
        System.out.println("En historial devoluciones: " + returnedStack.size());
    }
}