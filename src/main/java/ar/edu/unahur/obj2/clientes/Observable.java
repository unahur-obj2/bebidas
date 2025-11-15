package ar.edu.unahur.obj2.clientes;

import ar.edu.unahur.obj2.observadores.Degustacion;
import ar.edu.unahur.obj2.observadores.Observador;

public interface Observable {
    void agregarObservador(Observador o);
    
    void eliminarObservador(Observador o);

    void notificar(Degustacion degustacion);
}
