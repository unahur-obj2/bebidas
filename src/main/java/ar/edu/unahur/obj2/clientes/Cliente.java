package ar.edu.unahur.obj2.clientes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import ar.edu.unahur.obj2.bebidas.Bebida;
import ar.edu.unahur.obj2.excepciones.DocumentoErroneoException;
import ar.edu.unahur.obj2.observadores.Degustacion;
import ar.edu.unahur.obj2.observadores.Observador;
import ar.edu.unahur.obj2.preferencias.IPreferencia;

public class Cliente implements Observable{
    private final Integer dni;
    private IPreferencia preferencia;
    private List<Bebida> bebidasProbadas = new ArrayList<>();
    private Set<Observador> observadores = new HashSet<>();

    public Cliente(Integer dni, IPreferencia preferencia) {
        this.dni = validarDni(dni);
        this.preferencia = preferencia;
    }

    private Integer validarDni(Integer dni){
        if (dni <= 0) {
            throw new DocumentoErroneoException("Cliente no válido");
        }
        return dni;
    }

    public Integer getDni() {
        return dni;
    }

    public IPreferencia getPreferencia() {
        return preferencia;
    }

    public List<Bebida> getBebidasProbadas() {
        return bebidasProbadas;
    }

    public void setPreferencia(IPreferencia preferencia) {
        this.preferencia = preferencia;
    }

    public void probarBebida(Bebida bebida){
        bebidasProbadas.add(bebida);
        notificar(new Degustacion(bebida, this));
    }

    public Boolean leGustaSegunSuPreferencia(Bebida bebida){
        return preferencia.leGusta(bebida);
    }

    @Override
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void eliminarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificar(Degustacion degustacion) {
        observadores.forEach(o -> o.actualizar(degustacion));
    }

}
