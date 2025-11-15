package ar.edu.unahur.obj2.preferencias;

import ar.edu.unahur.obj2.bebidas.Bebida;

public class Naturalista implements IPreferencia{

    @Override
    public Boolean leGusta(Bebida bebida) {
        return bebida.getPorcentajeAlcohol().equals(0);
    }

}
