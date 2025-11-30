/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.t3_ad5;

public class T3_AD5 {

    public static void main(String[] args) {
        AlumnoRepository repo = new AlumnoRepository();
        repo.insertar(new Alumno("Antonio", 49));
        repo.listar().forEach(a -> System.out.println(a.getNombre()));
    }
}
