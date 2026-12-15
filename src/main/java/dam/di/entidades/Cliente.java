package dam.di.entidades;

import java.nio.file.Path;

import dam.di.config.Config;
import dam.di.enums.Pago;
import dam.di.enums.Plan;
import dam.di.exceptions.ValorNoValidoException;

/**
 * 
 * Cliente
 * Entidad que representa un cliente del gimnasio
 */
public class Cliente {
    private String nombre;
    private String apellidos;
    private String dni;
    private String domicilio = null;
    private int estatura = -1;
    private Path rutaFoto;
    private boolean activo;
    private boolean pendiente;
    private Plan plan;
    private Pago pago;
    private String iban = null;

    // ========= CONSTRUCTOR ============ //
    public Cliente(String nombre, String apellidos, String dni, Path rutaFoto, boolean activo, boolean pendiente,
            Plan plan, Pago pago) throws ValorNoValidoException {
        setNombre(nombre);
        setApellidos(apellidos);
        this.dni = dni;
        setRutaFoto(rutaFoto);
        this.activo = activo;
        this.pendiente = pendiente;
        this.plan = plan;
        this.pago = pago;
    }

    // ============ GETTERS & SETTERS ============= //

    public String getNombre() {
        return nombre;
    }

    /**
     * Método para poner el nombre del cliente
     * 
     * @param nombre el nombre del cliente
     * @throws ValorNoValidoException salta si no es un nombre posible o es null
     */
    public void setNombre(String nombre) throws ValorNoValidoException {
        if (nombre == null || !nombre.matches(Config.PATRON_NOMBRE_APELLIDOS)) {
            throw new ValorNoValidoException("Error en cliente, campo nombre: No es un nombre posible");
        }
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    /**
     * Método para poner los apellidos del cliente
     * 
     * @param apellidos los apellidos del cliente
     * @throws ValorNoValidoException se lanza si no es o son unos apellidos
     *                                posibles o es null
     */
    public void setApellidos(String apellidos) throws ValorNoValidoException {
        if (apellidos == null || !apellidos.matches(Config.PATRON_NOMBRE_APELLIDOS)) {
            throw new ValorNoValidoException("Error en cliente, campo apellidos: No es/son un apellido/s posible/s");
        }
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public int getEstatura() {
        return estatura;
    }

    /**
     * Método para asignar la estatura del cliente
     * 
     * @param estatura estatura del cliente
     * @throws ValorNoValidoException se lanza si no tiene un valor válido y no
     *                                tiene el valor -1
     */
    public void setEstatura(int estatura) throws ValorNoValidoException {
        if (estatura != -1 && (estatura < Config.MIN_ALTURA || estatura > Config.MAX_ALTURA)) {
            throw new ValorNoValidoException(
                    "Error en cliente, campo altura: No tiene un valor posible. Si no se quiere asignar, dar valor -1");
        }
        this.estatura = estatura;
    }

    public Path getRutaFoto() {
        return rutaFoto;
    }

    /**
     * Método para asignar la ruta de la foto del cliente
     *
     * @param rutaFoto ruta de la foto del cliente
     * @throws ValorNoValidoException se lanza si la ruta es null
     */
    public void setRutaFoto(Path rutaFoto) throws ValorNoValidoException {
        if (rutaFoto == null) {
            throw new ValorNoValidoException("Error en cliente, campo foto: La ruta de la foto es obligatoria");
        }
        this.rutaFoto = rutaFoto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean isPendiente() {
        return pendiente;
    }

    public void setPendiente(boolean pendiente) {
        this.pendiente = pendiente;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public Pago getPago() {
        return pago;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    // ========= TO STRING =========== //
    @Override
    public String toString() {
        return getNombre() + " " + getApellidos() + " | DNI: " + getDni() + " | PLAN: " + getPlan();
    }
}
