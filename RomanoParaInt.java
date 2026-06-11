import java.util.Scanner;
import java.util.HashMap;

public class RomanoParaInt {
    
    public static int AlgarismoRomanoParaInteiro(String s) {
        HashMap<Character, Integer> valores = new HashMap<>();
        valores.put('I', 1);
        valores.put('V', 5);
        valores.put('X', 10);
        valores.put('L', 50);
        valores.put('C', 100);
        valores.put('D', 500);
        valores.put('M', 1000);
        
        int total = 0;
        int tamanho = s.length();
        
        for (int i = 0; i < tamanho; i++) {
            int atual = valores.get(s.charAt(i));

            if (i < tamanho - 1) {
                int proximo = valores.get(s.charAt(i + 1));

                if (atual < proximo) {
                    total -= atual;
                } else {
                    total += atual;
                }
            } else {
                total += atual;
            }
        }
        
        return total;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            String algarismos = String.join("", args);
            int valor = AlgarismoRomanoParaInteiro(algarismos.toUpperCase());
            System.out.println(valor);
            return;
        }
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine();

        int valor = AlgarismoRomanoParaInteiro(algarismos.toUpperCase());
        System.out.println(valor);
        
    }
}