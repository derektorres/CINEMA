/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.edu.mx.classes;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author torre
 */
public class Sala {

    /**
     * @return the clientes
     */
    public List<Cliente> getClientes() {
        return clientes;
    }

    /**
     * @param clientes the clientes to set
     */
    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    /**
     * @return the salaID
     */
    public int getSalaID() {
        return salaID;
    }

    /**
     * @param salaID the salaID to set
     */
    public void setSalaID(int salaID) {
        this.salaID = salaID;
    }

    /**
     * @return the nombreSala
     */
    public String getNombreSala() {
        return nombreSala;
    }

    /**
     * @param nombreSala the nombreSala to set
     */
    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }

    /**
     * @return the asientos
     */
    public List<Asiento> getAsientos() {
        return asientos;
    }

    /**
     * @param asientos the asientos to set
     */
    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }

    /**
     * @return the funciones
     */
    public List<Funcion> getFunciones() {
        return funciones;
    }

    /**
     * @param funciones the funciones to set
     */
    public void setFunciones(List<Funcion> funciones) {
        this.funciones = funciones;
    }
    
    public Sala() {
        this.asientos = new ArrayList<>();
        this.funciones = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }
    
    
    public void rellenarDatos(int salaID, String nombreSala, List<Asiento> asientos, List<Funcion> funciones) {
        this.setSalaID(salaID);
        this.setNombreSala(nombreSala);
        this.asientos = asientos;
        this.funciones = funciones;
    }

    public void agregarCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }
    
    public double getPrecioFuncion() {
    
    if (funciones != null && !funciones.isEmpty()) {
        return funciones.get(0).getPrecioBoleto(); 
    }
    return 0.0; 
}
    
    private int salaID;
    private String nombreSala;
    private List<Asiento> asientos;
    private List<Funcion> funciones;
    private List<Cliente> clientes;
    
    
}
