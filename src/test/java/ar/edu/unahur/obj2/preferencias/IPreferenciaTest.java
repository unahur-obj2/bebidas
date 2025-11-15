package ar.edu.unahur.obj2.preferencias;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.bebidas.Bebida;
import ar.edu.unahur.obj2.clientes.Cliente;

public class IPreferenciaTest {

    private Cliente c;
    private Bebida bebida1;
    private Bebida bebida2;

    @Test
    void dadoUnClienteDulceroConMinimo10_leGustaUnaBebidaConAzucar20YNoLeGustaUnaConAzucar5() {
        IPreferencia dulcero = new Dulcero(10);
        c = new Cliente(1234, dulcero);
        bebida1 = new Bebida(false, 20, "jugo", 0);
        bebida2 = new Bebida(false, 5, "jugo con menos azucar", 0);

        assertTrue(c.leGustaSegunSuPreferencia(bebida1));

        assertFalse(c.leGustaSegunSuPreferencia(bebida2));
    }
}
