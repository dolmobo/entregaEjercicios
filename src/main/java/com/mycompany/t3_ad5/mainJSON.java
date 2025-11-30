/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.t3_ad5;

import java.sql.*;

/**
 *
 * @author alumno
 */
public class mainJSON {

    public static void main(String[] args) {
        try {
            AlumnoJSONDAO dao = new AlumnoJSONDAO();

            dao.guardarAlumno("Pepe", 20, "1º DAM");

            System.out.println("Lista de Alumnos");
            dao.mostrarAlumno();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
