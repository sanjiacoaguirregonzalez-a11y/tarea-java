package co.edu.uniremignton;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--MENU DE OPERACIONES--");
            System.out.println("1)-> SUMAR\n2)-> RESTAR\n3)-> MULTIPLICAR\n4)-> DIVIDIR\n5)-> SALIR");
            System.out.println("INGRESE EL NUMERO DE LA OPERACION:");
            op = scanner.nextInt();

            if (op == 5) {
                System.out.println("SALIENDO...");
            }

            else if (op >= 1 && op <= 4) {
                System.out.print("Numero 1: ");
                int number1 = scanner.nextInt();

                System.out.print("Numero 2: ");
                int number2 = scanner.nextInt();

                if (op == 1) {
                    System.out.println("El resultado de la SUMA es: " + (number1 + number2));
                } else if (op == 2) {
                    System.out.println("El resultado de la RESTA es: " + (number1 - number2));
                } else if (op == 3) {
                    System.out.println("El resultado de la MULTIPLICACION es: " + (number1 * number2));
                } else if (op == 4) {
                    if (number2 != 0) {
                        System.out.println("El resultado de la DIVISION es: " + (number1 / number2));
                    } else {
                        System.out.println("ERROR: No se puede dividir por cero.");
                    }
                }
            }

            else {
                System.out.println("OPCION NO VALIDA.");
            }

        } while (op != 5);

        scanner.close();
    }
}