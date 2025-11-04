package com.bank;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaServiceTest {

    @Test
    void depositar_normal_sumaSaldo() {
        var cuenta = new CuentaBancariaService(100);
        cuenta.depositar(50);
        assertEquals(150.0, cuenta.obtenerSaldo(), 0.0001);
    }

    @Test
    void depositar_borde_ceroNoCambiaSaldo() {
        var cuenta = new CuentaBancariaService(100);
        cuenta.depositar(0);
        assertEquals(100.0, cuenta.obtenerSaldo(), 0.0001);
    }

    @Test
    void depositar_negativa_lanzaExcepcion() {
        var cuenta = new CuentaBancariaService(100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.depositar(-10));
    }

    @Test
    void retirar_normal_restaSaldo() {
        var cuenta = new CuentaBancariaService(200);
        cuenta.retirar(50);
        assertEquals(150.0, cuenta.obtenerSaldo(), 0.0001);
    }

    @Test
    void retirar_borde_agotaSaldo() {
        var cuenta = new CuentaBancariaService(50);
        cuenta.retirar(50);
        assertEquals(0.0, cuenta.obtenerSaldo(), 0.0001);
    }

    @Test
    void retirar_exceso_lanzaExcepcion() {
        var cuenta = new CuentaBancariaService(40);
        assertThrows(IllegalStateException.class, () -> cuenta.retirar(50));
    }

    @Test
    void transferir_normal_mueveFondos() {
        var origen = new CuentaBancariaService(300);
        var destino = new CuentaBancariaService(100);
        origen.transferir(destino, 100);
        assertAll(
            () -> assertEquals(200.0, origen.obtenerSaldo(), 0.0001),
            () -> assertEquals(200.0, destino.obtenerSaldo(), 0.0001)
        );
    }

    @Test
    void transferir_insuficiente_error() {
        var origen = new CuentaBancariaService(80);
        var destino = new CuentaBancariaService(100);
        assertThrows(IllegalStateException.class, () -> origen.transferir(destino, 100));
    }

    @Test
    void calcularInteresMensual_normal_ok() {
        var cuenta = new CuentaBancariaService(1200);
        double interes = cuenta.calcularInteresMensual(0.01);
        assertEquals(12.0, interes, 0.0001);
    }

    @Test
    void transferir_destinoNulo_lanzaExcepcion() {
        var origen = new CuentaBancariaService(100);
        assertThrows(IllegalArgumentException.class, () -> origen.transferir(null, 10));
    }

    @Test
    void calcularInteresMensual_tasaNegativa_lanzaExcepcion() {
        var cuenta = new CuentaBancariaService(100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.calcularInteresMensual(-0.1));
    }
}
