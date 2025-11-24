public class Main {
    public static void main(String[] args) {
        Coche coche = new Coche(" Toyota "," 2021 "," 4 ");
        Moto moto = new Moto(" Yamaha "," 2021 "," 150 ");

        //Metodos
        coche.arrancar();
        coche.detener();
        coche.tocarBocina();
        moto.arrancar();
        moto.detener();
        moto.hacerCaballito();
    }
}
