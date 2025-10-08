/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.Clases;

import java.util.ArrayList;

/**
 *
 * @author torre
 */
public class Torre {

    /**
     * @return the Discos
     */
    public ArrayList<String> getDiscos() {
        return Discos;
    }

    /**
     * @param Discos the Discos to set
     */
    public void setDiscos(ArrayList<String> Discos) {
        this.Discos = Discos;
    }
 
    private ArrayList<String> Discos;
    
    
    
    
    public void generar(int n) { 
        if (n > 8) {
        n = 8;
    } else if (n < 0) {
        n = 0; 
    }    
    Discos = new ArrayList<>(n);
    for (int i = 0; i <= n; i++) {
        switch (i) {
            case 0 -> Discos.add(i, "               █               ");
            case 1 -> Discos.add(i, "              ███              ");
            case 2 -> Discos.add(i, "             █████             ");
            case 3 -> Discos.add(i, "            ███████            ");
            case 4 -> Discos.add(i, "           █████████           ");
            case 5 -> Discos.add(i, "          ███████████          ");
            case 6 -> Discos.add(i, "         █████████████         ");
            case 7 -> Discos.add(i, "        ███████████████        ");
            case 8 -> Discos.add(i, "       █████████████████       ");
        }
    }    
    

       
    
}
}
