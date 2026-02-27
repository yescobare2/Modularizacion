package com.labModularizacion.main;

import java.util.Scanner;
import java.util.Random;

public class MODULARIZACION {

    static Scanner sc = new Scanner(System.in);

    // ===================== MAIN =====================
    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: calculadora(); break;
                case 2: validarContrasena(); break;
                case 3: ejercicioPrimo(); break;
                case 4: sumaPares(); break;
                case 5: conversionTemperatura(); break;
                case 6: contadorVocales(); break;
                case 7: factorial(); break;
                case 8: juegoAdivinanza(); break;
                case 9: pasoPorReferencia(); break;
                case 10: tablaMultiplicar(); break;
                case 0: System.out.println("Programa finalizado."); break;
                default: System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    // ===================== MENU =====================
    public static void mostrarMenu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Calculadora básica");
        System.out.println("2. Validación de contraseña");
        System.out.println("3. Número primo");
        System.out.println("4. Suma de números pares");
        System.out.println("5. Conversión de temperatura");
        System.out.println("6. Contador de vocales");
        System.out.println("7. Factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Paso por referencia");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0. Salir");
    }

    // ===================== VALIDACION =====================
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    // ===================== CALCULADORA =====================
    public static void calculadora() {

        double a = leerDouble("Número 1: ");
        double b = leerDouble("Número 2: ");

        System.out.println("1.Suma 2.Resta 3.Multiplicación 4.División");
        int op = leerEntero("Operación: ");

        switch (op) {
            case 1: System.out.println("Resultado: " + sumar(a,b)); break;
            case 2: System.out.println("Resultado: " + restar(a,b)); break;
            case 3: System.out.println("Resultado: " + multiplicar(a,b)); break;
            case 4:
                if(b == 0)
                    System.out.println("No se puede dividir entre 0");
                else
                    System.out.println("Resultado: " + dividir(a,b));
                break;
        }
    }

    public static double sumar(double a,double b){ return a+b; }
    public static double restar(double a,double b){ return a-b; }
    public static double multiplicar(double a,double b){ return a*b; }
    public static double dividir(double a,double b){ return a/b; }

    // ===================== CONTRASENIA =====================
    public static void validarContrasena() {
        String pass;
        do {
            System.out.print("Ingrese contraseña: ");
            pass = sc.nextLine();
        } while (!pass.equals("1234"));

        System.out.println("Acceso concedido.");
    }

    // ===================== NUMERO PRIMO =====================
    public static void ejercicioPrimo() {
        int n = leerEntero("Ingrese número: ");
        if (esPrimo(n))
            System.out.println("Es primo");
        else
            System.out.println("No es primo");
    }

    public static boolean esPrimo(int n) {
        if (n <= 1) return false;
        for(int i=2;i<=Math.sqrt(n);i++)
            if(n%i==0) return false;
        return true;
    }

    // ===================== SUMA PARES =====================
    public static void sumaPares() {
        int suma = 0;
        int num = leerEntero("Ingrese número (0 para salir): ");

        while (num != 0) {
            if (num % 2 == 0)
                suma += num;

            num = leerEntero("Ingrese número (0 para salir): ");
        }

        System.out.println("Suma de pares: " + suma);
    }

    // ===================== TEMPERATURA =====================
    public static void conversionTemperatura() {

        System.out.println("1. Celsius → Fahrenheit");
        System.out.println("2. Fahrenheit → Celsius");

        int op = leerEntero("Opción: ");
        double temp = leerDouble("Temperatura: ");

        if(op==1)
            System.out.println("Resultado: "+celsiusFahrenheit(temp));
        else if(op==2)
            System.out.println("Resultado: "+fahrenheitCelsius(temp));
    }

    public static double celsiusFahrenheit(double c){
        return (c*9/5)+32;
    }

    public static double fahrenheitCelsius(double f){
        return (f-32)*5/9;
    }

    // ===================== VOCALES =====================
    public static void contadorVocales() {
        System.out.print("Ingrese texto: ");
        String texto = sc.nextLine();

        System.out.println("Vocales: "+contarVocales(texto));
    }

    public static int contarVocales(String t){
        int contador=0;
        t=t.toLowerCase();

        for(char c : t.toCharArray()){
            if("aeiou".indexOf(c)>=0)
                contador++;
        }
        return contador;
    }

    // ===================== FACTORIAL =====================
    public static void factorial() {

        int n = leerEntero("Número: ");

        if(n < 0){
            System.out.println("No puede ser negativo.");
            return;
        }

        long fact=1;
        for(int i=1;i<=n;i++)
            fact*=i;

        System.out.println("Factorial = "+fact);
    }

    // ===================== ADIVINANZA =====================
    public static void juegoAdivinanza() {

        Random r = new Random();
        int secreto = r.nextInt(100)+1;
        int intento;

        do{
            intento = leerEntero("Adivine (1-100): ");

            if(intento < secreto)
                System.out.println("Mayor");
            else if(intento > secreto)
                System.out.println("Menor");

        }while(intento != secreto);

        System.out.println("¡Correcto!");
    }

    // ===================== PASO POR REFERENCIA =====================
    static class Numero {
        int valor;
        Numero(int v){ valor=v; }
    }

    public static void pasoPorReferencia() {

        Numero a = new Numero(leerEntero("Número A: "));
        Numero b = new Numero(leerEntero("Número B: "));

        System.out.println("Antes: A="+a.valor+" B="+b.valor);
        intercambiar(a,b);
        System.out.println("Después: A="+a.valor+" B="+b.valor);
    }

    public static void intercambiar(Numero x, Numero y){
        int temp=x.valor;
        x.valor=y.valor;
        y.valor=temp;
    }

    // ===================== TABLA DE MULTIPLICAR =====================
    public static void tablaMultiplicar() {

        int n = leerEntero("Número: ");

        for(int i=1;i<=10;i++)
            System.out.println(n+" x "+i+" = "+(n*i));
    }
}