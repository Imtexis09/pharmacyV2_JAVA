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
public class Pomadas extends Medicamentos{
    //variables
     private float gramos;
//constructor
     public Pomadas(String n, String l, boolean g, int cB, float c, float pP, LocalDate fF, LocalDate fC,float gr) {
        super(n, l, g, cB, c, pP, fF, fC);
        gramos = gr;
        
    }

    public float getGramos() {
        return gramos;
    }
    

}
