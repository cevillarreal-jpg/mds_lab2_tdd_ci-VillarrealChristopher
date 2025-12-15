package com.villarreal.stringcalculatortdd;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StringCalculatorTest {

    @Test
    public void add_cadenaVacia_retornaCero() {
        StringCalculator calculator = new StringCalculator();
        int resultado = calculator.add("");
        assertEquals(0, resultado);
    }
    
    @Test
    public void add_unNumero_retornaElNumero() {
        StringCalculator calculator = new StringCalculator();
        int resultado = calculator.add("1");
        assertEquals(1, resultado);
    }

    @Test
    public void add_dosNumeros_retornaLaSuma() {
        StringCalculator calculator = new StringCalculator();
        int resultado = calculator.add("1,2");
        assertEquals(3, resultado);
    }
    
    @Test
    public void add_variosNumeros_retornaLaSuma() {
        StringCalculator calculator = new StringCalculator();
        int resultado = calculator.add("1,2,3");
        assertEquals(6, resultado);
    }
    
    @Test
public void add_saltoDeLinea_comoSeparador() {
    StringCalculator calculator = new StringCalculator();
    int resultado = calculator.add("1\n2,3");
    assertEquals(6, resultado);
}


    @Test
    public void add_delimitadorPersonalizado() {
        StringCalculator calculator = new StringCalculator();
        int resultado = calculator.add("//;\n1;2");
        assertEquals(3, resultado);
    }
    
    @Test
    public void add_numerosNegativos_lanzaExcepcion() {
        StringCalculator calculator = new StringCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("1,-2,3");
        });
    }

    
}
