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
public class AlumnoJSONDAO {

    private Connection con;
    
    public AlumnoJSONDAO() throws SQLException {
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/escuela", "root", "");
    }
    
    public void guardarAlumno(String nombre, int edad, String curso) throws SQLException {
        String sql = """
                      INSERT INTO alumno(nombre, edad, info) 
                                 VALUES (?, ?, JSON_OBJECT('curso', ?, 'fecha', NOW()))
                     """;
        
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, edad);
            ps.setString(3, curso);
            ps.executeUpdate();
            
        }
    }
    
    public void mostrarAlumno() throws SQLException {
        try (Statement st = con.createStatement(); ResultSet rs =
                st.executeQuery("SELECT nombre, JSON_EXTRACT(info,'$.curso') AS curso FROM alumno")) {
            
            while (rs.next()) {
                System.out.println(rs.getString("nombre") + " - Curso: " + rs.getString("curso"));
                
            }
        }
    }
}
