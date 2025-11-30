package com.mycompany.t3_ad5;

import java.sql.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author olmo
 */
public class AlumnoDAO_Olmo {
    private final String url = "jdbc:mysql://localhost:3306/escuela";
    private final String user = "root";
    private final String pw = "";
    
    public List<String> listar() throws SQLException {
        List<String> alumnos = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(url,user,pw);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT nombre from alumno")) {
            
            while (rs.next()) {
                alumnos.add(rs.getString("nombre"));
            }
        }
        return alumnos;
    }
    
    public void insertar(String nombre, int edad) throws SQLException {
        String sql = "INSERT INTO alumno (nombre, edad) VALUES (?, ?)";
        try (Connection con = DriverManager.getConnection(url, user, pw); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, nombre);
        ps.setInt(2, edad);
        ps.executeUpdate();
        }
    
    }
    
    public static void main (String[] args) throws SQLException {
        AlumnoDAO_Olmo dao = new AlumnoDAO_Olmo();
        
        dao.insertar("Alejandro", 19);
        dao.insertar("Santiago", 18);
        dao.insertar("David", 18);
        
        List<String> lista = dao.listar();
        
        System.out.println("\nLista de alumnos");
        for (String a : lista) {
            System.out.println("- " + a);
            
        }

        
    }
}
