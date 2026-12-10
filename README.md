# INVENTRA - Sistema de Gestión de Inventario

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## Descripción del proyecto

INVENTRA es un sistema de gestión de inventario que desarrollé como proyecto final de la asignatura Programación 1.

El objetivo de este proyecto es facilitar el manejo de los productos de un almacén, permitiendo registrar, consultar, actualizar y eliminar productos. También cuenta con un apartado para el registro y la gestión de usuarios.

## Funcionalidades

- Inicio de sesión.
- Registro y gestión de usuarios.
- Registro de nuevos productos.
- Búsqueda de productos.
- Actualización y eliminación de productos.
- Visualización de las estadísticas del inventario.
- Validación de los datos ingresados.
- Cierre de sesión.

## Tecnologías utilizadas

- Java
- Java Swing
- MySQL
- Maven
- Eclipse IDE
- Git y GitHub

## Programación orientada a objetos

Durante el desarrollo del proyecto se aplicaron los conocimientos adquiridos en clase sobre los cuatro pilares de la programación orientada a objetos: abstracción, encapsulamiento, herencia y polimorfismo.

También se utilizaron los patrones de diseño Singleton y DAO para organizar el código y manejar la conexión con la base de datos.

## Conexión a la base de datos

El sistema utiliza una base de datos remota MySQL con conexión segura mediante SSL.

Los datos de conexión se manejan mediante variables de entorno para evitar que las credenciales estén expuestas en el código.

En el archivo .env.example se encuentran los nombres de las variables necesarias:

- INVENTRA_DB_URL
- INVENTRA_DB_USER
- INVENTRA_DB_PASSWORD

Este archivo es una plantilla y no contiene las credenciales reales.

## Cómo ejecutar el proyecto

1. Descargar o clonar el repositorio.
2. Importar el proyecto en Eclipse como un proyecto Maven.
3. Actualizar las dependencias de Maven.
4. Configurar las variables de entorno en Run Configurations, dentro de la pestaña Environment, con los datos de conexión autorizados.
5. Verificar que el certificado ca.pem corresponda al servidor.
6. Ejecutar la clase Main.java.


## Desarrollado por

## Desarrollado por

- Nombre: Chris Lauri Marte Beltrán
- Matrícula: 2025-1113
- Carrera: Desarrollo de Software
- Asignatura: Programación 1
- Profesor: Kelyn Tejada Belliard
- Institución: Instituto Tecnológico de las Américas (ITLA)

Proyecto final individual - 2026.


