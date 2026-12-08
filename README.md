# Estilo & Navaja

Proyecto sencillo de Java 17, JavaFX, Maven y MySQL.

## Antes de ejecutar

1. Instalar JDK 17 o superior.
2. Instalar MySQL Server y abrir MySQL Workbench.
3. Abrir el archivo `database/estilo_navaja.sql` y ejecutarlo.
4. Abrir `src/main/java/cl/estiloynavaja/datos/Conexion.java`.
5. Revisar el usuario y la clave de MySQL. Por defecto está `root` y clave vacía.
6. Abrir la carpeta del proyecto desde IntelliJ IDEA como proyecto Maven.

## Ejecutar

En la terminal, dentro de la carpeta que contiene `pom.xml`:

```bash
mvn clean javafx:run
```

Maven descargará JavaFX y el conector de MySQL la primera vez.

## Uso básico

- Clientes: guardar, seleccionar, modificar y eliminar.
- Barberos: guardar, seleccionar, modificar y eliminar.
- Servicios: guardar, seleccionar, modificar y eliminar.
- Horarios y citas: ingresar los ID de cliente, barbero y servicio, fecha `AAAA-MM-DD`, hora `HH:MM` y estado.

Para registrar una cita primero deben existir el cliente, el barbero y el servicio. Un barbero no puede tener dos citas en la misma fecha y hora.

## Archivos importantes

- `database/estilo_navaja.sql`: crea la base de datos y sus tablas.
- `datos/Conexion.java`: conexión a MySQL.
- `controlador/ControladorPrincipal.java`: ventanas, tablas y botones.
- `modelo/`: clases de Persona, Cliente, Barbero, Servicio y Cita.

Las pantallas FXML se mantienen dentro de `src/main/resources` y el dashboard es la vista que carga la aplicación.
