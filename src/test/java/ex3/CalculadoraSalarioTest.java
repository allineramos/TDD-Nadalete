package ex3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraSalarioTest {

    @Test
    void testDesenvolvedorAcimaLimite() {
        Funcionario f = new Funcionario("Joao", "joao@email.com", 3000.0, Cargo.DESENVOLVEDOR);
        assertEquals(2400.0, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testDesenvolvedorAbaixoLimite() {
        Funcionario f = new Funcionario("Joao", "joao@email.com", 2999.99, Cargo.DESENVOLVEDOR);
        assertEquals(2699.99, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testDbaAcimaLimite() {
        Funcionario f = new Funcionario("Maria", "maria@email.com", 2000.0, Cargo.DBA);
        assertEquals(1500.0, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testDbaAbaixoLimite() {
        Funcionario f = new Funcionario("Maria", "maria@email.com", 1999.99, Cargo.DBA);
        assertEquals(1699.99, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testTestadorAcimaLimite() {
        Funcionario f = new Funcionario("Pedro", "pedro@email.com", 2000.0, Cargo.TESTADOR);
        assertEquals(1500.0, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testTestadorAbaixoLimite() {
        Funcionario f = new Funcionario("Pedro", "pedro@email.com", 1999.99, Cargo.TESTADOR);
        assertEquals(1699.99, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testGerenteAcimaLimite() {
        Funcionario f = new Funcionario("Ana", "ana@email.com", 5000.0, Cargo.GERENTE);
        assertEquals(3500.0, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }

    @Test
    void testGerenteAbaixoLimite() {
        Funcionario f = new Funcionario("Ana", "ana@email.com", 4999.99, Cargo.GERENTE);
        assertEquals(3999.99, CalculadoraSalario.calcularSalarioLiquido(f), 0.01);
    }
}
