public class Book {
    private String title;
    private String isbn;
    private String author;          
    private int publicationYear;    
    private int timesLoaned;        
    private boolean available;

    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
    }

    // --- GETTERS (Aquí es donde faltaban) ---
    public String getTitle() { return title; }
    
    public String getIsbn() { return isbn; }
    
    public String getAuthor() { return author; } // <--- ESTE FALTABA
    
    public int getPublicationYear() { return publicationYear; } // <--- ESTE TAMBIÉN ES ÚTIL
    
    public boolean isAvailable() { return available; }
    
    public int getTimesLoaned() { return timesLoaned; }

    // --- FUNCIONALIDAD ---
    public boolean lend() {
        if (available) {
            available = false;
            timesLoaned++;
            return true;
        }
        return false;
    }

    public void returnBook() {
        available = true;
    }
    
    @Override
    public String toString() {
        return String.format("'%s' de %s (%d) [ISBN: %s] - Prestado: %d veces", 
            title, author, publicationYear, isbn, timesLoaned);
    }
}