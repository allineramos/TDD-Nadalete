package ex2;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void testPersonValida() {
        Person p = new Person(1, "Aline Ramos", 30);
        p.addEmail(new Email("aline@email.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.isEmpty(), "Não deve haver erros para uma pessoa válida");
    }

    @Test
    void testNomeComApenasUmaParte() {
        Person p = new Person(1, "Aline", 30);
        p.addEmail(new Email("aline@email.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O nome deve ser composto por ao menos 2 partes e conter apenas letras"));
    }

    @Test
    void testNomeComCaracteresNaoLetras() {
        Person p = new Person(1, "Aline 123", 30);
        p.addEmail(new Email("aline@email.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O nome deve ser composto por ao menos 2 partes e conter apenas letras"));
    }
    
    @Test
    void testNomeNulo() {
        Person p = new Person(1, null, 30);
        p.addEmail(new Email("aline@email.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O nome deve ser composto por ao menos 2 partes e conter apenas letras"));
    }

    @Test
    void testIdadeAbaixoDoLimite() {
        Person p = new Person(1, "Aline Ramos", 0);
        p.addEmail(new Email("aline@email.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("A idade deve estar no intervalo [1, 200]"));
    }

    @Test
    void testIdadeAcimaDoLimite() {
        Person p = new Person(1, "Aline Ramos", 201);
        p.addEmail(new Email("aline@email.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("A idade deve estar no intervalo [1, 200]"));
    }

    @Test
    void testSemEmailAssociado() {
        Person p = new Person(1, "Aline Ramos", 30);
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O objeto Person deve ter pelo menos um objeto da classe Email associado"));
    }

    @Test
    void testFormatoEmailInvalidoSemArroba() {
        Person p = new Person(1, "Aline Ramos", 30);
        p.addEmail(new Email("aline.com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O email deve estar no formato _____@____._____, sendo que cada parte deve ter ao menos um caractere"));
    }
    
    @Test
    void testFormatoEmailInvalidoSemDominio() {
        Person p = new Person(1, "Aline Ramos", 30);
        p.addEmail(new Email("aline@com"));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O email deve estar no formato _____@____._____, sendo que cada parte deve ter ao menos um caractere"));
    }

    @Test
    void testEmailNulo() {
        Person p = new Person(1, "Aline Ramos", 30);
        p.addEmail(new Email(null));
        List<String> errors = p.isValidToInclude();
        assertTrue(errors.contains("O email deve estar no formato _____@____._____, sendo que cada parte deve ter ao menos um caractere"));
    }
}
