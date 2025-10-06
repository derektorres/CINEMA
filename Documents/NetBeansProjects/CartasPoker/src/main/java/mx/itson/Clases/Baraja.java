/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.Clases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 *
 * @author torre
 */
public class Baraja {
    
    private List<Carta> cartas;

    public Baraja() {
        crearBaraja();
    }

    public void crearBaraja() {
        cartas = new ArrayList<>();
        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        String[] valores = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};

        for (String palo : palos) {
            for (String valor : valores) {
                cartas.add(new Carta(palo, valor)); // Ajusta constructor si tu Carta tiene más atributos
            }
        }

        
        Collections.shuffle(cartas, new Random());
    }

    
    public Carta tomarCarta() {
        if (cartas == null || cartas.isEmpty()) return null;
        Carta c = cartas.remove(0);
        return c;
        
    }

    
    public int cartasRestantes() {
        return cartas == null ? 0 : cartas.size();
    }
}
