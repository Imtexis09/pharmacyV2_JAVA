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
public class Jarabes extends Medicamentos{
    //variables
      private float mililitros; 
    private boolean vasoDosificador;
//constructor
    public Jarabes(String n, String l, boolean g, int cB, float c, float pP, LocalDate fF, LocalDate fC,float m,boolean vD) {
        super(n, l, g, cB, c, pP, fF, fC);
        mililitros = m;
        vasoDosificador = vD;
    }

    public float getMililitros() {
        return mililitros;
    }

    public boolean isVasoDosificador() {
        return vasoDosificador;
    }
    

}
