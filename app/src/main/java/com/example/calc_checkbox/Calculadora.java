// Indica la carpeta o el proyecto al que pertenece este archivo
package com.example.calc_checkbox;

// Creamos la clase principal llamada Calculadora (nuestro molde de POO)
public class Calculadora {

    // Método para sumar que recibe dos números decimales (a y b)
    public double sumar(double a, double b) {
        // Calcula la suma y devuelve el resultado
        return a + b;
    }

    // Método para restar que recibe dos números decimales
    public double restar(double a, double b) {
        // Calcula la resta y devuelve el resultado
        return a - b;
    }

    // Método para multiplicar que recibe dos números decimales
    public double multiplicar(double a, double b) {
        // Calcula la multiplicación y devuelve el resultado
        return a * b;
    }

    // Método para dividir, avisa que puede soltar un error matemático (ArithmeticException)
    public double dividir(double a, double b) throws ArithmeticException {
        // Revisa si el usuario intentó dividir entre cero
        if (b == 0) {
            // Si es cero, lanza una alerta a propósito para que la app no explote
            throw new ArithmeticException("No se puede dividir por cero");
        }
        // Si todo está bien, calcula la división normal y devuelve el resultado
        return a / b;
    }
}