public class DESAFIO_4 {
    public static void main(String[] args) {

        double consumoMedio = 12.5;
        double capacidadeTanque = 50;
        double combustivelAtual = 20;
        double distanciaViagem = 200;

        double distanciaAtual = (consumoMedio * combustivelAtual);
        double autoMax = (consumoMedio * capacidadeTanque);

        System.out.println("A distância que poderá ser percorrida com o tanque atual será de: " + distanciaAtual + "km");
        System.out.println("A autonomia maxima do veiculo é de: " + autoMax);
    }
}
