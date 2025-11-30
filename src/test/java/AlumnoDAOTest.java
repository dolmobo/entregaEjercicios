/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author owens
 */
import com.mycompany.t3_ad5.AlumnoDAO_Olmo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AlumnoDAOTest {

    @Test
    void testInsertarAlumno() {
        AlumnoDAO_Olmo dao = new AlumnoDAO_Olmo(); 

        assertDoesNotThrow(() -> dao.insertar("AlumnoTest", 99));
        
        System.out.println("Prueba finalizada: El alumno se insertó sin errores.");
    }
}