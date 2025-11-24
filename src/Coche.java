public class Coche extends Vehiculo {
    private String puertas;

    public Coche(String marca, String modelo, String puertas) {
        super(marca, modelo);
        this.puertas = puertas;
    }

    public String getPuertas() {
        return puertas;
    }

    public void setPuertas(String puertas) {
        this.puertas = puertas;
    }

    public void tocarBocina(){
    System.out.println( " El coche " + this.marca + " de modelo "+
                         this.modelo + " tiene "
                        + this.puertas + " puertas " +
                        " Esta tocando la bocina ");
    }
}
