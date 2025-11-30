package com.mycompany.t3_ad5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author olmo
 */
public class AlumnoFileRepository {
    private final String fileName = "alumnos.csv";
    
    public void guardar(List<String> alumnos) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))){
            for (String a : alumnos) {
                bw.write(a);
                bw.newLine();
            }
        }
    }
    
    public List<String> cargar() throws IOException {
        List<String> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader (new FileReader (fileName))) {
            String linea;
            while ((linea = br.readLine()) != null)
                lista.add(linea);
        }
        
        return lista;
    }
    
    public static void main(String[] args) throws IOException {
        AlumnoFileRepository repo = new AlumnoFileRepository();
        repo.guardar(List.of("Alejandro Gomez,19", "Santiago Torregrosa,18", "David Olmo ,21"));
        System.out.println("Datos leidos: " + repo.cargar());
        
    }
    
}
