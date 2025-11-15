package ar.edu.unahur.obj2.observadores;

import ar.edu.unahur.obj2.bebidas.Bebida;
import ar.edu.unahur.obj2.clientes.Cliente;

public class Degustacion {
    private final Cliente cliente;
    private final Bebida bebida;

    public Degustacion(Bebida bebida, Cliente cliente) {
        this.bebida = bebida;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Bebida getBebida() {
        return bebida;
    }

}
