// Nome: Davi Fernandes Alves
// Matrícula: 1261946667

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o numero: " );
     int N;
     N = scanner.nextInt();
    
     int multiplicador = 1;

     while (multiplicador <= 10) {
        int resultado = N * multiplicador;

        System.out.println(N + "x" + multiplicador + " = " + resultado);
        multiplicador++;
        
     }

    
    }
}
