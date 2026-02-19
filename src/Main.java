import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        float aliquota1 = 0.0750f;
        float aliquota2 = 0.150f;
        float aliquota3 = 0.2250f;
        float aliquota4 = 0.2750f;

        float parcelaDeduzir1 = 182.16f;
        float parcelaDeduzir2 = 394.16f;
        float parcelaDeduzir3 = 675.49f;
        float parcelaDeduzir4 = 908.73f;

        float valorImposto;

        System.out.println("\n ---- CALCULADORA IMPOSTO DE RENDA (BRASIL 2026) ----");

        Scanner salarioScanner = new Scanner(System.in);
        System.out.println("\n Digite o valor do seu salário mensal: ");

        float salarioMensal = salarioScanner.nextFloat();


        if (salarioMensal <= 2428.80f) {
            valorImposto = 0;
        }
        else if (salarioMensal >= 2428.81f && salarioMensal <= 2826.65f) {
            valorImposto = (salarioMensal * aliquota1) - parcelaDeduzir1;
        }
        else if (salarioMensal >= 2826.66f && salarioMensal <= 3751.05f) {
            valorImposto = (salarioMensal * aliquota2) - parcelaDeduzir2;
        }
        else if (salarioMensal >= 3751.06f && salarioMensal <= 4664.68f) {
            valorImposto = (salarioMensal * aliquota3) - parcelaDeduzir3;
        }
        else {
            valorImposto = (salarioMensal * aliquota4) - parcelaDeduzir4;
        }

        System.out.println("Valor do seu salário: " + salarioMensal);
        System.out.println("Valor do imposto de renda a ser pago: " + valorImposto);
        System.out.println("Total: " + (salarioMensal + valorImposto));

    }
}
