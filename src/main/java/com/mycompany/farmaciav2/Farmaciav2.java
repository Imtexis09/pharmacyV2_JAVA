/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.farmaciav2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author atp09
 */
public class Farmaciav2 {

    public static void main(String[] args) {
        ArrayList<Medicamentos> medicamentos = new ArrayList(); //only an array c:

        Scanner leer = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        int op = 0;
        String op2;

        //medicamentos en general
        String nombre;
        String laboratorio;
        boolean generico;
        int codigoBarras;
        float costo;
        float precioPublico;
        String fechaFabricacion;
        LocalDate dateF;
        String fechaCaducidad;
        LocalDate dateC;
        //pastillas
        int numTabletas;
        float miligramos;

        int contadorP = 0;
        //jarabes
        float mililitros;
        boolean vasoDosificador;

        int contadorJ = 0;
        //pomadas
        float gramos;
        int contadorPom = 0;

        //para opcion1
        String tipoM;

        //stringconfirmacion
        String confirmexit;
        boolean exit = false;

        do {
            System.out.println("=======FARMACIAS DEL AHORRO========");
            System.out.println("1.-Ingresar un medicamento.");
            System.out.println("2.-Borrar un medicamento.");
            System.out.println("3.-Modificar un medicamento.");
            System.out.println("4.-Imprimir Medicamento de Patente.");
            System.out.println("5.-Imprimir Medicamento Genérico");
            System.out.println("6.-Imprimir Resumen");
            System.out.println("7.-Buscar");
            System.out.println("8.-Ordenar por método de la Burbuja e Imprimir.");
            System.out.println("9.-Salir");

            System.out.print("\nSeleccione una opcion: ");
            op = Integer.parseInt(leer.nextLine().trim());

            switch (op) {
                case 1:
                    System.out.println("\n1.Ingresar un medicamento");
                    System.out.println("a) Pastillas.");
                    System.out.println("b) Jarabes.");
                    System.out.println("c) Pomadas");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();

                    switch (op2) {
                        case "a":
                            tipoM = "UNA PASTILLA";
                            System.out.println("======INGRESAR " + tipoM + "=====");
                            System.out.print("Ingrese el nombre: ");
                            nombre = leer.nextLine().trim();

                            System.out.print("Ingrese el laboratorio: ");
                            laboratorio = leer.nextLine().trim();

                            System.out.print("¿Es generico?: ");
                            generico = Boolean.parseBoolean(leer.nextLine().trim());

                            System.out.print("Ingrese el codigo de barras: ");
                            codigoBarras = Integer.parseInt(leer.nextLine().trim());

                            System.out.print("Ingrese el costo: ");
                            costo = Float.parseFloat(leer.nextLine().trim());

                            System.out.print("Ingrese el precio al publico: ");
                            precioPublico = Float.parseFloat(leer.nextLine().trim());

                            dateF = null;
                            while (dateF == null) {
                                System.out.print("Ingrese la fecha de fabricacion: ");
                                fechaFabricacion = leer.nextLine().trim();
                                try {
                                    dateF = LocalDate.parse(fechaFabricacion, formatter);
                                } catch (DateTimeParseException e) {
                                    System.out.println("Invalid date format. Please try again.");
                                }
                            }

                            ;
                            dateC = null;
                            while (dateC == null) {
                                System.out.print("Ingrese la fecha de caducidad: ");
                                fechaCaducidad = leer.nextLine().trim();

                                try {
                                    dateC = LocalDate.parse(fechaCaducidad, formatter);
                                } catch (DateTimeParseException e) {
                                    System.out.println("Invalid date format. Please try again.");
                                }
                            }
                            System.out.print("Ingrese el num. de tabletas: ");
                            numTabletas = Integer.parseInt(leer.nextLine().trim());

                            System.out.print("Ingrese el numero de miligramos: ");
                            miligramos = Float.parseFloat(leer.nextLine().trim());

                            //creacion del objeto
                            Pastillas pastilla = new Pastillas(nombre, laboratorio, generico, codigoBarras, costo, precioPublico, dateF, dateC, numTabletas, miligramos);
                            //añadir al vector principal
                            medicamentos.add(pastilla);

                            contadorP++;

                            break;

                        case "b":
                            tipoM = "UN JARABE";
                            System.out.println("======INGRESAR " + tipoM + "=====");
                            System.out.print("Ingrese el nombre: ");
                            nombre = leer.nextLine().trim();

                            System.out.print("Ingrese el laboratorio: ");
                            laboratorio = leer.nextLine().trim();

                            System.out.print("¿Es generico?: ");
                            generico = Boolean.parseBoolean(leer.nextLine().trim());

                            System.out.print("Ingrese el codigo de barras: ");
                            codigoBarras = Integer.parseInt(leer.nextLine().trim());

                            System.out.print("Ingrese el costo: ");
                            costo = Float.parseFloat(leer.nextLine().trim());

                            System.out.print("Ingrese el precio al publico: ");
                            precioPublico = Float.parseFloat(leer.nextLine().trim());

                            dateF = null;
                            while (dateF == null) {
                                System.out.print("Ingrese la fecha de fabricacion: ");
                                fechaFabricacion = leer.nextLine().trim();
                                try {
                                    dateF = LocalDate.parse(fechaFabricacion, formatter);
                                } catch (DateTimeParseException e) {
                                    System.out.println("Invalid date format. Please try again.");
                                }
                            }

                            ;
                            dateC = null;
                            while (dateC == null) {
                                System.out.print("Ingrese la fecha de caducidad: ");
                                fechaCaducidad = leer.nextLine().trim();

                                try {
                                    dateC = LocalDate.parse(fechaCaducidad, formatter);
                                } catch (DateTimeParseException e) {
                                    System.out.println("Invalid date format. Please try again.");
                                }
                            }

                            System.out.print("Ingrese los mililitros: ");
                            mililitros = Float.parseFloat(leer.nextLine().trim());

                            System.out.print("¿Tiene vaso dosificador?: ");
                            vasoDosificador = Boolean.parseBoolean(leer.nextLine().trim());

                            //creacion del objeto
                            Jarabes jarabe = new Jarabes(nombre, laboratorio, generico, codigoBarras, costo, precioPublico, dateF, dateC, mililitros, vasoDosificador);
                            //añadir al vector principal
                            medicamentos.add(jarabe);

                            contadorJ++;

                            break;
                        case "c":
                            tipoM = "UNA POMADA";
                            System.out.println("======INGRESAR " + tipoM + "=====");
                            System.out.print("Ingrese el nombre: ");
                            nombre = leer.nextLine().trim();

                            System.out.print("Ingrese el laboratorio: ");
                            laboratorio = leer.nextLine().trim();

                            System.out.print("¿Es generico?: ");
                            generico = Boolean.parseBoolean(leer.nextLine().trim());

                            System.out.print("Ingrese el codigo de barras: ");
                            codigoBarras = Integer.parseInt(leer.nextLine().trim());

                            System.out.print("Ingrese el costo: ");
                            costo = Float.parseFloat(leer.nextLine().trim());

                            System.out.print("Ingrese el precio al publico: ");
                            precioPublico = Float.parseFloat(leer.nextLine().trim());

                            dateF = null;
                            while (dateF == null) {
                                System.out.print("Ingrese la fecha de fabricacion: ");
                                fechaFabricacion = leer.nextLine().trim();
                                try {
                                    dateF = LocalDate.parse(fechaFabricacion, formatter);
                                } catch (DateTimeParseException e) {
                                    System.out.println("Invalid date format. Please try again.");
                                }
                            }

                            ;
                            dateC = null;
                            while (dateC == null) {
                                System.out.print("Ingrese la fecha de caducidad: ");
                                fechaCaducidad = leer.nextLine().trim();

                                try {
                                    dateC = LocalDate.parse(fechaCaducidad, formatter);
                                } catch (DateTimeParseException e) {
                                    System.out.println("Invalid date format. Please try again.");
                                }
                            }
                            System.out.print("Ingrese los gramos: ");
                            gramos = Float.parseFloat(leer.nextLine().trim());

                            //creacion del objeto
                            Pomadas pomada = new Pomadas(nombre, laboratorio, generico, codigoBarras, costo, precioPublico, dateF, dateC, gramos);
                            //añadir al vector principal
                            medicamentos.add(pomada);

                            contadorPom++;

                            break;
                    }
                    break;
                case 2:

                    String confirmar;
                    int indiceDelete;
                    System.out.println("\n2.Borrar un medicamento.");
                    System.out.println("a) Pastillas.");
                    System.out.println("b) Jarabes.");
                    System.out.println("c) Pomadas");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();

                    switch (op2) {
                        case "a":

                            tipoM = "UNA PASTILLA";

                            System.out.println("======ELIMINAR " + tipoM + "=====");
                            System.out.println("Ingrese el indice a eliminar (1-" + contadorP + ")");
                            indiceDelete = Integer.parseInt(leer.nextLine().trim());

                            System.out.println("\n¿Estas seguro de eliminar la pastilla " + indiceDelete + " ? (s/n)");
                            confirmar = leer.nextLine().trim();
                            if (confirmar.equals("s")) {

                                int contadorp2 = 0;
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    if (medicamentos.get(i) instanceof Pastillas) {
                                        if (contadorp2 == indiceDelete - 1) {
                                            medicamentos.remove(i);
                                            break;
                                        }
                                        //cuenta las de la clase Pastillas
                                        contadorp2++;
                                    }

                                }
                                contadorP--;

                                JOptionPane.showMessageDialog(null,"La pastilla " + indiceDelete + " fue eliminada con exito","ELIMINAR UNA PASTILLA",JOptionPane.INFORMATION_MESSAGE);
                            } else {
                              
                                JOptionPane.showMessageDialog(null,"La pastilla " + indiceDelete + " no fue eliminada" , "ELIMINAR UNA PASTILLA",JOptionPane.INFORMATION_MESSAGE);
                            }

                            break;
                        case "b":

                            tipoM = "UN JARABE";

                            System.out.println("======ELIMINAR " + tipoM + "=====");
                            System.out.println("Ingrese el indice a eliminar (1-"+contadorJ+")");
                            indiceDelete = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("\n¿Estas seguro de eliminar el jarabe " + indiceDelete + " ? (s/n)");
                            confirmar = leer.nextLine().trim();

                            if (confirmar.equals("s")) {
                                int contadorj2 = 0;
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    if (medicamentos.get(i) instanceof Jarabes) {
                                        if (contadorj2 == indiceDelete - 1) {
                                            medicamentos.remove(i);
                                            break;
                                        }
                                        //cuenta las de la clase Jarabe
                                        contadorj2++;
                                    }

                                }
                                contadorJ--;

                                JOptionPane.showMessageDialog(null, "El jarabe " + indiceDelete + " fue eliminada con exito", "ELIMINAR UN JARABE", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                               
                                JOptionPane.showMessageDialog(null,"El jarabe " + indiceDelete + " no fue eliminada","ELIMINAR UN JARABE", JOptionPane.INFORMATION_MESSAGE);
                            }

                            break;
                        case "c":
                            tipoM = "UNA POMADA";

                            System.out.println("======ELIMINAR " + tipoM + "=====");
                            System.out.println("Ingrese el indice a eliminar (1-"+contadorPom+")");
                            indiceDelete = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("\n¿Estas seguro de eliminar la pomada " + indiceDelete + " ? (s/n)");
                            confirmar = leer.nextLine().trim();
                            if (confirmar.equals("s")) {

                                int contadorpom2 = 0;
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    if (medicamentos.get(i) instanceof Pomadas) {
                                        if (contadorpom2 == indiceDelete - 1) {
                                            medicamentos.remove(i);
                                            break;
                                        }
                                        //cuenta las de la clase Pastillas
                                        contadorpom2++;
                                    }

                                }

                                contadorPom--;
                               
                                JOptionPane.showMessageDialog(null, "La pomada " + indiceDelete + " fue eliminada con exito","ELIMINAR UNA POMADA", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                              
                                JOptionPane.showMessageDialog(null, "La pomada " + indiceDelete + " no fue eliminada", "ELIMINAR UNA POMADA", JOptionPane.INFORMATION_MESSAGE);
                            }

                            break;
                    }

                    break;

                case 3:
                    String confirmar3;
                    int indice3;
                    float costoM;
                    float precioP;
                    float porcentajeC,
                     porcentajePP;
                    System.out.println("\n3.Modificar un medicamento");
                    System.out.println("a) Modificar el precio de una pastilla.");
                    System.out.println("b) Modificar el precio de todas las pastillas (porcentaje del costo)");
                    System.out.println("c) Modificar el precio de un jarabe.");
                    System.out.println("d) Modificar el precio de todos los jarabes (porcentaje del costo).");
                    System.out.println("e) Modificar el precio de una pomada. ");
                    System.out.println("f) Modificar el precio de todas las pomadas (porcentaje del costo).");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine();

                    switch (op2) {
                        case "a":
                            tipoM = "UNA PASTILLA";

                            System.out.println("======MODIFICAR EL PRECIO A " + tipoM + "=====");
                            System.out.println("Ingrese el indice a modicar: ");
                            indice3 = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("Ingrese el nuevo COSTO DEL MEDICAMENTO: ");
                            costoM = Float.parseFloat(leer.nextLine().trim());
                            System.out.println("Ingrese el nuevo PRECIO AL PUBLICO: ");
                            precioP = Float.parseFloat(leer.nextLine().trim());

                            System.out.println("\n¿Desea realizar los cambios? (s/n) ");
                            confirmar3 = leer.nextLine().trim();
                            if (confirmar3.equals("s")) {

                                int contadorp2 = 0;
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    //se busca con el indice general i
                                    if (medicamentos.get(i) instanceof Pastillas) {
                                        //comparamos si coincide 
                                        if (contadorp2 == indice3) {
                                            //obtenemos el indice en el arreglo
                                            Medicamentos mmodify = medicamentos.get(i);
                                            //lo parseamos al arreglo de la clase a modificar
                                            Pastillas pmodify = (Pastillas) mmodify;
                                            //obtenemos sus parametros
                                            String n = pmodify.getNombre();
                                            String l = pmodify.getLaboratorio();
                                            boolean g = pmodify.isGenerico();
                                            int cB = pmodify.getCodigoBarras();
                                            float c = costoM; //modificacion
                                            float pP = precioP; //modificacion
                                            LocalDate fF = pmodify.getFechaFabricacion();
                                            LocalDate fC = pmodify.getFechaCaducidad();
                                            int nT = pmodify.getNumTabletas();
                                            float m = pmodify.getMiligramos();
                                            //se los volvemos a poner con set en el indice i
                                            Pastillas pnew = new Pastillas(n, l, g, cB, c, pP, fF, fC, nT, m);
                                            medicamentos.set(i, pnew);
                                            break;
                                        }
                                        //cuenta las de la clase Pastillas
                                        contadorp2++;
                                    }

                                }

               
                                JOptionPane.showMessageDialog(null, "Cambios realizados con EXITO", 
                                        "MODIFICAR EL PRECIO A UNA PASTILLA", JOptionPane.INFORMATION_MESSAGE);
                            
                            } else {

                                JOptionPane.showMessageDialog(null, "No se realizaron los cambios", 
                                        "MODIFICAR EL PRECIO A UNA PASTILLA", JOptionPane.INFORMATION_MESSAGE);
                            
                            }

                            break;

                        case "b":
                            tipoM = "TODAS LAS PASTILLAS";

                            System.out.println("======MODIFICAR EL PRECIO A " + tipoM + "=====");
                            System.out.println("Ingrese el % de aumento al COSTO DEL MEDICAMENTO: ");
                            porcentajeC = Float.parseFloat(leer.nextLine().trim());
                            System.out.println("Ingrese el % de aumento al PRECIO AL PUBLICO: ");
                            porcentajePP = Float.parseFloat(leer.nextLine().trim());

                            System.out.println("\n¿Desea realizar los cambios? (s/n) ");
                            confirmar3 = leer.nextLine().trim();
                            if (confirmar3.equals("s")) {

                                for (int i = 0; i < medicamentos.size(); i++) {
                                    //este if detecta que son parte de la clase Pastillas
                                    if (medicamentos.get(i) instanceof Pastillas) {

                                        medicamentos.get(i).aumento(porcentajePP, porcentajeC);

                                    }
                                }

                                System.out.println("Cambios realizados con EXITO");
                                
                                JOptionPane.showMessageDialog(null, "Cambios realizados con EXITO", 
                                        "MODIFICAR EL PRECIO A TODAS LAS PASTILLAS", JOptionPane.INFORMATION_MESSAGE);
                            
                            } else {
                               
                                
                                   JOptionPane.showMessageDialog(null, "No se realizaron los cambios", 
                                        "MODIFICAR EL PRECIO A TODAS LAS PASTILLAS", JOptionPane.INFORMATION_MESSAGE);
                            
                            }

                            break;

                        case "c":
                            tipoM = "UN JARABE";

                            System.out.println("======MODIFICAR EL PRECIO A " + tipoM + "=====");
                            System.out.println("Ingrese el indice a modicar: ");
                            indice3 = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("Ingrese el nuevo COSTO DEL MEDICAMENTO: ");
                            costoM = Float.parseFloat(leer.nextLine().trim());
                            System.out.println("Ingrese el nuevo PRECIO AL PUBLICO: ");
                            precioP = Float.parseFloat(leer.nextLine().trim());

                            System.out.println("\n¿Desea realizar los cambios? (s/n) ");
                            confirmar3 = leer.nextLine().trim();
                            if (confirmar3.equals("s")) {

                                int contadorj2 = 0;
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    //se busca con el indice general i
                                    if (medicamentos.get(i) instanceof Jarabes) {
                                        //comparamos si coincide 
                                        if (contadorj2 == indice3) {
                                            //obtenemos el indice en el arreglo
                                            Medicamentos mmodify = medicamentos.get(i);
                                            //lo parseamos al arreglo de la clase a modificar
                                            Jarabes jmodify = (Jarabes) mmodify;
                                            //obtenemos sus parametros
                                            String n = jmodify.getNombre();
                                            String l = jmodify.getLaboratorio();
                                            boolean g = jmodify.isGenerico();
                                            int cB = jmodify.getCodigoBarras();
                                            float c = costoM; //modificacion
                                            float pP = precioP; //modificacion
                                            LocalDate fF = jmodify.getFechaFabricacion();
                                            LocalDate fC = jmodify.getFechaCaducidad();
                                            float m = jmodify.getMililitros();
                                            boolean vD = jmodify.isVasoDosificador();
                                            //se los volvemos a poner con set en el indice i
                                            Jarabes jnew = new Jarabes(n, l, g, cB, c, pP, fF, fC, m, vD);
                                            medicamentos.set(i, jnew);
                                            break;
                                        }
                                        //cuenta las de la clase Pastillas
                                        contadorj2++;
                                    }

                                }

              
                                
                                  JOptionPane.showMessageDialog(null, "Cambios realizados con EXITO", 
                                        "MODIFICAR EL PRECIO A UNA JARABE", JOptionPane.INFORMATION_MESSAGE);
                            
                            } else {
                               
                                JOptionPane.showMessageDialog(null, "No se realizaron los cambios", 
                                        "MODIFICAR EL PRECIO A UNA JARABE", JOptionPane.INFORMATION_MESSAGE);
                            
                                
                            }

                            break;

                        case "d":
                            tipoM = "TODOS LOS JARABES";

                            System.out.println("======MODIFICAR EL PRECIO A " + tipoM + "=====");
                            System.out.println("Ingrese el % de aumento al COSTO DEL MEDICAMENTO: ");
                            porcentajeC = Float.parseFloat(leer.nextLine().trim());
                            System.out.println("Ingrese el % de aumento al PRECIO AL PUBLICO: ");
                            porcentajePP = Float.parseFloat(leer.nextLine().trim());

                            System.out.println("\n¿Desea realizar los cambios? (s/n) ");
                            confirmar3 = leer.nextLine().trim();
                            if (confirmar3.equals("s")) {
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    //este if detecta que son parte de la clase Jarabes
                                    if (medicamentos.get(i) instanceof Jarabes) {

                                        medicamentos.get(i).aumento(porcentajePP, porcentajeC);

                                    }
                                }
                                   JOptionPane.showMessageDialog(null, "Cambios realizados con EXITO", 
                                        "MODIFICAR EL PRECIO A TODOS LOS JARABES", JOptionPane.INFORMATION_MESSAGE);
                            
                             
                            } else {
                                JOptionPane.showMessageDialog(null, "No se realizaron los cambios", 
                                        "MODIFICAR EL PRECIO A TODOS LOS JARABES", JOptionPane.INFORMATION_MESSAGE);
                            
                               
                            }
                            break;

