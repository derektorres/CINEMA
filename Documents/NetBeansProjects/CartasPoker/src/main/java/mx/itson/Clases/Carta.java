/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.Clases;

/**
 *
 * @author torre
 */
public class Carta {
    
   private String palo;   
    private String valor; 
    private String color;  

    public Carta(String palo, String valor) {
        this.palo = palo;
        this.valor = valor;
        this.color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";
    }

    public String getPalo() { return palo; }
    public String getValor() { return valor; }
    public String getColor() { return color; }

    @Override
    public String toString() {
        return valor + " de " + palo + " (" + color + ")";
    }

}

 
 