import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.Normalizer;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

class Normalizador {
    public static String semAcentos(String texto) {
        if (texto == null) return null;
        String normalized = Normalizer.normalize(texto, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(normalized).replaceAll("");
    }
}

class BuscadorDePalavras {
    private List<String> palavras;
    private Random rand;

    public BuscadorDePalavras(String caminho) throws IOException {
        palavras = Files.readAllLines(Paths.get(caminho), StandardCharsets.UTF_8);
        rand = new Random();
    }

    public String encontrarPalavra() {
        if (palavras.isEmpty()) return null;
        return palavras.get(rand.nextInt(palavras.size()));
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        BuscadorDePalavras buscador = new BuscadorDePalavras("palavras.txt");
        String palavra = buscador.encontrarPalavra();
        String palavraSemAcentos = Normalizador.semAcentos(palavra);

        Scanner in = new Scanner(System.in);

        boolean acertou = false;
        while (!acertou) {
            System.out.print(">");

            String tentativa;
            while (true) {
                tentativa = in.nextLine();
                if (tentativa.length() == 5) break; 
            }
            
            for (int i = 0; i < palavra.length(); i++) {
                if (tentativa.charAt(i) == palavraSemAcentos.charAt(i)) 
                    System.out.print("\u001B[32m"+tentativa.charAt(i)+"\u001B[0m");

                else if (palavraSemAcentos.contains(Character.toString(tentativa.charAt(i))))
                    System.out.print("\u001b[33m"+tentativa.charAt(i)+"\u001B[0m");

                else
                    System.out.print(tentativa.charAt(i));
            }
            System.out.println();
            
            acertou = tentativa.equals(Normalizador.semAcentos(palavra));
        }
        in.close();
    }
}