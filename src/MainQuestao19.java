import java.util.Scanner;

public class MainQuestao19 {
    public static void main(String[] args) {
        Scanner Leitor = new Scanner(System.in);

        System.out.println("Informe sua Primeira nota: ");
        float nota1 = Leitor.nextFloat();
        System.out.println("Informe sua Segunda nota: ");
        float nota2 = Leitor.nextFloat();
        System.out.println("Informe sua Terceira nota: ");
        float nota3 = Leitor.nextFloat();
        System.out.println("Informe sua Quarta nota: ");
        float nota4 = Leitor.nextFloat();

        float media = (nota1 + nota2 + nota3 + nota4) / 4;
        System.out.printf(" Sua média é: %.2f" , media);
    }
}
