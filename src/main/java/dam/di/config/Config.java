package dam.di.config;

import java.nio.file.Path;

/**
 * 
 * Config
 * Esta clase tiene las configuraciones globales del programa
 */
public class Config {
    // =========== CONTRASEÑA ========= //
    public static final int MAX_INTENTOS_CONTRASENIA = 3;
    public static final String CONTRASENIA_DEFAULT = "1234";
    public static final String PLACEHOLDER_CONTRASENIA = "Place holder contraseña";

    // =========== USUARIO =========== //
    public static final String USUARIO_DEFAULT = "Admin";
    public static final String PLACEHOLDER_USUARIO = "Usuario ...";
    public static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";

    // ============ RUTAS ============ //
    public static final Path RUTA_BBDD_TRABAJADORES = Path.of("datos", "trabajadores.dat");
    public static final Path RUTA_BBDD_CLIENTES = Path.of("datos", "clientes.csv");
    public static final Path RUTA_PLANES = Path.of("datos", "planes.csv");
    public static final Path RUTA_LOGS_REGISTROS = Path.of("logs", "registros.log");
    public static final Path RUTA_LOGS_ERRORES = Path.of("logs", "error.log");
    public static final Path RUTA_FOTOS_CLIENTES = Path.of("src", "img", "Fotos_clientes");
    public static final Path RUTA_FOTO_PLACEHOLDER = Path.of("src", "img", "PlaceHolders", "formularioPlaceHolder.png");

    // ========== CLIENTES =========== //
    public static final String CABECERA_CLIENTES = "NOMBRE;APELLIDOS;DNI;DOMICILIO;ESTATURA;FOTO;ACTIVO;PENDIENTE;PLAN;PAGO;IBAN";
    public static final int NUM_COLUMNAS_CLIENTES = CABECERA_CLIENTES.trim().split(";").length;
    public static final String PLACEHOLDER_BUSCADOR_CLIENTES = "Buscar cliente ...";
    public static final String MSG_CLIENTES_TOTALES = "CLIENTES TOTALES: ";
    public static final int MAX_ALTURA = 280;
    public static final int MIN_ALTURA = 53;
    public static final String PATRON_NOMBRE_APELLIDOS = "^[\\p{L}]+(?:[ '-][\\p{L}]+)*$";

    // ============ MENSAJES ALERTAS =========== //
    public static final String MSG_TITULO_ERROR = "ERROR";
    public static final String MSG_TITULO_FALTAN_DATOS = "FALTAN DATOS";
    public static final String MSG_TITULO_CONFIRMAR = "CONFIRMAR";
    public static final String MSG_TITULO_EXITO = "OPERACIÓN EXITOSA";
    public static final String MSG_DATOS_INCOMPLETOS = "Datos incompletos";
    public static final String MSG_FALTA_USUARIO_CONTRASENIA = "Escribe el usuario y la contraseña";
    public static final String MSG_USUARIO_EXISTENTE = "Ya existe un trabajador con ese usuario";
    public static final String MSG_CONTRASENIA_REPETIDA_DIFERENTE = "Los campos de las contraseñas no coinciden";
    public static final String MSG_EXITO_USUARIO_CREADO = "El trabajador se creó con éxito";
    public static final String MSG_TRABAJADORES_CORRUPTO = "Error al cargar trabajadores.dat. El archivo está corrupto o no sigue los parámetros";
    public static final String MSG_ERROR_PERMISOS_DIRECTORIOS = "No se pudo acceder correctamente a los archivos. Revise los permisos de la aplicación o las rutas";
    public static final String MSG_CLIENTES_CORRUPTO = "Error al cargar clientes.csv. El archivo está corrupto o no sigue los parámetros";
    public static final String MSG_ERROR_CARGAR_IMAGEN = "No se pudo cargar la imagen, prueba de nuevo o con otra";
    public static final String MSG_ERROR_CLIENTES_CORRUPTO = "Hubo un fallo al cargar los clientes. Revisa clientes.csv";
    public static final String MSG_CLIENTE_CREADO = "El cliente se ha creado con éxito";
    public static final String MSG_CLIENTE_ACTUALIZADO = "El cliente se ha actualizado con éxito";
    public static final String MSG_CLIENTE_NO_SELECCIONADO = "Marca la casilla de un cliente de la tabla para ver su detalle";
    public static final String MSG_CLIENTE_NO_ENCONTRADO = "No se ha encontrado al cliente";
    public static final String MSG_ERROR_ENCONTRAR_CLIENTE = "Hubo un ERROR al encontrar al cliente";
    public static final String MSG_CANCELAR_EDITAR = "¿Seguro que quieres cancelar? No se guardarán los cambios del cliente";
    public static final String MSG_CANCELAR_CREAR = "¿Seguro que quieres cancelar? No se registrará al cliente";
    public static final String MSG_CERRAR_PLANES = "¿Seguro que quieres cerrar? No se guardarán los cambios que hayas hecho";
    public static final String MSG_PLANES_GUARDADOS = "Se han actualizado los planes correctamente";
    public static final String MSG_DEBES_SELECCIONAR_UN_TRABAJADOR = "Debes seleccionar un trabajador";
    public static final String MSG_ERROR_TRABAJADOR_JEFE = "Este trabajador es un jefe, no puedes eliminarlo";
    public static final String MSG_CANCELAR_TRABAJADOR = "¿Seguro que quieres cancelar? No se aplicarán los cambios sobre el trabajador";
    public static final String MSG_TRABAJADOR_ACTUALIZADO = "El trabajador se ha actualizado con éxito";

    // ============ PAGOS ========== //
    public static final String EFECTIVO = "EFECTIVO";
    public static final String TARJETA = "TARJETA";
    public static final String CUENTA = "CUENTA";

    // ============ PLANES =========== //
    public static final String DIARIO = "DIARIO";
    public static final String SEMANAL = "SEMANAL";
    public static final String MENSUAL = "MENSUAL";
    public static final double PRECIO_DIARIO_DEFAULT = 5.50;
    public static final double PRECIO_SEMANAL_DEFAULT = 12;
    public static final double PRECIO_MENSUAL_DEFAULT = 24.90;
    public static final String CABECERA_PLANES = "DIARIO;SEMANAL;MENSUAL";
    public static final int NUM_COLUMNAS_PLANES = CABECERA_PLANES.trim().split(";").length;
    public static final int MAX_FILAS_PLANES = 2;

    // =========== TABLA ============ //
    public static final int COL_EDITAR = 6;
    public static final int COL_BORRAR = 7;
    public static final int COL_DNI = 2;
}
