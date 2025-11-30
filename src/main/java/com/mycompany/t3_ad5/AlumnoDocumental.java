/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.t3_ad5;

/**
 *
 * @author olmo
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AlumnoDocumental {

    private final String jsonFile = "alumnos.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void guardar(List<Map<String, Object>> alumnos) throws IOException {
        try (Writer w = new FileWriter(jsonFile)) {
            gson.toJson(alumnos, w);
        }
        System.out.println("Datos guardados correctamente en " + jsonFile);
    }

    public List<Map<String, Object>> leer() throws IOException {
        try (Reader r = new FileReader(jsonFile)) {
            return gson.fromJson(r, List.class);
        }
    }

    public static void main(String[] args) {
        try {
            AlumnoDocumental app = new AlumnoDocumental();

            List<Map<String, Object>> listaAlumnos = new ArrayList<>();
            
            listaAlumnos.add(Map.of("nombre", "David", "edad", 21, "curso", "2DAM"));
            listaAlumnos.add(Map.of("nombre", "Alejandro", "edad", 18, "curso", "2DAM"));
            listaAlumnos.add(Map.of("nombre", "Hamza", "edad", 20, "asignaturas", List.of("Prog", "BD")));

            System.out.println("Guardando alumnos...");
            app.guardar(listaAlumnos);

            System.out.println("\nLeyendo alumnos del fichero JSON:");
            List<Map<String, Object>> alumnosLeidos = app.leer();
            
            for (Map<String, Object> alumno : alumnosLeidos) {
                System.out.println(alumno);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}