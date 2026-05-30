import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o peso (Kg): ");
        double peso = entrada.nextDouble();

        System.out.print("Digite a altura (Cm): ");
        double alturaCm = entrada.nextDouble();

        double alturaM = alturaCm / 100;

        double imc = peso / (alturaM * alturaM);

        String classificacao;

        if (imc < 18.5)
            classificacao = "Abaixo do peso";
        else if (imc < 25)
            classificacao = "Peso normal";
        else if (imc < 30)
            classificacao = "Sobrepeso";
        else if (imc < 35)
            classificacao = "Obesidade Grau I";
        else if (imc < 40)
            classificacao = "Obesidade Grau II";
        else
            classificacao = "Obesidade Grau III";

        System.out.printf("IMC: %.2f\n", imc);
        System.out.println("Classificação: " + classificacao);
    }
}

