# Gestión de Centro de Adopción de Mascotas 🐾

Este es un proyecto desarrollado en **Java** que implementa un sistema integral para la administración de un centro de bienestar animal y adopciones. El sistema permite gestionar el ciclo de vida de las mascotas desde su rescate hasta su adopción definitiva, incluyendo servicios adicionales como guardería y actividades recreativas.

## 🚀 Funcionalidades Principales

### 1. Rescate de Mascotas
Permite el ingreso de nuevos animales al sistema. Se admiten **Perros** y **Gatos**, registrando información vital como:
*   Nombre, raza y peso.
*   Fecha de nacimiento (calcula la edad automáticamente).
*   Estado de salud o historial básico.

### 2. Proceso de Adopción
Gestión segura de traspaso de mascotas a nuevos dueños:
*   **Registro de Clientes:** Vinculación de personas interesadas mediante sus datos personales y cédula.
*   **Validación de Edad:** Solo se permiten adopciones de mascotas que tengan más de **1 año** de edad.
*   **Seguimiento:** El sistema mantiene un registro de qué mascota pertenece a cada dueño.

### 3. Servicio de Guardería (Boarding)
Los dueños ya registrados pueden dejar a sus mascotas temporalmente en el centro y recogerlas posteriormente de manera segura.

### 4. Interacción y Juegos
El sistema permite interactuar con los animales en la guardería, ofreciendo actividades específicas según la especie:
*   **Perros:** Tirar la pelota, paseos al parque, jugar con otros perros o baño.
*   **Gatos:** Afilar uñas, acariciar o corte de uñas.
*   *Nota: Estas actividades generan ganancias para el centro.*

### 5. Persistencia de Datos y Logs
*   **Guardado Automático:** Toda la información de las mascotas internas se guarda en un archivo binario (`adopcion.bin`) al salir del programa.
*   **Manejo de Errores:** Se implementa un sistema de registro de excepciones en un archivo de texto (`excepciones.txt`), facilitando el debug y seguimiento de fallos técnicos.

## 🛠️ Tecnologías Utilizadas
*   **Lenguaje:** Java 17+
*   **Paradigma:** Programación Orientada a Objetos (POO).
*   **Persistencia:** Serialización de objetos en Java (`ObjectOutputStream` / `ObjectInputStream`).
*   **IDE Recomendado:** Eclipse o VS Code con Java Extension Pack.

## 📂 Estructura del Proyecto

El código se encuentra organizado en el paquete `Paquete`:

- **`Principal.java`**: Clase principal que contiene el menú interactivo y la lógica de flujo del programa.
- **`CentroAdopcion.java`**: Gestiona las listas de mascotas (internas y guardería), los clientes y las finanzas.
- **`Mascota.java`**: Clase base abstracta que define los atributos comunes de los animales.
- **`Perro.java` / `Gato.java`**: Especializaciones de `Mascota` con comportamientos propios.
- **`Persona.java`**: Representa a los adoptantes y dueños de mascotas.

## 📋 Requisitos para Ejecución
1. Tener instalado el **JDK (Java Development Kit)**.
2. Compilar los archivos en la carpeta `src`.
3. Ejecutar la clase `Principal.java`.

---
*Proyecto desarrollado con fines académicos para la práctica de estructuras de datos, POO y manejo de archivos en Java.*
