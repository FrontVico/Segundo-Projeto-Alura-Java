import java.util.Scanner;

public class DESAFIO_3 {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite uma temperatura: ");
        int grausCelsius = leitura.nextInt();

        double fahrenheit = (grausCelsius * 9 / 5) + 32;
        System.out.println("A temperatura em Fahrenheit: " + fahrenheit);
    }
}
