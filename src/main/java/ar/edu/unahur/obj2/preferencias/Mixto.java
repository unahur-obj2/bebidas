package ar.edu.unahur.obj2.preferencias;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.bebidas.Bebida;

public class Mixto implements IPreferencia{

    List<IPreferencia> criterios = new ArrayList<>();

    public Mixto(List<IPreferencia> criterios) {
        this.criterios = criterios;
    }

    @Override
    public Boolean leGusta(Bebida bebida) {
        return criterios.stream().allMatch(c -> c.leGusta(bebida));
    }

}
