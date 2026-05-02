# CRUD_KDElectronics

Este proyecto fue desarrollado en Java utilizando Apache NetBeans, programación orientada a objetos y conexión a base de datos mediante JDBC. Su propósito es gestionar los productos de la empresa KD-Electronics a través de un sistema CRUD.

## Descripción del proyecto

El sistema permite realizar las operaciones básicas de un CRUD sobre el módulo de productos, incluyendo:

- Registrar nuevos productos
- Consultar productos por código
- Actualizar la información de un producto
- Eliminar productos de forma lógica, cambiando su estado a inactivo en lugar de borrarlos físicamente

## Datos del producto

Cada producto contiene la siguiente información:

- Código del producto
- Nombre
- Descripción
- Precio base
- Precio de venta
- Categoría
- Cantidad disponible
- Estado

## Tecnologías utilizadas

- Java
- Apache NetBeans
- MySQL
- JDBC
- Maven

## Estructura del proyecto

El proyecto se encuentra organizado en paquetes para facilitar su comprensión y mantenimiento:

- `conexion`: contiene la clase de conexión a la base de datos
- `modelo`: contiene la clase Producto
- `dao`: contiene la lógica de acceso a datos
- `principal`: contiene la clase principal para ejecutar el programa

## Base de datos

La base de datos utilizada se llama:

`kd_electronics`

Y la tabla principal es:

`productos`

## Funcionalidades implementadas

- Create: registrar productos
- Read: consultar productos por código
- Update: actualizar todos los campos excepto el código del producto
- Delete lógico: cambiar el estado del producto a inactivo

## Autor

Jairo Suarez Landinez