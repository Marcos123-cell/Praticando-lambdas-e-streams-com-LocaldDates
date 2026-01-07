package Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> produtos = new ArrayList<>();

        while (true){
            System.out.println("Digite o nome de um produto(ou digite '1' para sair): ");
            var produto = sc.nextLine();

            if(produto.equalsIgnoreCase("1")){
                break;
            }

            produtos.add(produto);
        }

       // produtos.forEach(System.out::println);
        produtos.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
