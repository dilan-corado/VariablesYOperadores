package com.variablesyoperadores;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in); // aquí se creó un scanner para leer datos del usuario
        
        // sexta parte validacion de usuario
        System.out.println("\n6: Verificación de Acceso");
        
        String usuarioCorrecto = "Dilan123";
        String contrasenaCorrecta = "1234";

        String usuarioIngresado;
        String contrasenaIngresada;
        
        // Repetir hasta que usuario y contraseña sean correctos
        while (true) {
            System.out.print("Ingresa tu usuario: ");
            usuarioIngresado = scanner.nextLine();

            System.out.print("Ingresa tu contraseña: ");
            contrasenaIngresada = scanner.nextLine();

            if (usuarioIngresado.equals(usuarioCorrecto) && contrasenaIngresada.equals(contrasenaCorrecta)) {
                System.out.println("Acceso concedido\n");
                break; // sale del ciclo y continúa con el resto del programa
            } else {
                System.out.println("Usuario o contraseña incorrectos. Intenta de nuevo.\n");
            }
        }

        // Primera parte declarar las variables y usarlas
        System.out.println("\n1: Uso y Declaración de variables:");
        
        System.out.print("Ingresa un número entero: ");
        int numeroEntero = scanner.nextInt();
        
        System.out.print("Ingresa un número con decimal: ");
        double numeroDecimal = scanner.nextDouble(); 
        
        scanner.nextLine(); //para dar salto de línea 
        
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingresa 1 para true o 0 para false: ");
        int valorBooleano = scanner.nextInt(); // Aquí usamos 'int' otra vez porque el usuario va a escribir un NÚMERO (1 o 0)
        boolean esVerdadero = (valorBooleano == 1); // aqui == si ingresa 1 el valor será true de lo contrario será false 
        
        System.out.println("\nDatos ingresados:");
        System.out.println("Número entero: " + numeroEntero);
        System.out.println("Número decimal: " + numeroDecimal);
        System.out.println("Nombre: " + nombre);
        System.out.println("Verdadero o Falso: " + esVerdadero);
        
        System.out.println(); // espacio
        
        // Segunda parte operaciones matemáticas 
        System.out.println("\n2: Operaciónes matematicas:");
        
        System.out.print("Ingresa un número: ");
        int numero1 = scanner.nextInt(); 
        System.out.print("Ingresa el segundo número: ");
        int numero2 = scanner.nextInt();
        
        int suma = numero1 + numero2; 
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2; 
        
        if (numero2 != 0) {
            int division = numero1 / numero2; 
            
            System.out.println("\nResultados: ");
            System.out.println("Suma: " + suma);
            System.out.println("Resta: " + resta);
            System.out.println("Multiplicación: " + multiplicacion);
            System.out.println("División entre los dos numeros: " + division);
        } else {
            System.out.println("\nNo se puede dividir entre '0' ");
            System.out.println("Suma: " + suma);
            System.out.println("Resta: " + resta);
            System.out.println("Multiplicación: " + multiplicacion);
        }
        
        // Double
        System.out.println("\nOperaciones con double");

        System.out.print("Ingresa el primer número: ");
        double d1 = scanner.nextDouble();
        System.out.print("Ingresa el segundo número: ");
        double d2 = scanner.nextDouble();

        double sumaD = d1 + d2;
        double restaD = d1 - d2;
        double multiplicacionD = d1 * d2;
        double divisionD = d1 / d2; 

        System.out.println("\nResultados: ");
        System.out.println("Suma: " + sumaD);
        System.out.println("Resta: " + restaD);
        System.out.println("Multiplicación: " + multiplicacionD);
        System.out.println("División: " + divisionD);
        
        // Float 
        System.out.println("\nOperaciones con float");
        
        System.out.print("Ingresa el primer número: ");
        float f1 = scanner.nextFloat();
        System.out.print("Ingresa el segundo número: ");
        float f2 = scanner.nextFloat();

        float sumaF = f1 + f2;
        float restaF = f1 - f2;
        float multiplicacionF = f1 * f2;
        float divisionF = f1 / f2;

        System.out.println("\nResultados: ");
        System.out.println("Suma: " + sumaF);
        System.out.println("Resta: " + restaF);
        System.out.println("Multiplicación: " + multiplicacionF);
        System.out.println("División: " + divisionF);
        
        // short
        System.out.println("\nOperaciones con short");
        
        System.out.print("Ingresa el primer número: ");
        short s1 = (short) scanner.nextInt();
        System.out.print("Ingresa el segundo número: ");
        short s2 = (short) scanner.nextInt();

        int sumaS = s1 + s2;
        int restaS = s1 - s2;
        int multiplicacionS = s1 * s2;
        int divisionS = s1 / s2;

        System.out.println("\nResultados: ");
        System.out.println("Suma: " + sumaS);
        System.out.println("Resta: " + restaS);
        System.out.println("Multiplicación: " + multiplicacionS);
        System.out.println("División: " + divisionS);
        
        // byte
        System.out.println("\nOperaciones con byte");

        System.out.print("Ingresa el primer número byte: ");
        byte b1 = (byte) scanner.nextInt();
        System.out.print("Ingresa el segundo número byte: ");
        byte b2 = (byte) scanner.nextInt();

        int sumaB = b1 + b2;
        int restaB = b1 - b2;
        int multiplicacionB = b1 * b2;
        int divisionB = b1 / b2;
        
        System.out.println("\nResultados: ");
        System.out.println("Suma: " + sumaB);
        System.out.println("Resta: " + restaB);
        System.out.println("Multiplicación: " + multiplicacionB);
        System.out.println("División: " + divisionB);
        
        System.out.println();
        
        // tercera parte operaciones lógicas 
        System.out.println("\n3: Operaciones logicas:");
        
        System.out.print("Ingresa el primer número para comparar (x): ");
        int x = scanner.nextInt();
        System.out.print("Ingresa el segundo número para comparar (y): ");
        int y = scanner.nextInt();
        
        boolean esMayor = x > y;
        boolean esMenor = x < y;
        boolean esIgual = x == y;
        boolean ambosPositivos = (x > 0) && (y > 0);   // AND: deben cumplirse las dos condiciones
        boolean unoPositivo = (x > 0) || (y > 0);      // OR: basta que una condición sea verdadera
        
        System.out.println("\nResultados: ");
        System.out.println("x es mayor que y: " + esMayor);
        System.out.println("x es menor que y: " + esMenor);
        System.out.println("x es igual que y: " + esIgual);
        System.out.println("Ambos valores son positivos (AND): " + ambosPositivos);
        System.out.println("Al menos uno es positivo (OR): " + unoPositivo);
        
        System.out.println();
        
        // cuarta parte clasificar edad 
        System.out.println("\n4: Clasificacion segun edad:");
        
        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();
        String categoria; // Variable donde guardaremos la clasificación

        if (edad < 12) {
            categoria = "Niño";
        } else if (edad >= 12 && edad <= 17) {
            categoria = "Adolescente";
        } else if (edad >= 18 && edad <= 59) {
            categoria = "Adulto";
        } else {
            categoria = "Adulto mayor";
        }

        System.out.println("Clasificación de tu edad: " + categoria);
        
        System.out.println();
        
        // quinta parte día de la semana 
        System.out.println("\n5: Día de la Semana: ");

        System.out.print("Ingresa un número del 1 al 7: ");
        int dia = scanner.nextInt();
        String nombreDia;

        switch (dia) {
            case 1:
                nombreDia = "Lunes";
                break;
            case 2:
                nombreDia = "Martes";
                break;
            case 3:
                nombreDia = "Miércoles";
                break;
            case 4:
                nombreDia = "Jueves";
                break;
            case 5:
                nombreDia = "Viernes";
                break;
            case 6:
                nombreDia = "Sábado";
                break;
            case 7:
                nombreDia = "Domingo";
                break;
            default:
                nombreDia = "Número inválido (debe ser del 1 al 7)";
                break;
        }

        System.out.println("El día es: " + nombreDia);
    }

}