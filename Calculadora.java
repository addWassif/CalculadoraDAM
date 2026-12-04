package Programación.Java;

import java.util.Scanner;

public class Calculadora {
    public static void main(String []args){
        Scanner lector = new Scanner(System.in);

        System.out.println("Introduce el primer numero de la suma");
        int a = lector.nextInt();
        System.out.println("Introduce el segundo numero de la suma");
        int b = lector.nextInt();

        System.out.println(a + "+" + b + "=" + a+b);


    }
}
