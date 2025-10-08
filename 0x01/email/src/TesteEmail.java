import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TesteEmail {

    @Test
    void testar_email_com_arroba() {
        String email = "email_teste@dominio.com.br";
        assertTrue(Pessoa.emailValid(email));
    }

    @Test
    void testar_email_sem_arroba() {
        String email = "email_teste_dominio.com.br";
        assertFalse(Pessoa.emailValid(email));
    }

    @Test
    void testar_email_mais_50_caracteres () {
        String email = "email_teste_com_um_email_com_mais_de_50_caracteres@dominio.com.br";
        assertEquals(false, Pessoa.emailValid(email));
    }
}
