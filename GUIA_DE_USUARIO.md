# Guía de Usuario — Centro de Adopción v2.0

## Tabla de Contenidos

1. [Introducción](#introducción)
2. [Requisitos y Ejecución](#requisitos-y-ejecución)
3. [Arquitectura del Sistema](#arquitectura-del-sistema)
4. [Pantalla Principal](#pantalla-principal)
5. [Rescatar Mascota](#rescatar-mascota)
6. [Adoptar Mascota](#adoptar-mascota)
7. [Registrar Cliente](#registrar-cliente)
8. [Gestión de Guardería](#gestión-de-guardería)
9. [Interactuar con Mascota](#interactuar-con-mascota)
10. [Cambiar Nombre de Mascota](#cambiar-nombre-de-mascota)
11. [Ver Adopciones](#ver-adopciones)
12. [Guardar y Salir](#guardar-y-salir)
13. [Filtro por Tipo de Mascota](#filtro-por-tipo-de-mascota)
14. [Persistencia de Datos](#persistencia-de-datos)
15. [Validaciones del Sistema](#validaciones-del-sistema)

---

## Introducción

**Centro de Adopción v2.0** es una aplicación de escritorio desarrollada en JavaFX 17 que permite gestionar un centro de adopción de mascotas (perros y gatos). El sistema cubre el ciclo de vida completo de una mascota: desde el rescate, pasando por la interacción diaria y la guardería, hasta su adopción por un cliente registrado.

![Diagrama de Casos de Uso](diagramas/02_use_case_diagram.png)

> *La imagen superior muestra todos los casos de uso disponibles para el Administrador del sistema.*

---

## Requisitos y Ejecución

### Requisitos
- **Java 17** o superior
- **Maven 3.9+** (para compilación)
- **JavaFX 17** SDK configurado

### Ejecución

```bash
# Desde la raíz del proyecto con Maven
mvn clean javafx:run

# O directamente si ya está compilado
mvn javafx:run
```

La aplicación abrirá una ventana de **640x480** con el título **"Centro de Adopción v2.0"**.

---

## Arquitectura del Sistema

La aplicación sigue el patrón **MVC (Modelo-Vista-Controlador)**:

![Diagrama de Componentes](diagramas/05_component_diagram.png)

- **Modelo:** `Mascota` (abstracta), `Perro`, `Gato`, `Persona`, `CentroAdopcion`
- **Vista:** 8 archivos FXML
- **Controlador:** 7 controladores Java + `MainController`
- **Persistencia:** Serialización Java a archivos binarios (`adopcion.bin`, `clientes.bin`)

![Diagrama de Clases](diagramas/01_class_diagram.png)

> *El diagrama de clases muestra la herencia (Mascota ← Perro/Gato) y las asociaciones bidireccionales entre Persona y Mascota.*

---

## Pantalla Principal

Al iniciar la aplicación se presenta la pantalla principal con los siguientes elementos:

### Tabla de Mascotas

| Columna | Descripción |
|---------|-------------|
| **Nombre** | Nombre de la mascota |
| **Tipo** | "Perro" o "Gato" |
| **Raza** | Raza de la mascota |
| **Peso** | Peso en kilogramos |
| **Edad** | Edad calculada en años |

### Botones de Acción

| Botón | Función |
|-------|---------|
| **Rescatar** | Abre el formulario para registrar una nueva mascota rescatada |
| **Adoptar** | Abre el diálogo para asignar una mascota a un cliente |
| **Guardería** | Gestiona el servicio de guardería (dejar/recoger mascotas) |
| **Interactuar** | Permite jugar/interactuar con una mascota |
| **Cambiar Nombre** | Modifica el nombre de una mascota adoptada |
| **Ver Adopciones** | Muestra el historial de clientes y sus mascotas adoptadas |
| **Guardar y Salir** | Guarda los datos y cierra la aplicación |

### Elementos Informativos

- **Ganancias:** Label verde que muestra el total acumulado ($10 por interacción y adopción)
- **Filtro por Tipo:** ComboBox con opciones "Todos", "Perro", "Gato"
- **Contador:** Label que muestra el total de mascotas filtradas en la tabla

---

## Rescatar Mascota

Acción: Click en **"Rescatar"**

![Diagrama de Secuencia - Adopción](diagramas/03_sequence_adoptar.png)

> *Aunque el diagrama muestra el flujo de adopción, el primer paso necesario para adoptar es rescatar. Sin mascotas rescatadas, no hay adopciones posibles.*

### Formulario

| Campo | Tipo | Descripción |
|-------|------|-------------|
| **Nombre** | TextField | Nombre de la mascota |
| **Raza** | TextField | Raza de la mascota |
| **Peso** | TextField | Peso en kg (debe ser > 0) |
| **Fecha de Nacimiento** | DatePicker | Fecha de nacimiento (no futura, máx. 30 años) |
| **Tipo** | ComboBox | Seleccionar "Perro" o "Gato" |

### Comportamiento

1. Complete todos los campos del formulario
2. Click en **"Guardar"**:
   - Si es **Perro**: se crea con estado inicial `limpio = false`
   - Si es **Gato**: se crea con estado inicial `uñasLargas = true`
   - La mascota se añade a la lista de **internos** (disponibles para adopción)
3. La tabla principal se actualiza automáticamente
4. Click en **"Cancelar"** cierra el diálogo sin guardar

### Validaciones

- Todos los campos son obligatorios
- El peso debe ser un número mayor a 0
- La fecha de nacimiento no puede ser posterior a la fecha actual
- La edad de la mascota no puede exceder 30 años

---

## Adoptar Mascota

Acción: Click en **"Adoptar"**

Este es el flujo principal del sistema. El diagrama de secuencia muestra paso a paso cómo interactúan los objetos internamente:

![Diagrama de Secuencia - Adopción](diagramas/03_sequence_adoptar.png)

### Interfaz

La pantalla de adopción tiene dos secciones:

**Panel izquierdo:**
- **ComboBox de Dueños:** Lista todos los clientes registrados en formato `Nombre (Cédula)`
- **Label "Cliente: "** Muestra el nombre del cliente seleccionado
- **Botón "Nuevo Cliente":** Abre el formulario de registro de cliente

**Panel derecho:**
- **ListView de Mascotas:** Muestra solo las mascotas disponibles con **edad mayor a 1 año**
- **Botón "Adoptar":** Confirma la adopción
- **Botón "Cancelar":** Cierra el diálogo

### Pasos para Adoptar

1. **Seleccione un dueño** del ComboBox (o registre uno nuevo con "Nuevo Cliente")
2. **Seleccione una mascota** de la lista (solo aparecen mascotas > 1 año)
3. Click en **"Adoptar"**
4. Se muestra una alerta de confirmación
5. La mascota desaparece de la tabla principal (ya no está en "internos")

### ¿Qué sucede internamente?

1. Se vincula la mascota con el dueño (`mascota.setDueno(persona)`)
2. Se añade la mascota a la lista `mascotas` del cliente
3. Se elimina la mascota de la lista `internos` del centro
4. Se actualizan las ganancias (+$10)
5. La tabla principal se refresca

---

## Registrar Cliente

Acción: Click en **"Nuevo Cliente"** (desde la pantalla de Adoptar)

### Formulario

| Campo | Tipo | Descripción |
|-------|------|-------------|
| **Nombre** | TextField | Nombre completo del cliente |
| **Edad** | TextField | Edad del cliente (debe ser > 0) |
| **Residencia** | TextField | Ciudad o lugar de residencia |
| **Cédula** | TextField | Documento de identidad (exactamente 10 caracteres) |

### Validaciones

- Todos los campos son obligatorios
- El nombre no puede estar vacío ni contener solo espacios
- La edad debe ser un número entero mayor a 0
- La cédula debe tener exactamente 10 caracteres

### Notas

- Si se accede desde "Adoptar" y se proporciona una cédula predeterminada, el campo cédula se pre-llena automáticamente
- El cliente registrado queda disponible inmediatamente en el ComboBox de dueños

---

## Gestión de Guardería

Acción: Click en **"Guardería"**

![Diagrama de Estados](diagramas/04_state_mascota.png)

> *El diagrama de estados muestra cómo una mascota transita entre "Rescatado", "Guardería" y "Adoptado". La guardería es un estado intermedio tanto para mascotas del centro como para mascotas adoptadas.*

La pantalla de guardería se divide en **dos secciones**:

### Sección 1: Dejar Mascota

Permite dejar una mascota de un cliente en la guardería temporalmente.

**Pasos:**

1. **Seleccione un dueño** del ComboBox (formato: `Nombre (Cédula)`)
2. **Seleccione una mascota** del segundo ComboBox (solo se muestran las mascotas que pertenecen al dueño seleccionado)
3. Click en **"Dejar"**
4. La mascota pasa de la lista del dueño a la lista de guardería
5. Se muestra confirmación

### Sección 2: Recoger Mascota

Permite recoger una mascota que está en la guardería.

**Pasos:**

1. **Seleccione una mascota** de la lista de guardería (muestra nombre, tipo y nombre del dueño)
2. **Ingrese la cédula del dueño** en el campo de texto (deben ser 10 caracteres)
3. Click en **"Recoger"**
4. El sistema **valida que la mascota pertenezca al dueño** ingresado
5. Si la validación es correcta, la mascota regresa a la lista del dueño
6. Se muestra confirmación

### Validaciones

- Debe existir al menos un cliente registrado para dejar mascotas
- El dueño debe tener mascotas registradas para poder dejar alguna
- Para recoger: la cédula debe ser válida (10 caracteres) y el cliente debe existir
- **Validación de pertenencia:** No se puede recoger una mascota que no pertenece al cliente con la cédula ingresada

---

## Interactuar con Mascota

Acción: Click en **"Interactuar"**

Cada interacción genera **$10 de ganancias** para el centro de adopción.

### Interfaz

| Elemento | Descripción |
|----------|-------------|
| **ComboBox Origen** | Seleccione "Mascotas Internas" o "Mascotas en Guardería" |
| **ListView** | Lista las mascotas del origen seleccionado |
| **Label Info** | Muestra información detallada de la mascota seleccionada |
| **Panel de Botones** | Botones dinámicos según el tipo de mascota |
| **TextArea Resultado** | Muestra el resultado de la última interacción |

### Opciones para Perro

| Botón | Acción | Efecto |
|-------|--------|--------|
| **Tirar la pelota** | Jugar | El perro se ensucia (`limpio = false`) |
| **Salir al parque** | Paseo | El perro se ensucia (`limpio = false`) |
| **Jugar con otros perros** | Socializar | El perro se ensucia (`limpio = false`) |
| **Bañar** | Limpiar | El perro queda limpio (`limpio = true`) |

### Opciones para Gato

| Botón | Acción | Efecto |
|-------|--------|--------|
| **Afilar uñas** | Jugar | Las uñas crecen (`uñasLargas = true`) |
| **Acariciar** | Consolar | Sin cambio de estado |
| **Cortar uñas** | Cortar | Las uñas se acortan (`uñasLargas = false`) |

### Resultado de Interacción

Después de cada interacción, el TextArea muestra:

```
Mascota: Firulais
Acción: Tirar la pelota
Ganancias acumuladas: $50
Estado: Sucio
```

### Flujo de Uso

1. Seleccione el **origen** (Internas o Guardería)
2. Seleccione una **mascota** de la lista
3. Los botones de interacción aparecen automáticamente según el tipo
4. Click en la **acción deseada**
5. Consulte el resultado en el TextArea
6. Puede realizar múltiples interacciones antes de cerrar

---

## Cambiar Nombre de Mascota

Acción: Click en **"Cambiar Nombre"**

Este formulario sigue un **flujo de 3 pasos** con activación progresiva de campos:

### Pasos

1. **Seleccione un dueño** del ComboBox
   - Se muestra el label "Dueño: [nombre]"
   - Se habilita el ComboBox de mascotas

2. **Seleccione una mascota** del segundo ComboBox
   - Se muestran solo las mascotas que pertenecen al dueño
   - Se habilita el campo de nuevo nombre

3. **Ingrese el nuevo nombre** en el TextField
   - Se habilita el botón "Cambiar"

4. Click en **"Cambiar"**
   - Se muestra confirmación con el nombre anterior y el nuevo
   - Se cierra el diálogo
   - La tabla principal se actualiza

### Validaciones

- Debe seleccionar un dueño
- Debe seleccionar una mascota
- El nuevo nombre no puede estar vacío

---

## Ver Adopciones

Acción: Click en **"Ver Adopciones"**

Muestra un historial completo de clientes y sus mascotas adoptadas en formato de **tabla maestra-detalle**.

### Tabla Superior: Clientes

| Columna | Descripción |
|---------|-------------|
| **Nombre** | Nombre del cliente |
| **Cédula** | Documento de identidad |
| **Residencia** | Ciudad de residencia |
| **Edad** | Edad del cliente |
| **Mascotas** | Número de mascotas adoptadas |

### Tabla Inferior: Mascotas Adoptadas

Se llena automáticamente al seleccionar un cliente en la tabla superior.

| Columna | Descripción |
|---------|-------------|
| **Nombre** | Nombre de la mascota |
| **Tipo** | "Perro" o "Gato" |
| **Raza** | Raza de la mascota |
| **Peso** | Peso en kg |
| **Edad** | Edad en años |

### Uso

1. La tabla de clientes se carga con todos los registrados
2. **Seleccione un cliente** haciendo click en una fila
3. La tabla inferior muestra todas las mascotas adoptadas por ese cliente
4. Click en **"Cerrar"** para volver a la pantalla principal

---

## Guardar y Salir

Acción: Click en **"Guardar y Salir"**

### Proceso de Guardado

1. Se serializa la lista de **mascotas internas** (`centroDeAdopcion.getInternos()`) al archivo `adopcion.bin`
2. Se serializa la lista de **clientes** (`centroDeAdopcion.getClientes()`) al archivo `clientes.bin`
3. Se cierra la aplicación

### Archivos Generados

| Archivo | Contenido |
|---------|-----------|
| `adopcion.bin` | Lista de mascotas disponibles para adopción (ArrayList\<Mascota\>) |
| `clientes.bin` | Lista de clientes registrados (ArrayList\<Persona\>) |

### Notas Importantes

- Los datos de **mascotas en guardería** NO se guardan directamente. Se mantienen vinculadas a sus dueños a través de la referencia bidireccional
- Las **ganancias** se pierden al cerrar (no se persisten)
- Al iniciar, la aplicación intenta cargar ambos archivos. Si no existen, comienza con listas vacías

---

## Filtro por Tipo de Mascota

Ubicado en la esquina superior izquierda de la pantalla principal.

### Opciones

| Filtro | Resultado |
|--------|-----------|
| **Todos** | Muestra todas las mascotas internas |
| **Perro** | Muestra solo perros (usa `instanceof Perro`) |
| **Gato** | Muestra solo gatos (usa `instanceof Gato`) |

### Comportamiento

- El filtro se aplica en **tiempo real** al cambiar la selección
- El **contador** (`Total: X`) se actualiza automáticamente
- Por defecto se selecciona "Todos" al iniciar

---

## Persistencia de Datos

### Ciclo de Vida de los Datos

```
┌─────────────┐    ┌──────────────────┐    ┌──────────────┐
│   Inicio    │───>│ Cargar .bin files│───>│  Pantalla    │
│   de App    │    │ (si existen)     │    │  Principal   │
└─────────────┘    └──────────────────┘    └──────────────┘
                                                   │
                                                   ▼
                                           ┌──────────────┐
                                           │  Operaciones │
                                           │  del usuario │
                                           └──────────────┘
                                                   │
                                                   ▼
                                           ┌──────────────┐
                                           │"Guardar y    │
                                           │ Salir" click  │
                                           └──────────────┘
                                                   │
                          ┌────────────────────────┼────────────────────────┐
                          ▼                                                ▼
                   ┌──────────────┐                              ┌──────────────┐
                   │ internos ───>│                              │clientes ────>│
                   │  adopcion.bin│                              │ clientes.bin │
                   └──────────────┘                              └──────────────┘
```

### Carga al Inicio

- La aplicación busca `adopcion.bin` y `clientes.bin` en el directorio de trabajo
- Si los archivos existen, se deserializan y se cargan las listas
- Si no existen (primera ejecución), se inicia con listas vacías sin error

### Guardado al Salir

- Solo se ejecuta al hacer click en **"Guardar y Salir"**
- No hay auto-guardado durante las operaciones
- Si la aplicación se cierra sin guardar, todos los cambios se pierden

---

## Validaciones del Sistema

### Resumen de Validaciones por Funcionalidad

| Función | Validación | Regla |
|---------|-----------|-------|
| **Rescatar** | Campos vacíos | Todos obligatorios |
| **Rescatar** | Peso | Número > 0 |
| **Rescatar** | Fecha nacimiento | No futura |
| **Rescatar** | Edad mascota | ≤ 30 años |
| **Adoptar** | Dueño seleccionado | Obligatorio |
| **Adoptar** | Mascota seleccionada | Obligatorio |
| **Registrar** | Campos vacíos | Todos obligatorios |
| **Registrar** | Nombre | No vacío (ni solo espacios) |
| **Registrar** | Edad | Número entero > 0 |
| **Registrar** | Cédula | Exactamente 10 caracteres |
| **Guardería - Dejar** | Dueño | Debe existir |
| **Guardería - Dejar** | Mascota | Debe pertenecer al dueño |
| **Guardería - Recoger** | Cédula | 10 caracteres, cliente existente |
| **Guardería - Recoger** | Pertenencia | Mascota debe pertenecer al cliente |
| **Cambiar Nombre** | Dueño | Obligatorio |
| **Cambiar Nombre** | Mascota | Obligatoria |
| **Cambiar Nombre** | Nuevo nombre | No vacío |

---

## Apéndice: Diagramas de Referencia

Todos los diagramas del proyecto se encuentran en la carpeta `diagramas/`:

| Archivo | Descripción |
|---------|-------------|
| [01_class_diagram.png](diagramas/01_class_diagram.png) | Diagrama de Clases completo (modelos + controladores) |
| [02_use_case_diagram.png](diagramas/02_use_case_diagram.png) | Diagrama de Casos de Uso |
| [03_sequence_adoptar.png](diagramas/03_sequence_adoptar.png) | Diagrama de Secuencia - Flujo de Adopción |
| [04_state_mascota.png](diagramas/04_state_mascota.png) | Diagrama de Estados - Ciclo de vida de Mascota |
| [05_component_diagram.png](diagramas/05_component_diagram.png) | Diagrama de Componentes - Arquitectura MVC |
