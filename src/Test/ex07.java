package Test;

import java.time.LocalDate;
import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LocalDate dataHoje = LocalDate.now();

        System.out.println(dataHoje);

        System.out.println("\ncom base da data acima, digite uma data futura\uD83D\uDCC5. ");

        System.out.print("Digite o dia: ");
        var dia = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o mês(Exemplo: janeiro = 1, novembro = 11): ");
        var mes = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o ano: ");
        var ano = sc.nextInt();
        sc.nextLine();

        LocalDate dataFutura = LocalDate.of(ano, mes, dia);

        if(dataHoje.isBefore(dataFutura)){
            System.out.println("Ta dentro do prazo ainda.");
        }else if(dataHoje.isAfter(dataFutura)){
            System.out.println("Passou do prazo.");
        }else{
            System.out.println("Algo deu errado.");
        }
    }
}
