package Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> frases = new ArrayList<>();

        System.out.println("Digite uma frase com pelo menos 10 palavras: ");
        var frase = sc.nextLine();

        frases.add(frase);

        var contador = frases.stream()
                .flatMap(f -> Arrays.stream(f.split("\\s+")))
                .distinct()
                .count();

        System.out.println("Tirando palavras repetidas, sua frase contem " + contador + " palavras.");





    }
}
