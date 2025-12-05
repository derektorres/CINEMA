/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.edu.mx.classes;

/**
 *
 * @author torre
 */
public class Asiento {

    /**
     * @return the asientoID
     */
    public int getAsientoID() {
        return asientoID;
    }

    /**
     * @param asientoID the asientoID to set
     */
    public void setAsientoID(int asientoID) {
        this.asientoID = asientoID;
    }

    /**
     * @return the ocupao
     */
    public boolean isOcupao() {
        return ocupao;
    }

    /**
     * @param ocupao the ocupao to set
     */
    public void setOcupao(boolean ocupao) {
        this.ocupao = ocupao;
    }
    
    private int asientoID;
    private boolean ocupao;
    

    public void rellenarDatos(int id, boolean ocupado) {
        
        this.asientoID = id;
        this.ocupao = ocupado;
    }
}
