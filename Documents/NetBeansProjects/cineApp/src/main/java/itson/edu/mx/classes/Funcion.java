/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.edu.mx.classes;

import java.util.List;

/**
 *
 * @author torre
 */
public class Funcion {

    /**
     * @return the duracionMinutos
     */
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    /**
     * @param duracionMinutos the duracionMinutos to set
     */
    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    /**
     * @return the nombreFuncion
     */
    public String getNombreFuncion() {
        return nombreFuncion;
    }

    /**
     * @param nombreFuncion the nombreFuncion to set
     */
    public void setNombreFuncion(String nombreFuncion) {
        this.nombreFuncion = nombreFuncion;
    }

    /**
     * @return the precioBoleto
     */
    public int getPrecioBoleto() {
        return precioBoleto;
    }

    /**
     * @param precioBoleto the precioBoleto to set
     */
    public void setPrecioBoleto(int precioBoleto) {
        this.precioBoleto = precioBoleto;
    }

    /**
     * @return the salaFuncion
     */
    public Sala getSalaFuncion() {
        return salaFuncion;
    }

    /**
     * @param salaFuncion the salaFuncion to set
     */
    public void setSalaFuncion(Sala salaFuncion) {
        this.salaFuncion = salaFuncion;
    }

    /**
     * @return the horaFuncion
     */
    public String getHoraFuncion() {
        return horaFuncion;
    }

    /**
     * @param horaFuncion the horaFuncion to set
     */
    public void setHoraFuncion(String horaFuncion) {
        this.horaFuncion = horaFuncion;
    }

    
    private String nombreFuncion;
    private int precioBoleto;
    private Sala salaFuncion;
    private String horaFuncion;
    private int duracionMinutos;
    
    public Funcion() {
        
    }
    
    public void rellenarDatos(String nombreFuncion, int precioBoleto, Sala salaFuncion, String horaFuncion) {
        this.nombreFuncion = nombreFuncion;
        this.precioBoleto = precioBoleto;
        this.salaFuncion = salaFuncion;
        this.horaFuncion = horaFuncion;
        this.setDuracionMinutos(getDuracionMinutos());
    }
}
