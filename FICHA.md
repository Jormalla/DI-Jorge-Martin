# Ficha de mi aplicación · Hito 0 . Hito 1 . Hito 2

- **Alumno/a:** Jorge Martín Llaneli
- **Temática:** Gestión de un gimnasio desde la perspectiva de un trabajador
- **Qué gestiona:** Gestiona los clientes de un gimnasio y los precios de sus planes

## Campos

Al menos 7. Como mínimo: 2 de texto · 1 número entero · 1 número decimal · 1 opción de una lista · 1 opción entre 2 o 3 · 1 sí/no.

| # | Campo | Tipo de dato | Componente | Ejemplo de valor / opciones |
|---|-------|--------------|------------|-----------------------------|
| 1 | Trabajador | texto | campo de texto | Trabajador1 |
| 2 | Contraseña | texto | campo de contraseña | 1234 |
| 3 | Buscar cliente | texto | campo de texto | Jorge |
| 4 | Nombre | texto | campo de texto | Jorge |
| 5 | Apellidos | texto | campo de texto | Martín |
| 6 | DNI | texto | campo de texto | 12345678Z |
| 7 | Domicilio | texto | campo de texto | Calle Alcorcón 124412 |
| 8 | Estatura (cm) | entero | campo de texto | 177 |
| 9 | Foto | ruta de archivo | botón «Subir» + etiqueta con la imagen | src\img\Fotos_clientes\12345678Z.jpg |
| 10 | Activo | sí/no | casilla | Activo / Inactivo |
| 11 | Pendiente | sí/no | casilla | Pendiente / Pagado |
| 12 | Plan | lista | lista desplegable | diario / semanal / mensual |
| 13 | Pago | opción | botones de opción | Efectivo / Tarjeta / Cuenta |
| 14 | IBAN | texto | campo de texto (solo si el pago es Cuenta) | ES8300829956950656623405 |
| 15 | Precio del plan diario | decimal | campo de texto | 5.50 |
| 16 | Precio del plan semanal | decimal | campo de texto | 12 |
| 17 | Precio del plan mensual | decimal | campo de texto | 24.90 |

Tipos de dato: `texto`, `entero`, `decimal`, `lista`, `opción`, `sí/no`.
Componentes: `campo de texto`, `selector numérico`, `lista desplegable`, `botones de opción`, `casilla`.

## Tipos de dato y su equivalencia en Java

| Tipo de dato (ficha) | Tipo en Java | Ejemplo (gimnasio) |
|----------------------|--------------|--------------------|
| Texto | `String` | `nombre`, `dni` |
| Número entero | `int` | `estatura` |
| Número decimal | `double` | `PRECIO_DIARIO_DEFAULT`, precios de `planes.csv` |
| Una opción de una lista · una opción entre 2 o 3 | `enum` (`Plan`, `Pago`) | `plan`, `pago` |
| Sí / no | `boolean` | `activo`, `pendiente`, `jefe` |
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
| `rutaFoto` | Ruta de archivo | `Path` | `src\img\Fotos_clientes\50308572M.jpg` | Sí |
| `activo` | Sí / no | `boolean` | `true` | Sí |
| `pendiente` | Sí / no | `boolean` | `false` | Sí |
| `plan` | Opción de una lista | `Plan` (enum) | `DIARIO` / `SEMANAL` / `MENSUAL` | Sí |
| `pago` | Opción entre 3 | `Pago` (enum) | `EFECTIVO` / `TARJETA` / `CUENTA` | Sí |
| `iban` | Texto | `String` | `ES8011472029521181481349` | Solo si el pago es `CUENTA` |

Reglas del cliente:

- El nombre y los apellidos solo admiten letras, espacios, apóstrofes y guiones.
- El DNI tiene 8 números y una letra, y la letra tiene que ser la que le corresponde.
- No puede haber dos clientes con el mismo DNI. El DNI no se puede cambiar al editar al cliente.
- La foto es obligatoria al crear al cliente (al editarlo se puede dejar la que ya tenía). Se guarda con el DNI como nombre de archivo.
- La estatura es opcional; si se escribe, tiene que estar entre 53 y 280 cm.
- Si el pago es `CUENTA`, el IBAN es obligatorio y tiene que ser válido.

### Planes

Los precios de los tres planes se guardan en `datos/planes.csv` (cabecera `DIARIO;SEMANAL;MENSUAL` y una fila con los tres precios decimales). Si el archivo no existe o le falta la fila de precios, se crea con los valores por defecto: 5.50 · 12 · 24.90.

## Pantallas

Las fotos de mis bocetos, en la carpeta `bocetos/`:

| Pantalla | Foto |
|----------|------|
| Inicio de sesión | `bocetos/1_inicio_sesion.png` |
| Ventana principal | `bocetos/2_ventana_principal.png` |
| Formulario de alta | `bocetos/3_formulario.png` |
| Crear trabajador | — |
| Detalle del cliente | — |
| Formulario de edición (es el mismo formulario de alta con los datos cargados) | `bocetos/3_formulario.png` |
| Planes | — |

### Ventana principal

