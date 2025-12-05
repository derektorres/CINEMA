/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.edu.mx.classes;

/**
 *
 * @author torre
 */
public class Cliente {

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
     * @return the idAsiento
     */
    public int getIdAsiento() {
        return idAsiento;
    }

    /**
     * @param idAsiento the idAsiento to set
     */
    public void setIdAsiento(int idAsiento) {
        this.idAsiento = idAsiento;
    }

    /**
     * @return the clienteNombre
     */
    public String getClienteNombre() {
        return clienteNombre;
    }

    /**
     * @param clienteNombre the clienteNombre to set
     */
    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    /**
     * @return the clientePago
     */
    public double getClientePago() {
        return clientePago;
    }

    /**
     * @param clientePago the clientePago to set
     */
    public void setClientePago(double clientePago) {
        this.clientePago = clientePago;
    }
    
    
    public Cliente(String nombre, double pago, String nombreSala, int idAsiento) {
        this.clienteNombre = nombre;
        this.clientePago = pago;
        this.nombreSala = nombreSala;
        this.idAsiento = idAsiento;
    }
    
    private String clienteNombre;
    private double clientePago;
    private int idAsiento;
    private String nombreSala;
    
    
}
    

