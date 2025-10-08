/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.Clases;

import java.util.List;

/**
 *
 * @author torre
 */
public class MovimientosTorres {
    
    
    
    
    public int resolver(int n, int origen, int auxiliar, int destino, List<String> pasos) {  
    if (n <= 0) return 0;
    
    if (n >= 31) return Integer.MAX_VALUE;
    return resolver(n - 1, origen, destino, auxiliar, null)
         + 1
         + resolver(n - 1, auxiliar, origen, destino, null);   
}
}
