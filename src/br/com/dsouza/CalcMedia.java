package br.com.dsouza;

import java.util.Scanner;

public class CalcMedia {

    public static void main (String args[]) {
        Scanner s = new Scanner(System.in);

        int notasDoAno = 0;

        for (int i = 1; i <= 4; i++) {
            System.out.println("Digite sua nota " + i + ":");

            int nota = s.nextInt();

            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                i--;
                continue;
            }

            notasDoAno += nota;
        }

        double media = calcularMedia(notasDoAno);
        String resultadoFinal = getResult(media);

        System.out.println("Média: " + media);
        System.out.println("Resultado: " + resultadoFinal);

        s.close();
    }

    public static double calcularMedia(int notasDoAno) {
        return notasDoAno / 4.0;
    }

    public static String getResult(double media) {
        if (media >= 7) {
            return "Aprovado";
        }
        if (media >= 5) {
            return "Em recuperação";
        }
        else {
            return "Reprovado";
        }
    }
}
