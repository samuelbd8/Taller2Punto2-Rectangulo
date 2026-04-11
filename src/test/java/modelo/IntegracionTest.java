/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author samue
 */
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import modelo.*;
import controlador.*;

public class IntegracionTest {

    
    @Test
    public void testFlujoCompleto() {

        RectanguloControlador c = new RectanguloControlador();

        
        c.crear(0, 0, 3, 4);

        
        assertEquals(12, c.area(), 0.0001);

        
        c.escalar(2);

       
        assertEquals(48, c.area(), 0.0001);

        
        c.mover(1, 0);

        
        assertTrue(c.contiene(2, 2));
    }

    
    @Test
    public void testCreacionControlador() {

        RectanguloControlador c = new RectanguloControlador();

        c.crear(1, 1, 5, 5);

        assertEquals(16, c.area(), 0.0001);
    }
}

