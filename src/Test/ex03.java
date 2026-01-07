package Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> numeros = new ArrayList<>();

        while (true){
            System.out.println("Digite um numero(ou digite '0' para sair): ");
            var numero = sc.nextInt();

            if(numero == 0){
                break;
            }

            numeros.add(numero);
        }

        numeros.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
