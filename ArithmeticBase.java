/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arithmetic;

public class ArithmeticBase {

    public double calculate(double x, double y, Operation op) {
        switch (op) {
            case PLUS:
                return x + y;

            case MINUS:
                return x - y;

            case TIMES:
                return x * y;

            case DIVIDE:
                if (y == 0) {
                    System.out.println("Cannot divide by zero!");
                    return 0;
                }
                return x / y;

            default:
                System.out.println("Invalid operation!");
                return 0;
        }
    }
}