- **Menús y sus opciones:**
  - Programa: Cerrar sesión, Salir
  - Cliente: Nuevo, Ver en detalle
  - Ingresos: Planes, Estadísticas (próximamente)
  - Ayuda: Acerca de ...
- **Columnas de la tabla:** Nombre, Apellidos, DNI, Plan, Estado del pago, Activo, Ver (casilla), Eliminar (botón)
- **Otros elementos:** buscador de clientes, contador de clientes totales y botones Cerrar sesión y Salir.

### Qué hace cada botón

- Inicio de sesión › **Ingresar**: comprueba el trabajador y la contraseña y abre la ventana principal. Tras 3 intentos fallidos se bloquean los campos y el botón. **Crear**: abre un formulario para crear un trabajador.
- Crear trabajador › **Crear**: comprueba que las dos contraseñas coinciden y crea el trabajador. **Cancelar**: vuelve al inicio de sesión. **Salir**: cierra la aplicación.
- Ventana principal › **Buscador**: filtra la tabla por nombre y apellidos mientras se escribe.
- Ventana principal › **Casilla Ver**: marca al cliente de esa fila (solo puede haber uno marcado a la vez).
- Ventana principal › **Cliente › Ver en detalle**: abre el detalle del cliente marcado.
- Ventana principal › **Cliente › Nuevo**: abre el formulario para crear un cliente.
- Ventana principal › **Eliminar** (botón de cada fila): pregunta al usuario y elimina al cliente y sus fotos.
- Ventana principal › **Ingresos › Planes**: abre la ventana de los precios de los planes.
- Ventana principal › **Ingresos › Estadísticas**: avisa de que todavía no está disponible.
- Ventana principal › **Ayuda › Acerca de ...**: muestra la versión y el autor.
- Ventana principal › **Cerrar sesión**: pregunta y vuelve al inicio de sesión. **Salir**: pregunta y cierra la aplicación.
- Detalle del cliente › **Editar**: abre el formulario encima del detalle con los datos del cliente cargados. Al cerrarlo, el detalle se actualiza con los cambios. **Cerrar**: cierra el detalle y la tabla se recarga.
- Formulario Cliente › **Subir**: permite elegir la foto del cliente. **Crear / Guardar**: comprueba los datos y crea (o guarda los cambios del) cliente y cierra el formulario. El botón se llama «Crear» al dar de alta y «Guardar» al editar. **Cancelar**: pregunta al usuario y cierra el formulario; si venía del detalle, vuelve a él.
- Planes › **Guardar**: comprueba que los tres precios son números no negativos, los guarda en `planes.csv` y cierra la ventana. **Cerrar**: pregunta al usuario y cierra la ventana sin guardar.

### Mensajes

**Inicio de sesión y trabajadores**

- Si falta el usuario o la contraseña: «Escribe el usuario y la contraseña.»
- Si el usuario o la contraseña están mal: «El usuario o la contraseña no son correctos.»
- Si se superan los intentos: «Has superado el número de intentos (3)»
- Si ya existe el trabajador al crearlo: «Ya existe un trabajador con ese usuario»
- Si las contraseñas no coinciden: «Los campos de las contraseñas no coinciden»
- Si crea un trabajador: «El trabajador se creó con éxito»
- Al cerrar sesión: «Se cerrará la sesión ¿Estás seguro?»
- Al salir: «¿Estás seguro de salir?»

**Clientes**

- Si no hay ningún cliente marcado al pulsar «Ver en detalle»: «Marca la casilla de un cliente de la tabla para ver su detalle»
- Si crea un cliente: «El cliente se ha creado con éxito»
- Si guarda los cambios de un cliente: «El cliente se ha actualizado con éxito»
- Si algún dato del formulario no es correcto, se explica cuál (por ejemplo: «El campo dni no sigue el patrón de dni», «Ya existe un cliente con ese dni», «Es necesario subir una imagen», «El campo estatura debe ser un número entre 53 y 280», «Es necesario seleccionar un tipo de pago» o «Es necesario un iban válido en el tipo de pago CUENTA»)
- Si cancela la creación de un cliente: «¿Seguro que quieres cancelar? No se registrará al cliente»
- Si cancela la edición de un cliente: «¿Seguro que quieres cancelar? No se guardarán los cambios del cliente»
- Si elimina un cliente: «¿Deseas eliminar a nombreCliente apellidos? Este cambio es irreversible»

**Planes y otros**

- Si algún precio no es un número o es negativo: «Los valores deben ser numéricos y no negativos»
- Si guarda los planes: «Se han actualizado los planes correctamente»
- Si cierra la ventana de planes: «¿Seguro que quieres cerrar? No se guardarán los cambios que hayas hecho»
- Si abre Estadísticas: «Esta funcionalidad aún se encuentra en desarrollo y no está disponible por el momento.»
- Si falla el acceso a los archivos: «No se pudo acceder correctamente a los archivos. Revise los permisos de la aplicación o las rutas»
- Si `clientes.csv`, `trabajadores.dat` o `planes.csv` están corruptos, se avisa con un mensaje de error y se cierra la ventana o no se cargan los datos.