                        case "e":
                            tipoM = "UNA POMADA";

                            System.out.println("======MODIFICAR EL PRECIO A " + tipoM + "=====");
                            System.out.println("Ingrese el indice a modicar: ");
                            indice3 = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("Ingrese el nuevo COSTO DEL MEDICAMENTO: ");
                            costoM = Float.parseFloat(leer.nextLine().trim());
                            System.out.println("Ingrese el nuevo PRECIO AL PUBLICO: ");
                            precioP = Float.parseFloat(leer.nextLine().trim());

                            System.out.println("\n¿Desea realizar los cambios? (s/n) ");
                            confirmar3 = leer.nextLine().trim();
                            if (confirmar3.equals("s")) {

                                int contadorpom2 = 0;
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    //se busca con el indice general i
                                    if (medicamentos.get(i) instanceof Pomadas) {
                                        //comparamos si coincide 
                                        if (contadorpom2 == indice3) {
                                            //obtenemos el indice en el arreglo
                                            Medicamentos mmodify = medicamentos.get(i);
                                            //lo parseamos al arreglo de la clase a modificar
                                            Pomadas pommodify = (Pomadas) mmodify;
                                            //obtenemos sus parametros
                                            String n = pommodify.getNombre();
                                            String l = pommodify.getLaboratorio();
                                            boolean g = pommodify.isGenerico();
                                            int cB = pommodify.getCodigoBarras();
                                            float c = costoM; //modificacion
                                            float pP = precioP; //modificacion
                                            LocalDate fF = pommodify.getFechaFabricacion();
                                            LocalDate fC = pommodify.getFechaCaducidad();
                                            float gr = pommodify.getGramos();

                                            //se los volvemos a poner con set en el indice i
                                            Pomadas pomnew = new Pomadas(n, l, g, cB, c, pP, fF, fC, gr);
                                            medicamentos.set(i, pomnew);
                                            break;
                                        }
                                        //cuenta las de la clase Pastillas
                                        contadorpom2++;
                                    }

                                }
                                
                                
                                 JOptionPane.showMessageDialog(null, "Cambios realizados con EXITO", 
                                        "MODIFICAR EL PRECIO A UNA POMADA", JOptionPane.INFORMATION_MESSAGE);
                            
                               
                            } else {
                                 JOptionPane.showMessageDialog(null, "No se realizaron los cambios", 
                                        "MODIFICAR EL PRECIO A UNA POMADA", JOptionPane.INFORMATION_MESSAGE);
                          
                            }

                            break;

                        case "f":
                            tipoM = "TODAS LAS POMADAS";

                            System.out.println("======MODIFICAR EL PRECIO A " + tipoM + "=====");
                            System.out.println("Ingrese el % de aumento al COSTO DEL MEDICAMENTO: ");
                            porcentajeC = Float.parseFloat(leer.nextLine().trim());
                            System.out.println("Ingrese el % de aumento al PRECIO AL PUBLICO: ");
                            porcentajePP = Float.parseFloat(leer.nextLine().trim());

                            System.out.println("\n¿Desea realizar los cambios? (s/n) ");
                            confirmar3 = leer.nextLine().trim();
                            if (confirmar3.equals("s")) {
                                for (int i = 0; i < medicamentos.size(); i++) {
                                    //este if detecta que son parte de la clase Pomadas
                                    if (medicamentos.get(i) instanceof Pomadas) {

                                        medicamentos.get(i).aumento(porcentajePP, porcentajeC);

                                    }
                                }

                               
                                
                                JOptionPane.showMessageDialog(null, "Cambios realizados con EXITO", 
                                        "MODIFICAR EL PRECIO A TODAS LAS POMADA", JOptionPane.INFORMATION_MESSAGE);
                          
                            } else {
                               
                                JOptionPane.showMessageDialog(null, "No se realizaron los cambios", 
                                        "MODIFICAR EL PRECIO A TODAS LAS POMADA", JOptionPane.INFORMATION_MESSAGE);
                          
                            }

                            break;
                    }

                    break;

                case 4:

                    System.out.println("\n4.Imprimir Medicamento de Patente.");
                    System.out.println("a) Imprimir la lista de todas las pastillas con precio (formato compacto).");
                    System.out.println("b) Imprimir la lista de todos los jarabes con precio (formato compacto).");
                    System.out.println("c) Imprimir la lista de todas las pomadas con precio (formato compacto).");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();

                    switch (op2) {
                        case "a":
                            //tipoM = "PASTILLAS";
                            //System.out.println("======" + tipoM + " DE PATENTE=======");

                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verifica si son de la clase pastillas
                                if (medicamentos.get(i) instanceof Pastillas) {
                                    if (medicamentos.get(i).patente() == true) {
                                        JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "PASTILLAS DE PATENTE", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                            }

                            break;
                        case "b":
                            //tipoM = "JARABES";
                            //System.out.println("======" + tipoM + " DE PATENTE=======");
                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verifica si son de la clase jarabes
                                if (medicamentos.get(i) instanceof Jarabes) {
                                    if (medicamentos.get(i).patente() == true) {
                                        JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "JARABES DE PATENTE", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                            }
                            break;

                        case "c":
                           // tipoM = "POMADAS";
                            //System.out.println("======" + tipoM + " DE PATENTE=======");
                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verifica si son de la clase pomadas
                                if (medicamentos.get(i) instanceof Pomadas) {
                                    if (medicamentos.get(i).patente() == true) {
                                        JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "POMADAS DE PATENTE", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                            }

                            break;

                    }
                    break;

                case 5:
                    System.out.println("\n5. Imprimir Medicamento Genérico. ");
                    System.out.println("a) Imprimir la lista de todas las pastillas con precio (formato compacto).");
                    System.out.println("b) Imprimir la lista de todos los jarabes con precio (formato compacto).");
                    System.out.println("c) Imprimir la lista de todas las pomadas con precio (formato compacto).");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();
                    int ifhave = 0;
                    switch (op2) {
                        case "a":
                           // tipoM = "PASTILLAS";
                            //System.out.println("======" + tipoM + " GENERICAS=======");
                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verifica si son de la clase pastillas
                                if (medicamentos.get(i) instanceof Pastillas) {
                                    if (medicamentos.get(i).Cgenerico() == true) {
                                        JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "PASTILLAS GENERICAS", JOptionPane.INFORMATION_MESSAGE);
                                          ifhave ++;  
                                    }
                                }
                            }
                            
                              if(ifhave == 0){
                                JOptionPane.showMessageDialog(null,"NO hay registros de PASTILLAS","PASTILLAS GENERICAS",JOptionPane.INFORMATION_MESSAGE);
                            }
                            break;
                        case "b":
                           // tipoM = "JARABES";
                           // System.out.println("======" + tipoM + " GENERICOS=======");
                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verifica si son de la clase jarabes
                                if (medicamentos.get(i) instanceof Jarabes) {
                                    if (medicamentos.get(i).Cgenerico() == true) {
                                        JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "JARABES GENERICOS", JOptionPane.INFORMATION_MESSAGE);
                                         ifhave ++;     
                                    }
                                }
                            }
                            
                            if(ifhave == 0){
                                JOptionPane.showMessageDialog(null,"NO hay registros de Jarabes","JARABES GENERICOS",JOptionPane.INFORMATION_MESSAGE);
                            }
                            break;

                        case "c":
                          //  tipoM = "POMADAS";
                           // System.out.println("======" + tipoM + " GENERICAS=======");
                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verifica si son de la clase pomadas
                                if (medicamentos.get(i) instanceof Pomadas) {
                                    if (medicamentos.get(i).Cgenerico() == true) {
                                        JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "POMADAS GENERICAS", JOptionPane.INFORMATION_MESSAGE);
                                    ifhave ++;  
                                    }
                                }
                            }
                            
                              if(ifhave == 0){
                                JOptionPane.showMessageDialog(null,"NO hay registros de Pomadas","POMADAS GENERICAS",JOptionPane.INFORMATION_MESSAGE);
                            }
                            break;

                    }

                    break;

                case 6:
                    //TOTAL DE MEDICAMENTOS CADA UNO
                    int Tpastillas = 0,
                     Tjarabes = 0,
                     Tpomadas = 0;
                    //TOTAL DE PRECIOS PUBLICO/COSTOS CADA UNO
                    float TPPpastillas = 0,
                     TCpastillas = 0;
                    float TPPjarabes = 0,
                     TCjarabes = 0;
                    float TPPpomadas = 0,
                     TCpomadas = 0;
                    //TOTAL DE MEDICAMENTOS/COSTOS/PRECIOS PUBLICO
                    int totalM = 0;
                    float totalC = 0,
                     totalPP = 0;
                    System.out.println("\n6.Imprimir Resumen ");
                    System.out.println("a)  Imprimir Resumen de medicamentos de Patente (número de pastillas y suma\n"
                            + "de precios; número de jarabes y suma de precios; y numero de pomadas con\n"
                            + "suma de precios). Además, suma total de Medicamentos, Costos y Precios");
                    System.out.println("b) Imprimir Resumen de medicamentos Genéricos (número de pastillas y suma\n"
                            + "de precios; número de jarabes y suma de precios; y numero de pomadas con\n"
                            + "suma de precios). Además, suma total de Medicamentos, Costos y Precios.");

                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();
                    switch (op2) {

                        case "a":
                           // System.out.println("=====RESUMEN DE MEDICAMENTOS DE PATENTE=======");
                           

                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verify if it's patente
                                if (medicamentos.get(i).patente() == true) {

                                    //verify it's from class Pastillas
                                    if (medicamentos.get(i) instanceof Pastillas) {
                                        float ppublic, cost;
                                        ppublic = medicamentos.get(i).getPrecioPublico();
                                        cost = medicamentos.get(i).getCosto();
                                        TPPpastillas += ppublic;
                                        TCpastillas += cost;
                                        Tpastillas++;
                                    }
                                    //vefiry it's from class Jarabes
                                    if (medicamentos.get(i) instanceof Jarabes) {
                                        float ppublic, cost;
                                        ppublic = medicamentos.get(i).getPrecioPublico();
                                        cost = medicamentos.get(i).getCosto();
                                        TPPjarabes += ppublic;
                                        TCjarabes += cost;
                                        Tjarabes++;
                                    }
                                    //verify it's from class pomadas
                                    if (medicamentos.get(i) instanceof Pomadas) {
                                        float ppublic, cost;
                                        ppublic = medicamentos.get(i).getPrecioPublico();
                                        cost = medicamentos.get(i).getCosto();
                                        TPPpomadas += ppublic;
                                        TCpomadas += cost;
                                        Tpomadas++;
                                    }
                                }
                            }

                            totalM = Tpastillas + Tpomadas + Tjarabes;
                            totalC = TCpastillas + TCpomadas + TCjarabes;
                            totalPP = TPPpastillas + TPPpomadas + TPPjarabes;

                            //mandamos a imprimir linea por linea
                            JOptionPane.showMessageDialog(null, "\nNumero total de PASTILLAS: " + Tpastillas
                                    + "\nSuma de costos: " + TCpastillas
                                    + "\nSuma de precios publico: " + TPPpastillas
                                    + "\n\nNumero total de JARABES: " + Tjarabes
                                    + "\nSuma de costos: " + TCjarabes
                                    + "\nSuma de precios publico: " + TPPjarabes
                                    + "\n\nNumero total de POMADAS: " + Tpomadas
                                    + "\nSuma de costos: " + TCpomadas
                                    + "\nSuma de precios publico: " + TPPpomadas
                                    + "\n\nNumero total de MEDICAMENTOS: " + totalM
                                    + "\nSuma total de costos: " + totalC
                                    + "\nSuma total de precios publico: " + totalPP, "RESUMEN DE MEDICAMENTOS DE PATENTE", JOptionPane.INFORMATION_MESSAGE);
                            break;

                        case "b":
                            //System.out.println("=====RESUMEN DE MEDICAMENTOS GENERICOS=======");

                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verify if it's generico
                                if (medicamentos.get(i).Cgenerico() == true) {
                                    //verify if it's from class Pastillas
                                    if (medicamentos.get(i) instanceof Pastillas) {
                                        float ppublic, cost;
                                        ppublic = medicamentos.get(i).getPrecioPublico();
                                        cost = medicamentos.get(i).getCosto();
                                        TPPpastillas += ppublic;
                                        TCpastillas += cost;
                                        Tpastillas++;
                                    }
                                    //verify if it's from class Jarabes
                                    if (medicamentos.get(i) instanceof Jarabes) {
                                        float ppublic, cost;
                                        ppublic = medicamentos.get(i).getPrecioPublico();
                                        cost = medicamentos.get(i).getCosto();
                                        TPPjarabes += ppublic;
                                        TCjarabes += cost;
                                        Tjarabes++;
                                    }
                                    //verify if it's from class Pomadas
                                    if (medicamentos.get(i) instanceof Pomadas) {
                                        float ppublic, cost;
                                        ppublic = medicamentos.get(i).getPrecioPublico();
                                        cost = medicamentos.get(i).getCosto();
                                        TPPpomadas += ppublic;
                                        TCpomadas += cost;
                                        Tpomadas++;
                                    }
                                }

                            }

                            //pomadas
                            totalM = Tpastillas + Tpomadas + Tjarabes;
                            totalC = TCpastillas + TCpomadas + TCjarabes;
                            totalPP = TPPpastillas + TPPpomadas + TPPjarabes;

                            //mandamos a imprimir linea por linea
                            JOptionPane.showMessageDialog(null, "\nNumero total de PASTILLAS: " + Tpastillas
                                    + "\nSuma de costos: " + TCpastillas
                                    + "\nSuma de precios publico: " + TPPpastillas
                                    + "\n\nNumero total de JARABES: " + Tjarabes
                                    + "\nSuma de costos: " + TCjarabes
                                    + "\nSuma de precios publico: " + TPPjarabes
                                    + "\n\nNumero total de POMADAS: " + Tpomadas
                                    + "\nSuma de costos: " + TCpomadas
                                    + "\nSuma de precios publico: " + TPPpomadas
                                    + "\n\nNumero total de MEDICAMENTOS: " + totalM
                                    + "\nSuma total de costos: " + totalC
                                    + "\nSuma total de precios publico: " + totalPP, "RESUMEN DE MEDICAMENTOS GENERICOS", JOptionPane.INFORMATION_MESSAGE);

                            break;

                    }

                    break;

                case 7:
                    System.out.println("\n7. Buscar  ");
                    System.out.println("a) Buscar un producto por nombre e imprimirlos todos, toda su información\n"
                            + "(formato amplio).");
                    System.out.println("b) Buscar un producto por código de barras e imprimirlos todos, toda su\n"
                            + "información (formato amplio).");
                    System.out.println("c)Buscar todos los medicamentos de un año en específico (formato compacto).");
                    System.out.println("d) Buscar todos los medicamentos caducados e imprimirlos (formato\n"
                            + "compacto).");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();

                    switch (op2) {
                        case "a":
                            String searchNombre;
                            System.out.println("=====BUSQUEDA POR NOMBRE====");
                            System.out.println("Ingrese el NOMBRE del medicamento a buscar: ");
                            searchNombre = leer.nextLine().trim().toUpperCase();
                            System.out.println("");
                            //pastillas
                            for (int i = 0; i < medicamentos.size(); i++) //method compararNombre in all classes
                            {
                                if (medicamentos.get(i).compararNombre(searchNombre) == true) {

                                    //variables in class Pastillas
                                    if (medicamentos.get(i) instanceof Pastillas) {
                                        //obtenemos el indice en el arreglo
                                        Medicamentos mprint = medicamentos.get(i);
                                        //lo parseamos al arreglo de la clase a modificar
                                        Pastillas pprint = (Pastillas) mprint;

                                        JOptionPane.showMessageDialog(null,
                                                "\nNombre: " + medicamentos.get(i).getNombre()
                                                + "\nLaboratorio: " + medicamentos.get(i).getLaboratorio()
                                                + "\nGenerico: " + medicamentos.get(i).isGenerico()
                                                + "\nCodigo de barras: " + medicamentos.get(i).getCodigoBarras()
                                                + "\nCosto del medicamento: " + medicamentos.get(i).getCosto()
                                                + "\nPrecio al publico: " + medicamentos.get(i).getPrecioPublico()
                                                + "\nFecha de fabricacion: " + medicamentos.get(i).getFechaFabricacion()
                                                + "\nFecha de caducidad: " + medicamentos.get(i).getFechaCaducidad()
                                                + "\nNumero de tabletas: " + pprint.getNumTabletas()
                                                + "\nNumero de miligramos: " + pprint.getMiligramos(),
                                                "BUSQUEDA POR NOMBRE", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                    //variables in class Jarabes
                                    if (medicamentos.get(i) instanceof Jarabes) {
                                        //obtenemos el indice en el arreglo
                                        Medicamentos mprint = medicamentos.get(i);
                                        //lo parseamos al arreglo de la clase a modificar
                                        Jarabes jprint = (Jarabes) mprint;

                                        JOptionPane.showMessageDialog(null,
                                                "\nNombre: " + medicamentos.get(i).getNombre()
                                                + "\nLaboratorio: " + medicamentos.get(i).getLaboratorio()
                                                + "\nGenerico: " + medicamentos.get(i).isGenerico()
                                                + "\nCodigo de barras: " + medicamentos.get(i).getCodigoBarras()
                                                + "\nCosto del medicamento: " + medicamentos.get(i).getCosto()
                                                + "\nPrecio al publico: " + medicamentos.get(i).getPrecioPublico()
                                                + "\nFecha de fabricacion: " + medicamentos.get(i).getFechaFabricacion()
                                                + "\nFecha de caducidad: " + medicamentos.get(i).getFechaCaducidad()
                                                + "\nNumero de mililitros: " + jprint.getMililitros()
                                                + "\nVaso dosificador: " + jprint.isVasoDosificador(),
                                                "BUSQUEDA POR NOMBRE", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                    //variables in class Pomadas
                                    if (medicamentos.get(i) instanceof Pomadas) {
                                        //obtenemos el indice en el arreglo
                                        Medicamentos mprint = medicamentos.get(i);
                                        //lo parseamos al arreglo de la clase a modificar
                                        Pomadas pomprint = (Pomadas) mprint;

                                        JOptionPane.showMessageDialog(null,
                                                "\nNombre: " + medicamentos.get(i).getNombre()
                                                + "\nLaboratorio: " + medicamentos.get(i).getLaboratorio()
                                                + "\nGenerico: " + medicamentos.get(i).isGenerico()
                                                + "\nCodigo de barras: " + medicamentos.get(i).getCodigoBarras()
                                                + "\nCosto del medicamento: " + medicamentos.get(i).getCosto()
                                                + "\nPrecio al publico: " + medicamentos.get(i).getPrecioPublico()
                                                + "\nFecha de fabricacion: " + medicamentos.get(i).getFechaFabricacion()
                                                + "\nFecha de caducidad: " + medicamentos.get(i).getFechaCaducidad()
                                                + "\nNumero de gramos: " + pomprint.getGramos(),
                                                "BUSQUEDA POR NOMBRE", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                }
                            }

                            break;

                        case "b":

                            int cbarras;
                            System.out.println("=====BUSQUEDA POR CODIGO DE BARRAS====");
                            System.out.println("Ingrese el CODIGO  DE BARRAS del medicamento a buscar: ");
                            cbarras = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("");
                            //pastillas
                            for (int i = 0; i < medicamentos.size(); i++) {
                                if (medicamentos.get(i).compararCodigoBarras(cbarras) == true) {

                                    //method compararNombre in all classes
                                    //variables in class Pastillas
                                    if (medicamentos.get(i) instanceof Pastillas) {
                                        //obtenemos el indice en el arreglo
                                        Medicamentos mprint = medicamentos.get(i);
                                        //lo parseamos al arreglo de la clase a modificar
                                        Pastillas pprint = (Pastillas) mprint;

                                        JOptionPane.showMessageDialog(null,
                                                "\nNombre: " + medicamentos.get(i).getNombre()
                                                + "\nLaboratorio: " + medicamentos.get(i).getLaboratorio()
                                                + "\nGenerico: " + medicamentos.get(i).isGenerico()
                                                + "\nCodigo de barras: " + medicamentos.get(i).getCodigoBarras()
                                                + "\nCosto del medicamento: " + medicamentos.get(i).getCosto()
                                                + "\nPrecio al publico: " + medicamentos.get(i).getPrecioPublico()
                                                + "\nFecha de fabricacion: " + medicamentos.get(i).getFechaFabricacion()
                                                + "\nFecha de caducidad: " + medicamentos.get(i).getFechaCaducidad()
                                                + "\nNumero de tabletas: " + pprint.getNumTabletas()
                                                + "\nNumero de miligramos: " + pprint.getMiligramos(),
                                                "BUSQUEDA POR CODIGO DE BARRAS", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                    //variables in class Jarabes
                                    if (medicamentos.get(i) instanceof Jarabes) {
                                        //obtenemos el indice en el arreglo
                                        Medicamentos mprint = medicamentos.get(i);
                                        //lo parseamos al arreglo de la clase a modificar
                                        Jarabes jprint = (Jarabes) mprint;

                                        JOptionPane.showMessageDialog(null,
                                                "\nNombre: " + medicamentos.get(i).getNombre()
                                                + "\nLaboratorio: " + medicamentos.get(i).getLaboratorio()
                                                + "\nGenerico: " + medicamentos.get(i).isGenerico()
                                                + "\nCodigo de barras: " + medicamentos.get(i).getCodigoBarras()
                                                + "\nCosto del medicamento: " + medicamentos.get(i).getCosto()
                                                + "\nPrecio al publico: " + medicamentos.get(i).getPrecioPublico()
                                                + "\nFecha de fabricacion: " + medicamentos.get(i).getFechaFabricacion()
                                                + "\nFecha de caducidad: " + medicamentos.get(i).getFechaCaducidad()
                                                + "\nNumero de mililitros: " + jprint.getMililitros()
                                                + "\nVaso dosificador: " + jprint.isVasoDosificador(),
                                                "BUSQUEDA POR CODIGO DE BARRAS", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                    //variables in class Pomadas
                                    if (medicamentos.get(i) instanceof Pomadas) {
                                        //obtenemos el indice en el arreglo
                                        Medicamentos mprint = medicamentos.get(i);
                                        //lo parseamos al arreglo de la clase a modificar
                                        Pomadas pomprint = (Pomadas) mprint;

                                        JOptionPane.showMessageDialog(null,
                                                "\nNombre: " + medicamentos.get(i).getNombre()
                                                + "\nLaboratorio: " + medicamentos.get(i).getLaboratorio()
                                                + "\nGenerico: " + medicamentos.get(i).isGenerico()
                                                + "\nCodigo de barras: " + medicamentos.get(i).getCodigoBarras()
                                                + "\nCosto del medicamento: " + medicamentos.get(i).getCosto()
                                                + "\nPrecio al publico: " + medicamentos.get(i).getPrecioPublico()
                                                + "\nFecha de fabricacion: " + medicamentos.get(i).getFechaFabricacion()
                                                + "\nFecha de caducidad: " + medicamentos.get(i).getFechaCaducidad()
                                                + "\nNumero de gramos: " + pomprint.getGramos(),
                                                "BUSQUEDA POR CODIGO DE BARRAS", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                }

                            }

                            break;

                        case "c":
                            int year;
                            System.out.println("=====BUSQUEDA POR AÑO ESPECIFICO====");
                            System.out.println("Ingrese el AÑO ESPECIFICO (yyyy) del medicamento a buscar: ");
                            year = Integer.parseInt(leer.nextLine().trim());
                            System.out.println("");

                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verify in all objects of medicamentos class

                                if (medicamentos.get(i).getFechaFabricacion().getYear() == year) {

                                    JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "BUSQUEDA POR AÑO ESPECIFICO", JOptionPane.INFORMATION_MESSAGE);
                                
                                }

                            }

                            break;

                        case "d":
                            LocalDate fechaUsuario = LocalDate.now();
                            System.out.println("=====BUSQUEDA POR MEDICAMENTOS CADUCADOS====");
                            System.out.println("");

                            for (int i = 0; i < medicamentos.size(); i++) {
                                //verify in all classes
                                if (medicamentos.get(i).getFechaCaducidad().isBefore(fechaUsuario)) {
JOptionPane.showMessageDialog(null, medicamentos.get(i).toString(), "BUSQUEDA DE MEDICAMENTOS CADUCADOS", JOptionPane.INFORMATION_MESSAGE);
                                
                                }
                            }

                            break;
                    }

                    break;

                case 8:
                    int op3;

                    System.out.println("\n8. Ordenar por método de la Burbuja e Imprimir.");
                    System.out.println("a) Pastillas.");
                    System.out.println("b) Jarabes.");
                    System.out.println("c) Pomadas");
                    System.out.print("\nSeleccione una opcion: ");
                    op2 = leer.nextLine().trim();

                         ArrayList<Medicamentos> cMedicamentos = new ArrayList();
                    switch (op2) {
                        case "a":
                            System.out.println("===ORDENAR PASTILLAS==");
                            System.out.println("1.Por nombre");
                            System.out.println("2.Por Precio");
                            op3 = Integer.parseInt(leer.nextLine().trim());

                            //Crear Copia
                            for (int i = 0; i < medicamentos.size(); i++) {
                                if (medicamentos.get(i) instanceof Pastillas) {
                                    cMedicamentos.add( medicamentos.get(i));
                                }
                            }

                            switch (op3) {
                                case 1:
                                    //System.out.println("=====ORDENAR POR NOMBRE=====");

                                    cMedicamentos.sort(Comparator.comparing(Medicamentos::getNombre));

                                    cMedicamentos.forEach(medicamento -> JOptionPane.showMessageDialog(null, medicamento.toString(), "ORDENAR PASTILLAS POR NOMBRE", JOptionPane.INFORMATION_MESSAGE));
                                    break;
                                case 2:
                                    //System.out.println("====ORDENAR POR PRECIO====");

                                    //Ordenamiento Burbuja : No modifica registros originales
                                    for (int i = 0; i < cMedicamentos.size(); i++) { //Bucle externo
                                        for (int j = 0; j < cMedicamentos.size() - i - 1; j++) { //Bucle interno

                                            if ((cMedicamentos.get(j).getPrecioPublico()) > (cMedicamentos.get(j + 1).getPrecioPublico())) {
                                                //intercambio de objetos
                                                Medicamentos temp = cMedicamentos.get(j);
                                                cMedicamentos.set(j, cMedicamentos.get(j + 1));
                                                cMedicamentos.set(j + 1, temp);

                                            }

                                        }

                                    }
                                    //imprimir
                                    cMedicamentos.forEach(medicamento -> JOptionPane.showMessageDialog(null, medicamento.toString(), "ORDENAR PASTILLAS POR PRECIO", JOptionPane.INFORMATION_MESSAGE));
                                    break;
                            }
                            break;
                        case "b":
                            System.out.println("===ORDENAR JARABES==");
                            System.out.println("1.Por nombre");
                            System.out.println("2.Por Precio");
                            op3 = Integer.parseInt(leer.nextLine().trim());

                            //Crear Copia
                            for (int i = 0; i < medicamentos.size(); i++) {
                                if (medicamentos.get(i) instanceof Jarabes) {
                                    cMedicamentos.add( medicamentos.get(i));
                                }
                            }

                            switch (op3) {
                                case 1:
                                    //System.out.println("=====ORDENAR POR NOMBRE=====");
                                    cMedicamentos.sort(Comparator.comparing(Medicamentos::getNombre));

                                    cMedicamentos.forEach(medicamento -> JOptionPane.showMessageDialog(null, medicamento.toString(), "ORDENAR JARABES POR NOMBRE", JOptionPane.INFORMATION_MESSAGE));

                                    break;
                                case 2:
                                   // System.out.println("====ORDENAR POR PRECIO====");

                                    //Ordenamiento Burbuja : No modifica registros originales
                                    for (int i = 0; i < cMedicamentos.size(); i++) { //Bucle externo
                                        for (int j = 0; j < cMedicamentos.size() - i - 1; j++) { //Bucle interno

                                            if ((cMedicamentos.get(j).getPrecioPublico()) > (cMedicamentos.get(j + 1).getPrecioPublico())) {
                                                //intercambio de objetos
                                                Medicamentos temp = cMedicamentos.get(j);
                                                cMedicamentos.set(j, cMedicamentos.get(j + 1));
                                                cMedicamentos.set(j + 1, temp);

                                            }

                                        }

                                    }
                                    //imprimir
                                    cMedicamentos.forEach(medicamento -> JOptionPane.showMessageDialog(null, medicamento.toString(), "ORDENAR JARABES POR PRECIO", JOptionPane.INFORMATION_MESSAGE));

                                    break;
                            }
                            break;
                        case "c":
                            System.out.println("===ORDENAR POMADAS===");
                            System.out.println("1.Por nombre");
                            System.out.println("2.Por Precio");
                            op3 = Integer.parseInt(leer.nextLine().trim());

                            //Crear Copia
                            for (int i = 0; i < medicamentos.size(); i++) {
                                if (medicamentos.get(i) instanceof Pomadas) {
                                    cMedicamentos.add( medicamentos.get(i));
                                }
                            }

                            switch (op3) {
                                case 1:
                                    //System.out.println("=====ORDENAR POR NOMBRE=====");
                                    cMedicamentos.sort(Comparator.comparing(Medicamentos::getNombre));

                                    cMedicamentos.forEach(medicamento -> JOptionPane.showMessageDialog(null, medicamento.toString(), "ORDENAR POMADAS POR NOMBRE", JOptionPane.INFORMATION_MESSAGE));

                                    break;
                                case 2:
                                    //System.out.println("====ORDENAR POR PRECIO====");
                                    //Ordenamiento Burbuja : No modifica registros originales
                                    for (int i = 0; i < cMedicamentos.size(); i++) { //Bucle externo
                                        for (int j = 0; j < cMedicamentos.size() - i - 1; j++) { //Bucle interno

                                            if ((cMedicamentos.get(j).getPrecioPublico()) > (cMedicamentos.get(j + 1).getPrecioPublico())) {
                                                //intercambio de objetos
                                                Medicamentos temp = cMedicamentos.get(j);
                                                cMedicamentos.set(j, cMedicamentos.get(j + 1));
                                                cMedicamentos.set(j + 1, temp);

                                            }

                                        }

                                    }
                                    //imprimir
                                    cMedicamentos.forEach(medicamento -> JOptionPane.showMessageDialog(null, medicamento.toString(), "ORDENAR POMADAS POR PRECIO", JOptionPane.INFORMATION_MESSAGE));

                                    break;
                            }
                    }

                    break;

                case 9:
                    System.out.println("\n¿Desea salir del programa?: (s/n)");
                    confirmexit = leer.nextLine().trim();
                    if (confirmexit.equals("s")) {
                        exit = true;
                    } else {
                        exit = false;
                    }

                    break;

                default:

                    break;
            }

        } while (exit == false);
    }
}
