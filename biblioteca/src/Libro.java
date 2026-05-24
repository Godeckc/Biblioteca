public class Libro {
    int id;
    String titulo;
    boolean disponible;

    public Libro(int id, String titulo){
        this.id = id;
        this.titulo = titulo;
        disponible = true;
    }

    public void mostrarInfo(){
        System.out.println("ID: " + this.id);
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Disponible: " + this.disponible);
    }

    public void cambiarEstado(boolean disponible){
        this.disponible = disponible;
    }
}
