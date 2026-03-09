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
public class Pastillas extends Medicamentos {
    //variables
    private int numTabletas;
    private float miligramos;
//constructor 

    public Pastillas(String n, String l, boolean g, int cB, float c, float pP, LocalDate fF, LocalDate fC,int nT, float m) {
        super(n, l, g, cB, c, pP, fF, fC);
        numTabletas = nT;
        miligramos = m;
    }

    public int getNumTabletas() {
        return numTabletas;
    }

    public float getMiligramos() {
        return miligramos;
    }

   
    

   
}
