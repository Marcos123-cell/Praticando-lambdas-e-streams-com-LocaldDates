package Test;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LocalDate dataHoje = LocalDate.now();


        System.out.print("Digite seu ano de nascimento: ");
        var year = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite seu mês de nascimento(Exemplo: Janeiro = 1, novembro = 11)");
        var month = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o seu dia de nascimento: ");
        var day = sc.nextInt();
        sc.nextLine();

        LocalDate dataNascimento = LocalDate.of(year, month, day);

        var idadeAtual = Period.between(dataNascimento, dataHoje).getYears();

        System.out.println("Data de nascimento: " + dataNascimento);
        System.out.println("Então atualmente você tem: " + idadeAtual + " anos de idade.");





    }
}
