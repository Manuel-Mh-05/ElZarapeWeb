/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm404.model;
public class Alimento {
    private int idAlimento;
    private Producto idProducto;

    public int getIdAlimento() {
        return idAlimento;
    }

    public void setIdAlimento(int idAlimento) {
        this.idAlimento = idAlimento;
    }

    public Producto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Producto idProducto) {
        this.idProducto = idProducto;
    }

    public Alimento(int idAlimento, Producto idProducto) {
        this.idAlimento = idAlimento;
        this.idProducto = idProducto;
    }

    public Alimento() {
    }

    @Override
    public String toString() {
        return "Alimento{" + "idAlimento=" + idAlimento + ", idProducto=" + idProducto + '}';
    }
    
    
}
