public class Moto extends Vehiculo {
    private String cilindraje;

    public Moto(String marca, String modelo, String cilindraje) {
        super(marca, modelo);
        this.cilindraje = cilindraje;
    }

    public String getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(String cilindraje) {
        this.cilindraje = cilindraje;
    }

    public void hacerCaballito(){
    System.out.println(" La moto " + this.marca +
                        " de modelo " + this.modelo +
                         " tiene un cilindraje de " + this.cilindraje +
                        "  y va hacer caballito ");
    }
}
