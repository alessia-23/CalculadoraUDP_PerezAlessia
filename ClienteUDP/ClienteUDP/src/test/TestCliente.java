package test;

import entidades.Cliente;
import java.util.Scanner;

public class TestCliente {

    public static void main(String[] args) throws Exception {
        Cliente cliente = new Cliente();
        Scanner scanner = new Scanner(System.in);

        String operacion;

        while (true) {
            System.out.print("Elija la operacion (+, -, *, /): ");
            operacion = scanner.next();

            if (operacion.equals("+") || operacion.equals("-") ||
                    operacion.equals("*") || operacion.equals("/")) {
                break;
            } else {
                System.out.println("Operacion invalida. Intente nuevamente.");
            }
        }


        System.out.print("Ingrese el primer numero: ");
        double n1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        double n2 = scanner.nextDouble();



        cliente.enviar("192.168.100.4", 5000, n1, n2, operacion);
    }
}


