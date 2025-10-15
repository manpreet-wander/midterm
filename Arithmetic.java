/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arithmetic;


import java.util.Scanner;

public class Arithmetic {

    public static void main(String[] args) {
        ArithmeticBase r = new ArithmeticBase();

        try (Scanner in = new Scanner(System.in)) {  
            System.out.print("Enter first number: ");
            double n = in.nextDouble();

            System.out.print("Enter second number: ");
            double m = in.nextDouble();

            System.out.println("Choose operation: PLUS, MINUS, TIMES, DIVIDE");
            Operation op = Operation.valueOf(in.next().toUpperCase());  

            double result = r.calculate(m, n, op);
            System.out.println("Result: " + result);
        } 
    }
}
