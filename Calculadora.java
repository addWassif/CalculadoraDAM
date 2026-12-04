
import java.util.Scanner;

public class Calculadora {






    public double sumar(){
        Scanner lector = new Scanner(System.in);

        System.out.println("Introduce el primer numero de la suma");
        double a = lector.nextInt();
        System.out.println("Introduce el segundo numero de la suma");
        double b = lector.nextInt();

        double resultado = a + b;
        return resultado;
    }

    
    public double resta(){
        Scanner lector = new Scanner(System.in);

        System.out.println("Introduce el primer numero de la suma");
        double a = lector.nextInt();
        System.out.println("Introduce el segundo numero de la suma");
        double b = lector.nextInt();

        double resultado = a - b;
        return resultado;
    }

}

