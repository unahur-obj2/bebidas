package ar.edu.unahur.obj2.preferencias;

import ar.edu.unahur.obj2.bebidas.Bebida;

public class Dulcero implements IPreferencia{

    private final Integer minimoAceptado;

    public Dulcero(Integer minimoAceptado) {
        this.minimoAceptado = minimoAceptado;
    }

    @Override
    public Boolean leGusta(Bebida bebida) {
        return bebida.getNivelDeAzucar() >= minimoAceptado;
    }

}
