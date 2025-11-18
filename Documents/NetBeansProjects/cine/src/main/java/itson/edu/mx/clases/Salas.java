/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.edu.mx.clases;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author torre
 */
public class Salas {

    private List<Peliculas> peliculas = new ArrayList<>();
    private String nombre;
    private List<Clientes> clientes = new ArrayList<>(15);

    public List<Clientes> getClientes() {
        return clientes;
    }

    public void setClientes(List<Clientes> clientes) {
        this.clientes = clientes;
    }

    public List<Peliculas> getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(List<Peliculas> peliculas) {
        this.peliculas = peliculas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Peliculas crearyAgregarFuncion(String nombrePelicula, String hora, int precio) {
        Peliculas p = new Peliculas();
        p.setNombre(nombrePelicula);
        p.setHora(hora);
        p.setPrecio(precio);
        peliculas.add(p);
        return p;
    }

    
     
    public Clientes nuevoCliente(String nombreCliente, int asiento, int pago, int funcion) {
        if (peliculas == null || peliculas.isEmpty()) {
            throw new IllegalStateException("No hay funciones registradas en esta sala.");
        }
        // Ahora 'funcion' es índice 0-based
        if (funcion < 0 || funcion >= peliculas.size()) {
            throw new IndexOutOfBoundsException(
                "Índice de función fuera de rango: " + funcion + ". Rango válido: 0.." + (peliculas.size() - 1));
        }

        Clientes c = new Clientes();
        c.setAsiento(asiento);
        c.setFuncion(peliculas.get(funcion).getNombre());
        c.setPago(pago);
        c.setNombre(nombreCliente);
        clientes.add(c);
        return c;
    }
}


