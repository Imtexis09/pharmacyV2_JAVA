/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.farmaciav2;

import java.time.LocalDate;

/**
 *
 * @author atp09
 */
public abstract class Medicamentos {
    //variables
    private String nombre;
    private String laboratorio;
    private boolean generico;
    private int codigoBarras;
    private float costo;
    private float precioPublico;
    private LocalDate fechaFabricacion;
    private LocalDate fechaCaducidad;

    //constructor

    
    public Medicamentos (String n, String l, boolean g, int cB, float c, float pP, LocalDate fF, LocalDate fC){
        nombre = n;
        laboratorio = l;
        generico = g;
        codigoBarras = cB;
        costo = c;
        precioPublico = pP;
        fechaFabricacion = fF;
        fechaCaducidad = fC;
              
    }
    //getters

    public String getNombre() {
        return nombre;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public boolean isGenerico() {
        return generico;
    }

    public int getCodigoBarras() {
        return codigoBarras;
    }

    public float getCosto() {
        return costo;
    }

    public float getPrecioPublico() {
        return precioPublico;
    }

    public LocalDate getFechaFabricacion() {
        return fechaFabricacion;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }
    
    
    
    //staying methods
     //aumentar % de precio publico
    public void aumento(float porcentajePP, float porcentajeC){
        precioPublico = precioPublico + (precioPublico*(porcentajePP/100));
        costo = costo + (costo*(porcentajeC/100));
    }

    @Override
    public String toString() {
        return "Medicamento{" + "nombre=" + nombre + ", laboratorio=" + laboratorio + ", precioPublico=" + precioPublico+", generico=" + generico + ", codigoBarras=" + codigoBarras  + '}';
    }

  
    
    boolean patente(){
        if(generico == false){
        return true;    
        }
        else{
            return false;
        }
        
        
    }
    
    boolean Cgenerico(){
         if(generico == true){
        return true;    
        }
        else{
            return false;
        }
        
    }
    
    boolean compararNombre(String searchNombre){
        if(searchNombre.equals(nombre)){
            return true;
        } 
        else{
            return false;
        }
    }
    
   boolean compararCodigoBarras(int cbarras){
          if(cbarras == codigoBarras){
            return true;
        } 
        else{
            return false;
        }
   }
    
    }
