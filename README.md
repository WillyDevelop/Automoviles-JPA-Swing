# Gestión de Automóviles - WillyDevelop

Este es un proyecto educativo desarrollado en **Java** utilizando una arquitectura en capas (GUI, Lógica y Persistencia).

## Tecnologías utilizadas
* **Java Swing**: Para la interfaz de usuario.
* **JPA / Hibernate**: Para el mapeo objeto-relacional.
* **MySQL/H2**: Como motor de base de datos.
* **IntelliJ IDEA**: Entorno de desarrollo.

## Estructura del Proyecto
* `gui`: Contiene los formularios JFrame y la lógica visual.
* `logica`: Contiene las entidades y la controladora de negocio.
* `persistencia`: Gestión de la conexión a la base de datos con JPA.


* Consigna
Una tienda venta de automóviles necesita de un sistema que le permita realizar un CRUD de todos los vehículos que tiene
actualmente a la venta para luego publicarlos en un catálogo.
Realizar el modelado correspondiente de la clase Automovil teniendo en cuenta los siguientes datos: id, modelo, marca,
motor, color, patente(placa), cantidadPuertas.
Realizar los métodos necesarios para permitir las operaciones CRUD de cada automóvil.
IMPORTANTE: Respetar el modelo de capas, separando la responsabilidad de cada una de ellas: lógica, interfaz gráfica (en caso de realizarla) y persistencia.
