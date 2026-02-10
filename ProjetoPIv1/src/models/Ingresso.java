/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;


public class Ingresso {
    //Atributos:
    private int idIngresso = 0;
    private int idSessaoFK = 0;
    private boolean meiaEntrada;
    private float valorIngresso = 0;
     private String poltrona = "";
    
   public Ingresso() {
       
   }
   
   public Ingresso(int idIngresso, int idSessaoFK, boolean meiaEntrada, float valorIngresso, String poltrona) {
        this.idIngresso = idIngresso;
        this.idSessaoFK = idSessaoFK;
        this.meiaEntrada = meiaEntrada;
        this.valorIngresso = valorIngresso;
        this.poltrona = poltrona;
    }

    public int getIdIngresso() {
        return idIngresso;
    }

    public void setIdIngresso(int idIngresso) {
        this.idIngresso = idIngresso;
    }

    public int getIdSessaoFK() {
        return idSessaoFK;
    }

    public void setIdSessaoFK(int idSessaoFK) {
        this.idSessaoFK = idSessaoFK;
    }

    public boolean isMeiaEntrada() {
        return meiaEntrada;
    }

    public void setMeiaEntrada(boolean meiaEntrada) {
        this.meiaEntrada = meiaEntrada;
    }

    public float getValorIngresso() {
        return valorIngresso;
    }

    public void setValorIngresso(float valor) {
        this.valorIngresso = valor;
    }
    
    public String getPoltrona() {
        return poltrona;
    }

    public void setPoltrona(String poltrona) {
        this.poltrona = poltrona;
    }

    @Override
    public String toString() {
        String tipo = meiaEntrada ? "MEIA" : "INTEIRA";
        return idIngresso + ";" + idSessaoFK + ";" + tipo + ";" + valorIngresso + ";" + poltrona;
    }

}
