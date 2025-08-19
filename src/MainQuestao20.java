import java.util.Scanner;

public class MainQuestao20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Quanto você ganha por hora: ");
        double numero = leitor.nextDouble();
        System.out.println("Voce trabalha quantas horas: ");
        float numero2 = leitor.nextFloat();

        double salarioBruto = numero * numero2;
        System.out.printf("Seu salario bruto é: %.2f\n",salarioBruto);

        double impostoRenda = salarioBruto * 0.11;
        System.out.printf("Pagou de imposto de renda: %.2f\n", impostoRenda);

        double inss = salarioBruto * 0.08;
        System.out.printf("Pagou no inss: %.2f\n",inss);

        double sindicado = salarioBruto * 0.05;
        System.out.printf("Pagou para o INSS: %.2f\n", sindicado);

        double salarioLiquido = salarioBruto - impostoRenda - inss - sindicado;
        System.out.printf("Seu salario líquido: %.2f\n",salarioLiquido);

    }
}
