/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase_13;

/**
 *
 * @author Usuario
 */
public class CLASE_13 {
    public static void main(String[] args) {
        
        double nota1 = 8.5;
        double nota2 = 9.0;

        // Llamado del método
        double resultado = calcularPromedio(nota1, nota2);
        
        // Mostrar resultado en consola
        System.out.println("El promedio de las notas es: " + resultado);
    }
    // Método que recibe dos parámetros y retorna el promedio
    public static double calcularPromedio(double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
    }
}
