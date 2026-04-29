package me.wellikson.calculadora.test;

import me.wellikson.calculadora.core.Calculadora;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraTest {

    @Test
    void deveSomarDoisNumerosCorretamente(){
        Calculadora calc = new Calculadora();
        int resultado = calc.somar(2,3);
        assertEquals(5,resultado);
    }

    @Test
    void deveDividirCorretamente(){
        Calculadora calc = new Calculadora();
        int resultado = calc.dividir(10,2);
        assertEquals(5,resultado);
    }

    @Test
    void deveLancarExcecaoAoDividirPorZero(){
        Calculadora calc = new Calculadora();

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.dividir(10, 0)
        );
        assertEquals("Divisão por zero não permitida",exception.getMessage());
    }
}