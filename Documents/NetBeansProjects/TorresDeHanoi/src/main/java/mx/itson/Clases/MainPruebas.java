/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.Clases;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author torre
 */
public class MainPruebas {
    
    public static void main(String[] args) {
        Torre TorreA = new Torre();
        TorreA.generar(4);
        for (int i = 0; i < TorreA.getDiscos().size(); i++) {
        System.out.println(TorreA.getDiscos().get(i));
        
    }
    System.out.println(TorreA.getDiscos().size());    
    MovimientosTorres hanoi = new MovimientosTorres();
    List<String> pasos = new ArrayList<>();
    System.out.println(hanoi.resolver(TorreA.getDiscos().size(), 1, 2, 3, pasos));
    
    }
    
   
    
    
}
