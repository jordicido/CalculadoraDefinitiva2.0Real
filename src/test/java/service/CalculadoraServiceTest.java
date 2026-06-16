package service;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {
    CalculadoraService calculadora;

    @BeforeEach
    void configurarEntorno() {
        calculadora = new CalculadoraService();
    }

    @Test
    void sumarDosNumerosPositivos() {
        // Act
        double resultado = calculadora.sumar(2, 3);
        double resultado2 = calculadora.sumar(3, 3);

        // Assert
        assertEquals(5, resultado);
        assertEquals(6, resultado2);
        assertEquals(2, calculadora.obtenerHistorial().size());
        assertEquals("Suma", calculadora.obtenerHistorial().get(0).getTipo());
    }

    @Test
    void restarDosNumerosPositivos() {
        double resultado = calculadora.restar(6,3);

        assertEquals(3, resultado);
    }
}