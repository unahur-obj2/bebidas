package ar.edu.unahur.obj2.observadores;

import java.util.ArrayList;
import java.util.List;

public class Cerveceria implements Observador{

    private List<Degustacion> degustaciones = new ArrayList<>();

    @Override
    public void actualizar(Degustacion d) {
       if (d.getBebida().getPorcentajeAlcohol() > 0) {
           degustaciones.add(d);
       }
    }

    public List<Degustacion> getDegustaciones() {
        return degustaciones;
    }

    

}
