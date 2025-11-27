public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   EXAMEN FINAL - SISTEMA DE BIBLIOTECA");
        System.out.println("=================================================\n");

        // Preparación: Crear la biblioteca y algunos libros
        Library lib = new Library("Biblioteca Central");

        Book b1 = new Book("Java Estructuras", "ISBN-001", "Dev Team", 2024);
        Book b2 = new Book("Algoritmos Avanzados", "ISBN-002", "Alan Turing", 1950);
        Book b3 = new Book("Clean Code", "ISBN-003", "Robert C. Martin", 2008);
        Book b4 = new Book("Libro Fantasma", "ISBN-999", "Nadie", 2025); 

        // -----------------------------------------------------------------
        // TAREA N°3: ADQUISICIONES DE LIBROS (Uso de Queue/Cola)
        // -----------------------------------------------------------------
        System.out.println(">>> TAREA 3: PRUEBA DE ADQUISICIONES (COLA/QUEUE) <<<");
        
        System.out.println("[1] Encolando libros que acaban de llegar...");
        lib.addToAcquisitionQueue(b1);
        lib.addToAcquisitionQueue(b2);
        // Nota: b3 lo guardaremos para ingreso directo
        lib.addToAcquisitionQueue(b4); // Usamos b4 aquí
        
        System.out.println("\n[2] Procesando la cola (FIFO)...");
        lib.processAcquisition(); // b1
        lib.processAcquisition(); // b2
        lib.processAcquisition(); // b4
        
        // --- SOLUCIÓN DEL ERROR ---
        System.out.println("\n[3] Ingreso DIRECTO (Sin pasar por cola):");
        lib.addBook(b3); // <--- AQUI USAMOS b3, ADIÓS ERROR
        System.out.println("    -> Libro agregado: " + b3.getTitle());

        System.out.println("\n[4] Estado actual: Todos los libros en inventario.");
        lib.showStats();


        // -----------------------------------------------------------------
        // TAREA N°1: PRUEBAS TÉCNICAS DE LINKEDLIST
        // -----------------------------------------------------------------
        System.out.println("\n\n>>> TAREA 1: PRUEBA TÉCNICA DE LINKEDLIST <<<");

        System.out.println("[1] Prueba de CONTAINS (¿Existe ISBN-001?):");
        Book busqueda = lib.findBookByIsbn("ISBN-001");
        System.out.println("    -> Resultado: " + (busqueda != null ? "SÍ existe (Correcto)" : "NO existe"));

        System.out.println("[2] Prueba de REMOVE (Eliminar 'Libro Fantasma'):");
        // Nota: El size() se accede a través del filtro para no romper encapsulamiento
        int cantAntes = lib.findBooksByTitle("").size(); 
        System.out.println("    -> Cantidad antes: " + cantAntes);
        
        lib.removeBook(b4);
        
        int cantDespues = lib.findBooksByTitle("").size();
        System.out.println("    -> Libro eliminado.");
        System.out.println("    -> Cantidad despues: " + cantDespues);
        
        System.out.println("[3] Prueba de GET e ISEMPTY:");
        LinkedList todos = lib.findBooksByTitle(""); 
        if(!todos.isEmpty()) {
            System.out.println("    -> Elemento en índice 0: " + todos.get(0));
            System.out.println("    -> ¿La lista está vacía? " + todos.isEmpty());
        }


        // -----------------------------------------------------------------
        // TAREA N°4: PRUEBA DEL SISTEMA Y CASOS ESPECIALES (STACK)
        // -----------------------------------------------------------------
        System.out.println("\n\n>>> TAREA 4: SISTEMA INTEGRAL Y STACK (PILA) <<<");

        System.out.println("[1] Búsqueda por AUTOR ('Turing'):");
        LinkedList encontrados = lib.findBooksByAuthor("Turing");
        for(int i=0; i<encontrados.size(); i++) {
            System.out.println("    Encontrado: " + encontrados.get(i));
        }

        System.out.println("\n[2] Operación de PRÉSTAMO:");
        Book aPrestar = lib.findBookByIsbn("ISBN-001");
        if(aPrestar != null) {
            aPrestar.lend();
            System.out.println("    -> Se prestó: " + aPrestar.getTitle());
            System.out.println("    -> Estado actual: " + (aPrestar.isAvailable() ? "Disponible" : "Prestado"));
        }

        System.out.println("\n[3] Operación de DEVOLUCIÓN (Uso de STACK/PILA):");
        
        // Devolvemos el libro 1
        lib.returnBook("ISBN-001");
        
        // Prestamos y devolvemos el libro 2 para apilar
        Book aPrestar2 = lib.findBookByIsbn("ISBN-002");
        if(aPrestar2 != null) {
            aPrestar2.lend();
            lib.returnBook("ISBN-002"); // Este queda arriba en la pila
        }

        System.out.println("\n[4] Estadísticas Finales del Sistema:");
        lib.showStats(); 

        System.out.println("\n=================================================");
        System.out.println("   FIN DE LA DEMOSTRACIÓN");
        System.out.println("=================================================");
    }
}