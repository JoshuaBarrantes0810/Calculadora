/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.una.practica1;

/**
 *
 * @author andre_3e6xvb2
 */
public class Calculadora {
    private int contador;
    
    public Calculadora(){
        contador=0;
    }
    
    public int suma(int a, int b){
        contador++;
        return a+b;
    }
    public int resta(int a, int b){
        contador++;
        return a-b;
    }
    public int getContador(){
        return this.contador;
    }
}
