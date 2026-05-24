import java.time.LocalDate;

public class Biblioteca {
    String nombre;
    String direccion;

    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void consultarLibros(Libro libro){
        libro.mostrarInfo();
    }

    public void prestarLibro(Libro libro){
        if (libro.disponible == true){
            libro.cambiarEstado(false);

            Prestamo prestamo = new Prestamo();
            prestamo.registrarPrestamo();
            System.out.println("Libro prestado");
        } else {
            System.out.println("Libro no disponible");
        }
    }

    public void devolverLibro(Libro libro, LocalDate fechaLimite){
        libro.cambiarEstado(true);
        Prestamo prestamo = new Prestamo();
        prestamo.verificarRetraso(fechaLimite);
        System.out.println("Libro devuelto");
    }

    public void verificarDisponibilidad(Libro libro){
        if (libro.disponible == true){
            System.out.println("Libro disponible");
        } else {
            System.out.println("Libro no disponible");
        }
    }
}
