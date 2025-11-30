/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.t3_ad5;

/**
 *
 * @author david
 */
public class MainApp {

    public static void main(String[] args) {
        try {
            AlumnoService servicio = new AlumnoService();

            System.out.println("Agregando alumnos desde la App Principal...");
            servicio.agregarAlumno("Alejandro Main", 18);
            servicio.agregarAlumno("Santiago Main", 19);

            servicio.mostrarAlumnos();

        } catch (Exception e) {
            System.out.println("Ocurrió un error en la aplicación:");
            e.printStackTrace();
        }
    }
}