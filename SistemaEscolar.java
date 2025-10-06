import java.util.Scanner;

public class SistemaEscolar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8];
        double somaSemestre1 = 0;
        double somaSemestre2 = 0;

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º Bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        System.out.println("\nPráticas\n");

        // Exibindo notas do 1º ao 4º bimestre e calculando média do 1º semestre
        for (int i = 0; i < 4; i++) {
            System.out.printf("%do Bimestre: %.1f%n", i + 1, notas[i]);
            somaSemestre1 += notas[i];
        }
        double mediaSemestre1 = somaSemestre1 / 4;
        System.out.printf("1º Semestre: %.1f%n", mediaSemestre1);
        System.out.println("----------------------");

        // Exibindo notas do 5º ao 8º bimestre e calculando média do 2º semestre
        for (int i = 4; i < 8; i++) {
            System.out.printf("%do Bimestre: %.1f%n", i + 1, notas[i]);
            somaSemestre2 += notas[i];
        }
        double mediaSemestre2 = somaSemestre2 / 4;
        System.out.printf("2º Semestre: %.1f%n", mediaSemestre2);
        System.out.println("-----------------------");

        // Média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        scanner.close();
    }
}
