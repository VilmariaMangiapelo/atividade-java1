public class guitarra {

    String marca;
    String modelo;
    int numeroCordas;

    public guitarra(String marca, String modelo, int numeroCordas) {
        this.marca = marca;
        this.modelo = modelo;
        this.numeroCordas = numeroCordas;
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Número de cordas: " + numeroCordas);
    }

    public static void main(String[] args) {

        guitarra minhaGuitarra = new guitarra("Fender", "Stratocaster", 6);

        minhaGuitarra.exibirInformacoes();
    }
}
