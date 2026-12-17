# Manual de usuario · STEM-GYM

> **Autor/a:** Jorge Martín Llaneli · **Versión:** 1.0 · **Fecha:** 17/12/2026

## Índice

1. [Presentación](#1-presentación)
2. [Requisitos y arranque](#2-requisitos-y-arranque)
3. [Primeros pasos: iniciar sesión](#3-primeros-pasos-iniciar-sesión)
4. [Las ventanas de la aplicación](#4-las-ventanas-de-la-aplicación)
5. [Tareas paso a paso](#5-tareas-paso-a-paso)
   * [5.1. Dar de alta a un cliente](#51-dar-de-alta-un-cliente)
   * [5.2. Ver y editar un cliente](#52-ver-y-editar-un-cliente)
   * [5.3. Eliminar un cliente](#53-eliminar-un-cliente)
   * [5.4. Cambiar los precios de los planes](#54-cambiar-los-precios-de-los-planes)
   * [5.5. Crear un nuevo trabajador](#55-crear-un-nuevo-trabajador)
   * [5.6. Editar o eliminar un trabajador (solo jefes)](#56-editar-o-eliminar-un-trabajador-solo-jefes)
   * [5.7. Cerrar sesión](#57-cerrar-sesión)
6. [Mensajes y errores](#6-mensajes-y-errores)
7. [Atajos de teclado](#7-atajos-de-teclado)
8. [Preguntas frecuentes](#8-preguntas-frecuentes)

---

## 1. Presentación

STEM-GYM es un software de escritorio de gestión de clientes en un gimnasio. Permite registrar los datos de los clientes, métodos de pago y planes. Por otro lado, los propietarios del local también podrán gestionar sus propios trabajadores.

## 2. Requisitos y arranque

**Qué necesitas:**

- Java 25 (JDK) instalado.
- VCode, NetBeans, o Maven para arrancar desde la terminal.
- La carpeta completa del proyecto, con permiso para leer y escribir en ella.

**Cómo se abre:**

1. En NetBeans, abre el proyecto con **File > Open Project** y selecciona su carpeta.
2. Pulsa **Run Project** (`F6`).

Desde la terminal, situado en la carpeta del proyecto: `mvn compile exec:java`.

Desde Vcode busca en src/main/java/dam/di/Aplicacion.java y ejecutalo

## 3. Primeros pasos: iniciar sesión

Para entrar necesitas un usuario y una contraseña. Para probar la aplicación usa:

| Usuario | Contraseña |
|---|---|
| Admin | 1234 |

![Inicio de sesión](manual/1_inicio_sesion.png)

1. Escribe tu usuario en el campo **Trabajador**.
2. Escribe tu contraseña en el campo **Contraseña**.
3. Pulsa **Entrar** o la tecla `Intro`. Se abrirá la ventana principal.

> **Si te equivocas:** aparece el aviso «El usuario o la contraseña no son correctos.» y se borra la contraseña. Tras 3 intentos fallidos se bloquean los campos y el botón **Entrar**.
![Mensaje error de usuario y contraseña](manual/usuario_contrasenia_incorrectos.png)

## 4. Las ventanas de la aplicación

### 4.1. Ventana principal

![Ventana principal](manual/2_ventana_principal.png)

Muestra la lista de clientes del gimnasio y da acceso a todas las funciones. En la tabla se ve el nombre, los apellidos, el DNI, el plan, el estado del pago y si el cliente está activo.

| Elemento | Para qué sirve |
|---|---|
| Menú **Programa** | Cerrar sesión o salir de la aplicación. |
| Menú **Cliente** | Dar de alta un cliente (**Nuevo**) o **Ver en detalle** el cliente marcado. |
| Menú **Ingresos** | Cambiar los precios de los **Planes**. **Estadísticas** aún no está disponible. |
| Menú **Trabajadores** | **Gestionar** los trabajadores. Solo lo ven los jefes. |
| Menú **Ayuda** | **Acerca de ...** muestra la versión y el autor. |
| Buscador | Filtra los clientes por nombre y apellidos mientras escribes. |
| Contador **CLIENTES TOTALES** | Indica cuántos clientes hay registrados. |
| Casilla de cada fila | Marca el cliente que quieres ver en detalle (solo uno a la vez). |
| Botón **Eliminar** (en cada fila) | Borra ese cliente, previa confirmación. |
| Botón **Cerrar Sesión** | Vuelve al inicio de sesión. |
| Botón **Salir** | Cierra la aplicación. |

### 4.2. Formulario de cliente

![Formulario](manual/3_formulario.png)

Sirve para dar de alta un cliente y para editarlo.

| Campo | Qué hay que poner | ¿Obligatorio? |
|---|---|---|
| Nombre | Letras. Admite espacios, apóstrofes y guiones. | Sí |
| Apellidos | Igual que el nombre. | Sí |
| DNI | 8 números y su letra correcta. No se puede cambiar al editar. | Sí |
| Domicilio | Dirección del cliente, sin punto y coma (`;`). | No |
| Estatura (cm) | Número entero entre 53 y 280. | No |
| Foto (botón **Subir**) | Imagen JPG, JPEG o PNG. | Sí al crear; al editar se puede conservar |
| Activo | Marca la casilla si el cliente está activo. | No |
| Pendiente | Marca la casilla si tiene un pago por hacer. | No |
| Plan | Diario, semanal o mensual. | Sí |
| Pago | Efectivo, tarjeta o cuenta. | Sí |
| IBAN | IBAN válido. Solo aparece si eliges **Cuenta**. | Sí, si el pago es por cuenta |

El botón **Crear** (o **Guardar**, al editar) guarda los datos. **Cancelar** cierra el formulario tras pedir confirmación.

### 4.3. Otras ventanas

- **Detalles del cliente:** muestra la foto y todos los datos. Tiene los botones **Editar** y **Cerrar**.
- **Planes:** permite cambiar el precio diario, semanal y mensual.
- **Gestor de trabajadores** (solo jefes): lista los trabajadores, con los botones **Editar**, **Eliminar** y **Cerrar**.
- **Editar trabajador:** permite cambiar el usuario, la contraseña y si es **Jefe**.
- **Acerca de:** muestra el nombre del programa, la versión y el autor.

## 5. Tareas paso a paso

### 5.1. Dar de alta un cliente

1. Abre el menú **Cliente > Nuevo** (`Ctrl + N`).
2. Rellena los campos obligatorios.
3. Pulsa **Subir** y elige la foto.
4. Elige el plan y la forma de pago. Si es **Cuenta**, escribe el IBAN.
5. Pulsa **Crear**.

**Resultado:** aparece «El cliente se ha creado con éxito» y el cliente se ve en la tabla.

![Cliente creado](manual/cliente_creado_exito.png)
![Actualización tabla clientes](manual/tabla_clientes_actuales.png)

### 5.2. Ver y editar un cliente

1. Marca la casilla de su fila.
2. Abre **Cliente > Ver en detalle** (`Ctrl + D`).
3. Pulsa **Editar** y cambia los datos.
4. Pulsa **Guardar**.

![Detalles del cliente](manual/detalle_cliente.png)
![Detalles del cliente](manual/formulario_cliente_cargado.png)

**Resultado:** aparece «El cliente se ha actualizado con éxito» y el detalle muestra los datos nuevos.

### 5.3. Eliminar un cliente

1. Busca el cliente en la tabla.
2. Pulsa **Eliminar** en su fila.
3. Confirma pulsando **Sí**. No se puede deshacer.

![Eliminar cliente](manual/eliminar_cliente.png)

**Resultado:** el cliente y su foto se borran y el contador se actualiza.

### 5.4. Cambiar los precios de los planes

1. Abre **Ingresos > Planes** (`Ctrl + P`).
2. Escribe los precios usando punto para los decimales (por ejemplo, `24.90`).
3. Pulsa **Guardar**.

![Formulario planes](manual/formulario_planes.png)

**Resultado:** aparece «Se han actualizado los planes correctamente» y se cierra la ventana.

### 5.5. Crear un Nuevo Trabajador

1. En la pantalla de inicio de sesión, pulsa **Crear**
2. Introduce el nombre de usuario del trabajador en **Trabajador:** y su contraseña en **Contraseña:** y nuevamente en **Repetir:**

![Creación del trabajador](manual/creacion_trabajador.png)

**Resultado:** aparece «El trabajador se ha creado con éxito» y se cierra la ventana. En caso de que las contraseñas no coincidan te obligará a introducir de nuevo los datos. Si ya existe un trabajador con ese nombre de ususario no te permitirá crearlo.

### 5.6. Editar o eliminar un trabajador (solo jefes)

1. Abre **Trabajadores > Gestionar** (`Ctrl + G`).

![gestor trabajadores](manual/gestor_trabajadores.png)

2. Selecciona un trabajador de la lista.
3. Para editarlo, pulsa **Editar**, cambia los datos y pulsa **Guardar**.

![editar trabajador](manual/editar_trabajador.png)

4. Para eliminarlo, pulsa **Eliminar** y confirma. A un jefe no se le puede eliminar.

![eliminar trabajador](manual/eliminar_trabajador.png)

**Resultado:** la lista muestra los cambios.

### 5.7. Cerrar sesión

1. Pulsa **Cerrar Sesión** (`Ctrl + A`).
2. Confirma pulsando **Sí**.

**Resultado:** vuelves a la ventana de inicio de sesión.

## 6. Mensajes y errores

| Mensaje que aparece | Cuándo sale | Qué tienes que hacer |
|---|---|---|
| «Escribe el usuario y la contraseña.» | Falta algún dato al entrar o crear un usuario. | Rellena los campos. |
| «El usuario o la contraseña no son correctos.» | Los datos de acceso están mal. | Revísalos y vuelve a intentarlo. |
| «Has superado el número de intentos (3)» | Tres intentos fallidos. | Cierra la aplicación y ábrela de nuevo. |
| «Ya existe un trabajador con ese usuario» | El nombre de usuario está repetido. | Elige otro. |
| «Los campos de las contraseñas no coinciden» | Las dos contraseñas son distintas. | Escríbelas de nuevo. |
| «Marca la casilla de un cliente de la tabla para ver su detalle» | No hay ningún cliente marcado. | Marca uno y repite la acción. |
| «El campo dni no sigue el patrón de dni» | Formato o letra del DNI incorrectos. | Revisa el DNI. |
| «Ya existe un cliente con ese dni» | El cliente ya está registrado. | Búscalo en la tabla y edítalo. |
| «Es necesario subir una imagen» | Alta sin foto. | Pulsa **Subir** y elige una. |
| «El campo estatura debe ser un número» | La estatura no es un número entero. | Escribe solo números o déjala vacía. |
| «Es necesario seleccionar un tipo de pago» | No se ha elegido forma de pago. | Marca una opción. |
| «Es necesario un iban válido en el tipo de pago CUENTA» | IBAN vacío o incorrecto. | Revisa el IBAN. |
| «Los valores deben ser numéricos y no negativos» | Precio de un plan no válido. | Usa números positivos con punto decimal. |
| «Debes seleccionar un trabajador» | Editar o eliminar sin selección. | Selecciona uno en la lista. |
| «Este trabajador es un jefe, no puedes eliminarlo» | Intento de borrar a un jefe. | Elige otro trabajador. |
| «No se pudo acceder correctamente a los archivos...» | Faltan permisos o la ruta no es correcta. | Comprueba los permisos y arranca desde la carpeta del proyecto. |
| «Error al cargar clientes.csv...» | El archivo de clientes está dañado. | Recupera una copia correcta de `datos/clientes.csv`. |

![Ejemplo de aviso](manual/4_aviso.png)

## 7. Atajos de teclado

| Atajo | Qué hace |
|---|---|
| `Alt + A` | Abre el menú **Programa**. |
| `Ctrl + A` | Cierra la sesión. |
| `Ctrl + Q` | Sale de la aplicación. |
| `Ctrl + N` | Nuevo cliente. |
| `Ctrl + D` | Ver en detalle el cliente marcado. |
| `Ctrl + P` | Abre los planes. |
| `Ctrl + E` | Abre estadísticas (aún no disponible). |
| `Ctrl + G` | Gestionar trabajadores (solo jefes). |
| `Intro` | **Entrar** en el inicio de sesión y **Crear** en el alta de usuario. |

Si estás escribiendo en el buscador, `Ctrl + A` puede seleccionar el texto en lugar de cerrar la sesión.

## 8. Preguntas frecuentes

**¿Por qué no veo el menú Trabajadores?**
Solo aparece si tu usuario tiene permisos de jefe.

**¿Puedo cambiar el DNI de un cliente?**
No. El DNI identifica al cliente. Si está mal, elimina el cliente y vuelve a darlo de alta.

**¿Dónde se guardan los datos?**
En la carpeta `datos` del proyecto. Las fotos se guardan en `src/img/Fotos_clientes`. Haz copias de seguridad de ambas.

**¿Cómo soluciono el error: <<Error al cargar clientes.csv. El archivo está corrupto o no sigue los parámetros>>?**
Para varias opciones a realizar desde datos/
1. Eliminas el archivo clientes.csv (El programa creará uno nuevo, vacío, pero sin problemas).
2. Sustituye el clientes.csv por un csv con datos correctos, que siga el patrón establecido. Llamalo clientes.csv.
3. Revisa clientes.csv y verifica que contenga la cabecera "NOMBRE;APELLIDOS;DNI;DOMICILIO;ESTATURA;FOTO;ACTIVO;PENDIENTE;PLAN;PAGO;IBAN", y debajo tenga los datos correctos, si no es así, corrígelos.