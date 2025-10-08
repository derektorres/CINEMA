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
        if (n > 0) {
            } else {
            return 0;
        }
        if (n < 31) {
            return (1 << n) - 1;
        }
        long movimientos = 1L;
        for (int i = 0; i < n; i++) {
        movimientos <<= 1;
        if (movimientos - 1 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
    }
    return (int)(movimientos - 1);
}}
