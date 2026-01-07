package Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<LocalDate> datas = new ArrayList<>();
        LocalDate dataHoje = LocalDate.now();

        do{
            System.out.println("Digite algumas datas.");

            System.out.print("\nDigite o dia(ou digite 0 para sair): ");
            var dia = sc.nextInt();
            sc.nextLine();

            if (dia == 0) {
                break;
            }

            System.out.println("Digite o mês(Exemplo: janeiro = 1, novembro = 11): ");
            var mes = sc.nextInt();
            sc.nextLine();

            System.out.println("Digite o ano: ");
            var ano = sc.nextInt();
            sc.nextLine();

            LocalDate data = LocalDate.of(ano, mes, dia);
            datas.add(data);

        }while(true);

        datas.stream()
                .filter(d -> d.isAfter(dataHoje))
                .sorted()
                .forEach(System.out::println);
    }
}
