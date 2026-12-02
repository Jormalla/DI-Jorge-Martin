# Ficha de mi aplicación · Hito 0 . Hito 1 . Hito 2

- **Alumno/a:** Jorge Martín Llaneli
- **Temática:** Gestión de un gimnasio desde la perspectiva de un trabajador
- **Qué gestiona:** Gestiona los clientes de un gimnasio

## Campos

Al menos 7. Como mínimo: 2 de texto · 1 número entero · 1 número decimal · 1 opción de una lista · 1 opción entre 2 o 3 · 1 sí/no.

| # | Campo | Tipo de dato | Componente | Ejemplo de valor / opciones |
|---|-------|--------------|------------|-----------------------------|
| 1 | Trabajador | texto | campo de texto | Trabajador1 |
| 2 | Contraseña | texto | campo de contraseña | 1234 |
| 3 | Buscar cliente | texto | campo de texto | Jorge |
| 4 | Nombre | texto | campo de texto | Jorge |
| 5 | Apellidos | texto | campo de texto | Martín |
| 6 | DNI | texto | campo de texto | 12345678-Z |
| 7 | Domicilio | texto | campo de texto | Calle Alcorcón 124412 |
| 8 | Estatura (cm) | entero | campo de texto | 177 |
| 9 | Foto | ruta de archivo | botón «Subir imagen» + etiqueta | fotos\cliente_48.jpg |
| 10 | Activo | sí/no | casilla | Activo / Inactivo |
| 11 | Pendiente | sí/no | casilla | Pendiente / Pagado |
| 12 | Plan | lista | lista desplegable | diario / semanal / mensual |
| 13 | Pago | opción | selector de forma de pago | Efectivo / Tarjeta / Cuenta |
| 14 | IBAN | texto | campo de texto | ES8300829956950656623405 |
| 15 | Jefe (trabajador) | sí/no | casilla | Sí / No |

Tipos de dato: `texto`, `entero`, `decimal`, `lista`, `opción`, `sí/no`.
Componentes: `campo de texto`, `selector numérico`, `lista desplegable`, `botones de opción`, `casilla`.

## Tipos de dato y su equivalencia en Java

| Tipo de dato (ficha) | Tipo en Java | Ejemplo (gimnasio) |
|----------------------|--------------|--------------------|
| Texto | `String` | `nombre`, `dni` |
| Número entero | `int` | `estatura` |
| Número decimal | `double` | `cuota` |
| Una opción de una lista · una opción entre 2 o 3 | `enum` (`Plan`, `Pago`) | `plan`, `pago` |
| Sí / no | `boolean` | `activo`, `pendiente`, `jefe` |
| Fecha (si tienes) | `String` por ahora | — |
| Ruta de archivo | `Path` | `rutaFoto` |

## Clases de la aplicación

### Clase `Trabajador`

Persona que entra en el programa con su usuario y contraseña. Se guarda en `datos/trabajadores.dat` (serializable).

| Atributo | Tipo de dato (ficha) | Tipo en Java | Ejemplo | Obligatorio |
|----------|----------------------|--------------|---------|-------------|
| `usuario` | Texto | `String` | `Admin` | Sí |
| `contrasenia` | Texto | `String` | `1234` | Sí |
| `jefe` | Sí / no | `boolean` | `true` | Sí |

### Clase `Cliente`

Persona que está apuntada al gimnasio. Se guarda en `datos/clientes.csv`.

| Atributo | Tipo de dato (ficha) | Tipo en Java | Ejemplo | Obligatorio |
|----------|----------------------|--------------|---------|-------------|
| `nombre` | Texto | `String` | `Adrian` | Sí |
| `apellidos` | Texto | `String` | `Perez Lozano` | Sí |
| `dni` | Texto | `String` | `50308572M` | Sí |
| `domicilio` | Texto | `String` | `Paseo de Gracia 40` | No |
| `estatura` | Número entero | `int` | `192` (entre 53 y 280; `-1` si no se indica) | No |
| `rutaFoto` | Ruta de archivo | `Path` | `fotos\cliente_48.jpg` | Sí |
| `activo` | Sí / no | `boolean` | `true` | Sí |
| `pendiente` | Sí / no | `boolean` | `false` | Sí |
| `plan` | Opción de una lista | `Plan` (enum) | `DIARIO` / `SEMANAL` / `MENSUAL` | Sí |
| `pago` | Opción entre 3 | `Pago` (enum) | `EFECTIVO` / `TARJETA` / `CUENTA` | Sí |
| `iban` | Texto | `String` | `ES8011472029521181481349` | No |

## Pantallas

Las fotos de mis bocetos, en la carpeta `bocetos/`:

| Pantalla | Foto |
|----------|------|
| Inicio de sesión | `bocetos/1_inicio_sesion.png` |
| Ventana principal | `bocetos/2_ventana_principal.png` |
| Formulario de alta | `bocetos/3_formulario.png` |

### Ventana principal

- **Menús y sus opciones:**
  - Programa: Cerrar sesión, Salir
  - Cliente: Nuevo, Detalle del cliente
  - Ingresos: Planes, Estadísticas
  - Ayuda: Información
- **Columnas de la tabla:** Nombre, Apellidos, DNI, Plan, Estado del pago, Activo, Ver, Eliminar

### Qué hace cada botón

- Inicio de sesión › **Ingresar**: comprueba el trabajador y la contraseña y abre la ventana principal. **Crear**: abre un formulario para crear un trabajador.
- Crear trabajador › **Crear**: comprueba que las dos contraseñas coinciden y crea el trabajador. **Cancelar**: vuelve al inicio de sesión. **Salir**: cierra la aplicación.
- Ventana principal › **Ver**: abre el cliente seleccionado. **Eliminar**: elimina al cliente. **Cerrar sesión**: vuelve al inicio de sesión. **Salir**: cierra la aplicación.
- Formulario Cliente › **Subir imagen**: permite elegir la foto del cliente. **Crear / Guardar**: comprueba los datos, pregunta al usuario y crea (o guarda) el cliente y cierra el formulario. **Cancelar**: pregunta al usuario y cierra el formulario. **Eliminar**: pregunta al usuario, elimina al cliente y cierra el formulario de edición.

### Mensajes

- Si el usuario o la contraseña están mal: «¡ERROR! Datos incorrectos. Revise el nombre del trabajador y la contraseña»
- Si falta un campo obligatorio en el formulario: «¡ERROR! Parece que 1 o más campos obligatorios están incompletos»
- Si algún dato del formulario no es correcto: «1 o más campos tienen información incorrecta. Revisa el formulario»
- Si no encuentra el cliente: «0 clientes encontrados con el nombre: nombreCliente»
- Si crea un nuevo cliente: «Se añadió a nombreCliente a la lista de clientes»
- Si elimina un cliente: «¿Estás seguro de querer eliminar a nombreCliente? Esta acción es irreversible»
- Si elimina un cliente y confirma: «Cliente nombreCliente eliminado»
- Si cancela la creación de un cliente: «Aún no se ha creado el cliente, ¿Quieres cancelar esta acción?»
