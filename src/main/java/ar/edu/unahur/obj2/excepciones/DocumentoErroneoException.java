package ar.edu.unahur.obj2.excepciones;

public class DocumentoErroneoException extends RuntimeException{

    public DocumentoErroneoException(String mensaje) {
        super(mensaje);
    }

}
