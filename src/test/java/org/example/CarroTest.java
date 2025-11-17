package org.example;

import org.junit.Assert;
import org.junit.Test;

public class CarroTest {

    /**
     * Enquanto o carro estiver desligado deve ser capaz de:
     * - Ligar
     * - Mostrar estado atual (toString())
     */

    @Test
    public void deveLigarUmCarroCorretamente() {
        // Given
        Carro carroT1 = new Carro();

        // When
        carroT1.ligar();

        // Entao
        Assert.assertTrue(carroT1.getLigado());
    }

    /**
     * Enquanto o carro estiver ligado deve ser capaz de:
     * - Desligar
     * - Acelerar
     * - Frear
     * - Motrar estado atual (toString())
     */

    @Test
    public void deveDesligarCorretamente() {
        // Given
        Carro carroT2 = new Carro();
        carroT2.ligar();

        // When
        carroT2.desligar();

        // Then
        Assert.assertFalse(carroT2.getLigado());
    }

    @Test
    public void deveAcelerarCorretamente() {
        // Given
        Carro carroT3 = new Carro();
        carroT3.ligar();

        // When
        carroT3.acelerar();

        // Then
        Integer valorEsperado = 10;
        Assert.assertEquals(valorEsperado, carroT3.getVelocidadeAtual());
    }

    @Test
    public void deveFrearAVelocidade() {
        // Given
        Carro carroT4 = new Carro();
        carroT4.ligar();
        carroT4.acelerar();
        carroT4.acelerar();
        carroT4.acelerar();

        // When
        carroT4.frear();

        // Then
        Integer valorEsperado = 20;
        Assert.assertEquals(valorEsperado, carroT4.getVelocidadeAtual());
    }

    /**
     * Regras:
     * - Só podemos desligar o carro quando ele parar (velocidadeAtual = 0)
     * - Não existe velocidade negativa
     * - Um carro tem por padrão velocidade máx = 100
     * - O carro não pode passar de sua velocidade máxima
     */

    @Test
    public void deveImpedirDeDesligarComVelocidadeMaiorQueZero() {
        // Given
        Carro carroT5 = new Carro();
        carroT5.ligar();
        carroT5.acelerar();

        // When
        carroT5.desligar();

        // Then
        Assert.assertTrue(carroT5.getLigado());
    }

    @Test
    public void naoDeveTerVelocidadeNegativa() {
        // Given
        Carro carroT6 = new Carro();
        carroT6.ligar();

        // When
        carroT6.frear();

        // Then
        Integer valorEsperado = (Integer) 0;
        Assert.assertEquals(valorEsperado, carroT6.getVelocidadeAtual());
    }

    @Test
    public void deveTerVelocidadeMaximaPadraoDeCem() {
        // Given
        Carro carroT7 = new Carro();

        // When
        Integer velocidadeMaxima = carroT7.getVelocidadeMaxima();

        // Then
        Integer valorEsperado = 100;
        Assert.assertEquals(valorEsperado, velocidadeMaxima);
    }

    @Test
    public void naoDevePassarVelocidadeDaMaxima() {
        // Given
        Carro carroT8 = new Carro();
        carroT8.ligar();

        // When
        for (int i = 0; i < 11; i++) {
            carroT8.acelerar();
        }

        // Then
        Integer valorEsperado = 100;
        Assert.assertEquals(valorEsperado, carroT8.getVelocidadeAtual());
    }
}
