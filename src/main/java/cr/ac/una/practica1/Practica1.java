/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cr.ac.una.practica1;

/**
 *
 * @author andre_3e6xvb2
 */
public class Practica1 {

    public static void main(String[] args) {
        Calculadora calcu = new Calculadora();
        System.out.println("Resultado suma: " + calcu.suma(10, 90));
        System.out.println("Resultado resta: " + calcu.resta(100,90));
        System.out.println("Resultado suma: " + calcu.suma(100, 90));
        System.out.println("Resultado resta: " + calcu.resta(1000,90));
        System.out.println("Cantidad de operaciones: " + calcu.getContador());
    }
}
