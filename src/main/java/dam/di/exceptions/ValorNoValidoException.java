package dam.di.exceptions;

/**
 * 
 * ValorNoValidoException
 * Excepción que se lanza cuando un campo la clase cliente no es posible
 */
public class ValorNoValidoException extends Exception{
    public ValorNoValidoException(String mensaje) {
        super(mensaje);
    }
}
