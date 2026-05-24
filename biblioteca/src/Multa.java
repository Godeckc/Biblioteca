public class Multa {
    double precio;
    int diasRetraso;

    public Multa(int diasRetraso){
        this.diasRetraso = diasRetraso;
        precio = diasRetraso * 10;
    }

    public void generarMulta(){
        System.out.println("Se genero una multa");
    }

    public void mostrarMensaje(){
        System.out.println("Dias de retraso: " + diasRetraso);
        System.out.println("Precio a pagar: $" + precio);
    }
}
