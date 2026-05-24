import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca("Biblioteca Jesso", "Centro Taxco");

        Libro libro1 = new Libro (1, "Las aventuras de Jesso");
        int opcion;

        do{
            System.out.println("Menú");
            System.out.println("1. Consultar Libro");
            System.out.println("2. Prestar Libro");
            System.out.println("3. Devolver Libro");
            System.out.println("4. Verificar Disponibilidad");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch(opcion) {
                case 1:
                    biblioteca.consultarLibros(libro1);
                    break;
                case 2:
                    biblioteca.prestarLibro(libro1);
                    break;
                case 3:
                    System.out.println("Año limite: ");
                    int anio = sc.nextInt();
                    System.out.println("Mes limite: ");
                    int mes = sc.nextInt();
                    System.out.println("Dia limite: ");
                    int dia = sc.nextInt();

                    LocalDate fechaLimite = LocalDate.of(anio,mes,dia);
                    biblioteca.devolverLibro(libro1, fechaLimite);
                    break;
                case 4:
                    biblioteca.verificarDisponibilidad(libro1);
                    break;
                case 5:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        } while(opcion != 5);
    }
}