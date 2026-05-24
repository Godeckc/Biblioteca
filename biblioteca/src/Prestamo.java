import java.time.LocalDate;

public class Prestamo {
    LocalDate fechaPrestamo;

    public Prestamo(){
        fechaPrestamo = LocalDate.now();
    }

    public void registrarPrestamo(){
        System.out.println("Prestamo registrado en: " + fechaPrestamo);
    }

    public void verificarRetraso(LocalDate fechaLimite){
        LocalDate fechaActual = LocalDate.now();

        if (fechaActual.isAfter(fechaLimite)){
            int dias = fechaActual.getDayOfMonth() - fechaLimite.getDayOfMonth();
            Multa Multa = new Multa(dias);

            Multa.generarMulta();
            Multa.mostrarMensaje();
        } else {
            System.out.println("Libro entregado a tiempo");
        }
    }
}
