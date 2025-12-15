# Práctica 04 - Clases Abstractas, Interfaces y Manejo de Excepciones

## Objetivo
Extender la implementación de la Práctica 02 incorporando conceptos avanzados de programación orientada a objetos:
- Uso de clases abstractas para definir comportamientos generales.
- Implementación de interfaces para establecer contratos de funcionalidad.
- Manejo estructurado de excepciones para garantizar la estabilidad del programa.

## Descripción
En esta práctica se redefine la clase `Usuario` como abstracta, con atributos protegidos y validaciones estrictas en su constructor.  
Se crean las clases `Administrador` y `Empleado`, que heredan de `Usuario` e implementan el método abstracto `mostrarMenu()`.  
Además, se desarrolla la interfaz `ArregloInterface` y la clase `ManejadorLista`, que implementa dicha interfaz para gestionar listas de usuarios y tareas.  

El programa principal (`Main`) permite la interacción con el sistema, mostrando menús específicos según el rol del usuario y validando entradas como nombre y correo electrónico.

## Tecnologías utilizadas
- Java
- Eclipse IDE


## Instrucciones de ejecución
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/KevinAlanTC/Practica04.git
   ```

2. Verificar la estructura de directorios:
  ```
     Proyecto/
    ├── src/
    │   ├── Main.java
    │   ├── modulos/
    │   │   ├── Usuario.java
    │   │   ├── Administrador.java
    │   │   └── Empleado.java
    │   └── interfaces/
    │       └── ArregloInterface.java
    │   └── ManejadorLista.java
    └── README.txt
  ```

3. Compilar el proyecto desde el directorio raíz:

  ```bash
  javac -d out src/*.java src/modulos/*.java src/interfaces/*.java
  ```

4. Ejecutar el programa principal:

  ```bash
  java -cp out Main
  ```

5. Seguir las instrucciones en consola para crear usuarios y navegar por los menús.

   
