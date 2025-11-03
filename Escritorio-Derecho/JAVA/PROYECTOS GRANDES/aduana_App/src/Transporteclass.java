/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MANUEL CABALLERO
 */
public class Transporteclass {
   private String tipo;
   private String placa;
   private String empresa;
   private String conductor;
   private String salida;
   private String entrada;
   
   public Transporteclass(String tipo, String placa, String empresa, String conductor, String salida, String entrada) {
       this.tipo = tipo;
        this.placa = placa;
        this.empresa = empresa;
        this.conductor = conductor;
        this.entrada = entrada;
        this.salida = salida;
    }

    // Getters
    public String gettipo() { return tipo; }
    public String getplaca() { return placa; }
    public String getempresa() { return empresa; }
    public String getconductor() { return conductor; }
    public String getentrada() { return entrada; }
    public String getsalida() { return salida; }
}
   
   
   

