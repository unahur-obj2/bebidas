package ar.edu.unahur.obj2.preferencias;

import ar.edu.unahur.obj2.bebidas.Bebida;

public class Calentito implements IPreferencia{

    @Override
    public Boolean leGusta(Bebida bebida) {
        return !bebida.getEsFria();
    }

}
