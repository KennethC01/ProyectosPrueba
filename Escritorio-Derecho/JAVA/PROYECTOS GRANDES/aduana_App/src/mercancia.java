/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class mercancia {
    private String codigo;
    private String nombre;
    private String tipo;
    private String origen;
    private String destino;
    
    public mercancia(String codigo, String nombre, String tipo, String origen,String destino){
        this.codigo=codigo;
        this.nombre=nombre;
        this.tipo=tipo;
        this.origen=origen;
        this.destino=destino;
    }
      public String[] toArray() {
        return new String[]{codigo, nombre, tipo, origen, destino};
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " - " + tipo + " - " + origen + " - " + destino;
      }     
}
