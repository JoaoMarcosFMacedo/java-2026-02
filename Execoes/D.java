
import java.util.Scanner;

public class D {
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int dividendo;
        int divisor;
        while (true) {
            divide(dividendo, divisor);
            System.out.print("Digite o dividendo: ");
            dividendo = scanner.nextInt();
            System.out.print("Digite o divisor: ");
            divisor = scanner.nextInt();
        }
         try {
            divide( dividendo, divisor );
            break;
        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero não é permitida.");
        } catch( Exception e2 ){
            System.out.println(e2.getMessage());
        }

        System.out.println("Programa finalizado.");
    }
}

public static void divide(int dividendo, int divisor) throws Exception {
    if (divisor == 0) {
        throw new Exception("A divisão não pode ser feita por zero ( 0 )");
    }
    System.out.println("Resultado: " + (dividendo / divisor));
}
