package ar.edu.unahur.obj2.bebidas;

import ar.edu.unahur.obj2.excepciones.BebidaException;

public class Bebida {
    private final String nombre;
    private final Boolean esFria;
    private final Integer nivelDeAzucar;
    private final Integer porcentajeAlcohol;

    public Bebida(Boolean esFria, Integer nivelDeAzucar, String nombre, Integer porcentajeAlcohol) {
        this.esFria = esFria;
        this.nivelDeAzucar = validarNivelDeAzucar(nivelDeAzucar);
        this.nombre = nombre;
        this.porcentajeAlcohol = validarPorcentajeDeAlcohol(porcentajeAlcohol);
    }

    private Integer validarNivelDeAzucar(Integer nivelDeAzucar){
        if (nivelDeAzucar < 0 || nivelDeAzucar > 100) {
            throw new BebidaException();
        }
        return nivelDeAzucar;
    }

    private Integer validarPorcentajeDeAlcohol(Integer porcentajeDeAlcohol){
        if (porcentajeDeAlcohol < 0 || porcentajeDeAlcohol > 80) {
            throw new BebidaException();
        }
        return porcentajeDeAlcohol;
    }

    public String getNombre() {
        return nombre;
    }

    public Boolean getEsFria() {
        return esFria;
    }

    public Integer getNivelDeAzucar() {
        return nivelDeAzucar;
    }

    public Integer getPorcentajeAlcohol() {
        return porcentajeAlcohol;
    }

    

}
