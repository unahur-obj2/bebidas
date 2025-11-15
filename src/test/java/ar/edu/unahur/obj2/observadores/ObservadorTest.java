package ar.edu.unahur.obj2.observadores;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.bebidas.Bebida;
import ar.edu.unahur.obj2.clientes.Cliente;
import ar.edu.unahur.obj2.preferencias.Dulcero;
import ar.edu.unahur.obj2.preferencias.IPreferencia;

public class ObservadorTest {

    private Cerveceria cerveceria = new Cerveceria();
    private Cafeteria cafeteria = new Cafeteria();
    private IPreferencia dulcero = new Dulcero(10);
    private Cliente juan = new Cliente(1234, dulcero);
    private Bebida cafe = new Bebida(false, 5, "cafe", 0);
    private Bebida cerveza = new Bebida(true, 0, "cerveza", 15);

    @Test
    void dadaUnaCerveceriaYUnaCafeteria_alProbarBebidasSeRegistranSoloLasQueCorresponden() {
        juan.agregarObservador(cafeteria);
        juan.agregarObservador(cerveceria);

        juan.probarBebida(cerveza);
        juan.probarBebida(cafe);

        assertEquals(juan, cerveceria.getDegustaciones().getLast().getCliente());
        assertEquals(cerveza, cerveceria.getDegustaciones().getLast().getBebida());

        assertEquals(juan, cafeteria.getDegustaciones().getLast().getCliente());
        assertEquals(cafe, cafeteria.getDegustaciones().getLast().getBebida());
        
    }

    // @Test
    // void dadaUnaCerveceriaYUnaCafeteria_alProbarBebidasSeRegistranSoloLasQueCorresponden2() {
    //     juan.agregarObservador(cafeteria);
    //     juan.agregarObservador(cerveceria);

    //     juan.probarBebida(cerveza);
    //     juan.probarBebida(cafe);

    //     assertTrue(cerveceria.getDegustaciones().size() == 1 && cerveceria.getDegustaciones().contains(new Degustacion(cerveza, juan)));

        
    // }
}
