/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author maria.francopernas
 */
public class CirculoTest {
    
    public CirculoTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of calcularArea method, of class Circulo.
     */
    @Test
    public void testCalcularArea() {
        Circulo instance = new Circulo(1);
        double expResult = Math.PI * 1 * 1;
        double result = instance.calcularArea();

        assertEquals(expResult, result, 0.0);
    }

    /**
     * Test of calcularPerimetro method, of class Circulo.
     */
    @Test
    public void testCalcularPerimetro() {
      Circulo instance = new Circulo(2);
      double expResult = 2 * Math.PI * 2;
      double result = instance.calcularPerimetro();
        assertEquals(expResult, result, 0.01);

    }

    /**
     * Test of getRadio method, of class Circulo.
     */
    @Test
    public void testGetRadio() {
        Circulo instance = new Circulo();
        double expResult = 0.0;
         double result = instance.getRadio();
        assertEquals(expResult, result, 0);
    }

    /**
     * Test of setRadio method, of class Circulo.
     */
    @Test
    public void testSetRadio() {
       Circulo instance = new Circulo();
         instance.setRadio(5);
        double result = instance.getRadio();
        assertEquals(5, result, 0);
    }

    /**
     * Test of mostrarNombre method, of class Circulo.
     */
    @Test
    public void testMostrarNombre() {
    /* Mirara esto*/
    
    }
    /**
     * Test of mostrarRadio method, of class Circulo.
     */
    @Test
    public void testMostrarRadio() {
        System.out.println("mostrarRadio");
        Circulo circulito = new Circulo(4);
         double expResult = 4;
         double result = Circulo.mostrarRadio(circulito);

        assertEquals(expResult, result, 0);
    }
   
}
