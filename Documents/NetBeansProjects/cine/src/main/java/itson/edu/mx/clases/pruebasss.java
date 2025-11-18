/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.edu.mx.clases;

import java.util.Scanner;

/**
 *
 * @author torre
 */
public class pruebasss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1) Crear sala
        System.out.print("Ingrese el nombre de la sala: ");
        String nombreSala = sc.nextLine().trim();

        Salas sala = new Salas();
        sala.setNombre(nombreSala);

        // 2) Agregar una función (película)
        System.out.println("\n--- Agregar función (película) a la sala ---");
        System.out.print("Nombre de la película: ");
        String nombrePelicula = sc.nextLine().trim();

        System.out.print("Hora (ej. 19:00): ");
        String hora = sc.nextLine().trim();

        int precio;
        while (true) {
            System.out.print("Precio (entero, ej. 120): ");
            String line = sc.nextLine().trim();
            try {
                precio = Integer.parseInt(line);
                if (precio < 0) {
                    System.out.println("El precio no puede ser negativo. Intenta otra vez.");
                    continue;
                }
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida. Introduce un número entero para el precio.");
            }
        }

        sala.crearyAgregarFuncion(nombrePelicula, hora, precio);

        // Mostrar funciones disponibles (usuario verá 1..N)
        System.out.println("\nFunciones disponibles en \"" + sala.getNombre() + "\":");
        for (int i = 0; i < sala.getPeliculas().size(); i++) {
            System.out.println((i + 1) + ") " + sala.getPeliculas().get(i).toString());
        }

        // 3) Registrar un cliente
        System.out.println("\n--- Registrar cliente ---");
        System.out.print("Nombre del cliente: ");
        String nombreCliente = sc.nextLine().trim();

        int asiento;
        while (true) {
            System.out.print("Número de asiento (entero): ");
            String line = sc.nextLine().trim();
            try {
                asiento = Integer.parseInt(line);
                if (asiento < 1) {
                    System.out.println("El asiento debe ser >= 1. Intenta otra vez.");
                    continue;
                }
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida. Introduce un número entero para el asiento.");
            }
        }

        int funcionInput;
        while (true) {
            System.out.print("Seleccione la función (ingresa el número 1.." + sala.getPeliculas().size() + "): ");
            String line = sc.nextLine().trim();
            try {
                funcionInput = Integer.parseInt(line);
                if (funcionInput < 1 || funcionInput > sala.getPeliculas().size()) {
                    System.out.println("Número de función fuera de rango. Intenta otra vez.");
                    continue;
                }
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida. Introduce un número entero.");
            }
        }

        int pago;
        while (true) {
            System.out.print("Pago (entero): ");
            String line = sc.nextLine().trim();
            try {
                pago = Integer.parseInt(line);
                if (pago < 0) {
                    System.out.println("El pago no puede ser negativo. Intenta otra vez.");
                    continue;
                }
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida. Introduce un número entero para el pago.");
            }
        }

        // Convertimos la elección del usuario (1..N) a índice 0-based
        int funcionIndex = funcionInput - 1;

        // Intentamos agregar el cliente
        try {
            sala.nuevoCliente(nombreCliente, asiento, pago, funcionIndex);
            System.out.println("\nCliente agregado correctamente.");
        } catch (IndexOutOfBoundsException | IllegalStateException ex) {
            System.out.println("\nError al agregar cliente: " + ex.getMessage());
            sc.close();
            return;
        }

        // Mostrar resumen
        System.out.println("\n--- Resumen ---");
        System.out.println("Sala: " + sala.getNombre());
        System.out.println("Funciones:");
        for (int i = 0; i < sala.getPeliculas().size(); i++) {
            System.out.println((i + 1) + ") " + sala.getPeliculas().get(i));
        }

        System.out.println("\nClientes registrados:");
        for (int i = 0; i < sala.getClientes().size(); i++) {
            System.out.println((i + 1) + ") " + sala.getClientes().get(i));
        }

        sc.close();
    
    }
}
