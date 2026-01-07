package Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> nomes = new ArrayList<>();

        while(true){
            System.out.println("Digite um nome(ou digite '0' para sair): ");
            var nome = sc.nextLine();

            if(nome.equalsIgnoreCase("0")){
                break;
            }

            nomes.add(nome);

        }

        nomes.stream()
                .map(String::toUpperCase)
                .filter(n -> n.length() > 4)
                .forEach(System.out::println);

    }
}
