
import java.util.Scanner;


public class Calculadora {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        System.out.println("Bienvenido a la Calculadora");
        
        System.out.println("Calculadora de Adam");

        System.out.println("Introduce el primer numero");
        int a = lector.nextInt();

        System.out.println("Introduce el signo(+,-,*)");
        String signo = lector.nextLine();

        System.out.println("Introduce el segundo numero");
        int b = lector.nextInt();


        switch (signo) {
            case "+":
                System.out.println("Resultado:" + sumar(a, b));
                break;
             case "-":
                System.out.println("Resultado: " + resta(a, b));
                break;
            case "*":
                System.out.println("Resultado: " + multiplicar(a, b));
                break;
            case "/":
                System.out.println("Resultado: " + dividir(a, b));
                break;
                default:
                System.out.println("Operación no válida");
                break;
        }

        lector.close();

    }


     public static int multiplicar(int a, int b){
        int resultado=a * b;
        return resultado;
     }

     public int dividir(int a, int b){
        int resultado= a/b;
        return resultado;
     }




    public static int sumar(int a, int b){
        int resultado = a + b;
        return resultado;
    }

    
    public static double resta(int a, int b){
        double resultado = a - b;
        return resultado;
    }


}



