
package org.utl.dsm404.model;

/**
 *
 * @author cristianestrada
 */
public class Ciudad {
    private int idCiudad;
    private String nombre;
  

    // Constructor
    public Ciudad(int idCiudad, String nombre) {
        this.idCiudad = idCiudad;
        this.nombre = nombre;
        
    }

    public Ciudad() {    
   }

    // Getters y Setters
    public int getIdCiudad() {
        return idCiudad;
    }

    public void setIdCiudad(int idCiudad) {
        this.idCiudad = idCiudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    @Override
    public String toString() {
        return "Ciudad{idCiudad=" + idCiudad + ", nombre='" + nombre + "}";
    }
}