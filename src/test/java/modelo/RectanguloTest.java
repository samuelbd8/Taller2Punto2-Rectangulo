/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author samue
 */


public class RectanguloTest {

   
    @Test
    public void testArea() {
        Rectangulo r = new Rectangulo(
                new Punto(0, 0),
                new Punto(4, 5)
        );

       
        assertEquals(20, r.area(), 0.0001);
    }

   
    @Test
    public void testAreaConSignos() {
        Rectangulo r = new Rectangulo(
                new Punto(4, 5),
                new Punto(0, 0)
        );

       
        assertEquals(20, r.area(), 0.0001);
    }

    
    @Test
    public void testContieneTrue() {
        Rectangulo r = new Rectangulo(
                new Punto(0, 0),
                new Punto(4, 4)
        );

        Punto p = new Punto(2, 2);

        assertTrue(r.contiene(p));
    }

    
    @Test
    public void testContieneFalse() {
        Rectangulo r = new Rectangulo(
                new Punto(0, 0),
                new Punto(4, 4)
        );

        Punto p = new Punto(10, 10);

        assertFalse(r.contiene(p));
    }

   
    @Test
    public void testEscalar() {
        Rectangulo r = new Rectangulo(
                new Punto(0, 0),
                new Punto(2, 2)
        );

        r.escalar(2);

       
        assertEquals(16, r.area(), 0.0001);
    }

   
    @Test
    public void testMover() {
        Rectangulo r = new Rectangulo(
                new Punto(0, 0),
                new Punto(2, 2)
        );

        r.mover(2, 0); 
        assertTrue(r.contiene(new Punto(3, 1)));
    }
}