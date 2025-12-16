# 📚 Sistema de Gestión Bibliotecaria (SGB)

Sistema de escritorio robusto desarrollado en **Java** para la automatización de procesos internos de una biblioteca. Permite la administración eficiente de clientes, inventario de libros, control de préstamos y gestión de multas mediante una interfaz gráfica moderna e intuitiva.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)

## 🏗️ Arquitectura del Sistema

El proyecto sigue el patrón de arquitectura **MVC (Modelo-Vista-Controlador)** para garantizar la separación de responsabilidades, la escalabilidad y la facilidad de mantenimiento.

### 📂 Estructura de Paquetes
* **`sistemabiblioteca.modelo` (Modelo):** Contiene los POJOs (Plain Old Java Objects) que representan las entidades del negocio (`Cliente`, `Libro`, `Prestamo`, `Multa`, `Usuario`).
* **`sistemabiblioteca.dato` (Persistencia/DAO):** Capa de acceso a datos. Gestiona las consultas SQL, conexiones y transacciones con la base de datos (`DaoCliente`, `DaoPrestamo`, etc.).
* **`sistemabiblioteca.controlador` (Controlador):** Contiene la lógica de negocio, validaciones de entrada y la comunicación entre la Vista y el Modelo (`CtrPrestamo`, `CtrCliente`, `Validacion`).
* **`sistemabiblioteca.vista` (Vista):** Interfaz gráfica de usuario construida con **Swing**, utilizando paneles (`JPanel`) gestionados por un menú principal (`JFrame`).

---

## 📦 Módulos Principales

### 1. 🔐 Autenticación y Usuarios
* **Login Seguro:** Acceso restringido mediante credenciales (Username/Password).
* **Gestión de Perfil:** Posibilidad de actualizar credenciales de usuario administrador.

### 2. 👥 Módulo de Clientes
* **CRUD Completo:** Registro, edición y listado de clientes.
* **Baja Lógica (Papelera):** Los clientes no se eliminan físicamente, sino que cambian de estado a "Inactivo", permitiendo su restauración futura y manteniendo la integridad histórica de los préstamos.
* **Validaciones:** Control de duplicidad de cédula y formato de datos.

### 3. 📖 Módulo de Libros
* **Inventario:** Gestión de títulos, autores, editoriales y categorías.
* **Control de Stock:** Visualización en tiempo real de las copias disponibles y totales.
* **Búsqueda Avanzada:** Filtros dinámicos por nombre, autor o categoría.

### 4. 🔄 Módulo de Préstamos (Core)
* **Carrito de Préstamos:** Permite agregar múltiples libros a una transacción.
* **Transacciones ACID:** El registro de préstamos utiliza transacciones de base de datos (`commit`/`rollback`) para asegurar que el inventario se descuente solo si el préstamo se crea correctamente.
* **Validaciones de Negocio:**
    * Verificación de stock disponible.
    * Validación de clientes activos.
    * Restricción de fechas de vencimiento lógicas.
* **Devolución:** Proceso de finalización de préstamo que libera el stock y verifica el estado de entrega.

### 5. ⚠️ Módulo de Multas
* **Generación:** Registro de sanciones monetarias por retrasos o daños.
* **Estados:** Control del ciclo de vida de la multa (Pendiente, Pagada, Anulada).
* **Reportes:** Visualización histórica de infracciones por cliente.

---

## 🛠️ Tecnologías y Librerías

* **Lenguaje:** Java (JDK 11+).
* **Base de Datos:** MySQL 8.0.
* **Interfaz Gráfica (GUI):** Java Swing.
* **Look and Feel:** [FlatLaf](https://www.formdev.com/flatlaf/) (Temas IntelliJ y Darcula) para una apariencia moderna y soporte de modo oscuro.
* **Componentes Extra:** `JCalendar` (JDateChooser) para selección de fechas.
* **Testing:** JUnit 4 para pruebas unitarias de la lógica de negocio.

---

## 🚀 Instalación y Despliegue

1.  **Base de Datos:**
    * Crear una base de datos en MySQL llamada `sistema_biblioteca`.
    * Ejecutar el script SQL proporcionado en `/db/script.sql` (asegúrate de crear las tablas `cliente`, `libro`, `prestamo`, `prestamo_libro`, `multa`, `usuario`).

2.  **Configuración:**
    * Editar el archivo `src/sistemabiblioteca/ConexionDB.java` con tus credenciales locales:
    ```java
    private static final String DB_USER = "tu_usuario";
    private static final String DB_PASSWORD = "tu_password";
    ```

3.  **Ejecución:**
    * Abrir el proyecto en **NetBeans IDE** (o tu IDE de preferencia).
    * Compilar y ejecutar la clase principal: `sistemabiblioteca.SistemaBiblioteca`.

---

## ✅ Calidad de Software

El proyecto incluye prácticas de aseguramiento de calidad:
* **Análisis Estático:** Validación de Complejidad Ciclomática en controladores críticos.
* **Testing Unitario:** Pruebas automatizadas con JUnit para métodos de validación y cálculo.
* **Testing Dinámico:** Casos de prueba de Caja Negra (Partición de Equivalencia) para formularios de entrada.

---

### ✒️ Autores - Grupo 4
* **Chávez Jiménez Andrés Eliceo** (Líder / Préstamos)
* **Ortuño Sánchez Juliet Diocelin** (Clientes)
* **Aguilar Villafuerte Daniel Mateo** (Multas)
* **González Astudillo Adrián Enrique** (Libros)

---
© 2024 - Facultad de Ciencias Matemáticas y Físicas - Universidad de Guayaquil
