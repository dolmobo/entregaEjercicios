/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.t3_ad5;

/**
 *
 * @author david
 */
import java.util.List;

public class AlumnoService {

    private final AlumnoDAO_Olmo dao = new AlumnoDAO_Olmo();
    private final AlumnoFileRepository fileRepo = new AlumnoFileRepository();

    public void agregarAlumno(String nombre, int edad) throws Exception {
        dao.insertar(nombre, edad);
        
        System.out.println("Servicio: Solicitud de inserción enviada al DAO.");
    }

    public void mostrarAlumnos() throws Exception {
        List<String> lista = dao.listar();
        
        System.out.println("--- Listado desde el Servicio ---");
        for (String alumno : lista) {
            System.out.println(alumno);
        }
    }
}