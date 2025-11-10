# Proyecto Académico: Java + JDBC + SQLite

Este es un proyecto educativo que demuestra el uso de Java con JDBC para realizar operaciones CRUD (Create, Read, Update, Delete) en una base de datos SQLite.

## 📋 Descripción

Sistema de gestión de estudiantes con **interfaz gráfica (GUI) y consola** que permite:
- ✅ Crear nuevos estudiantes
- ✅ Listar todos los estudiantes en una tabla visual
- ✅ Buscar estudiantes por ID
- ✅ Actualizar información de estudiantes
- ✅ Eliminar estudiantes con confirmación
- ✅ Ver estadísticas
- ✅ Interfaz moderna con Swing (Java GUI)

## 🏗️ Estructura del Proyecto

```
.
├── src/
│   ├── Main.java              # Clase principal con menú de consola
│   ├── MainGUI.java           # Interfaz gráfica con Swing
│   ├── Estudiante.java        # Modelo de datos (POJO)
│   ├── EstudianteDAO.java     # Data Access Object - Operaciones CRUD
│   └── DatabaseConnection.java # Gestión de conexión a BD (Singleton)
├── lib/
│   ├── sqlite-jdbc-3.44.1.0.jar # Driver JDBC de SQLite
│   ├── slf4j-api-2.0.9.jar      # API de logging (requerida por SQLite JDBC)
│   └── slf4j-simple-2.0.9.jar   # Implementación simple de logging
├── bin/                        # Archivos compilados (.class)
├── estudiantes.db             # Base de datos SQLite (se crea automáticamente)
└── run.sh                     # Script para compilar y ejecutar
```

## 🛠️ Tecnologías Utilizadas

- **Java**: Lenguaje de programación
- **JDBC**: API de Java para conectar con bases de datos
- **SQLite**: Base de datos relacional embebida
- **PreparedStatement**: Para prevenir inyección SQL
- **Patrón DAO**: Para separar la lógica de acceso a datos
- **Patrón Singleton**: Para gestionar la conexión a la base de datos

## 🚀 Cómo Ejecutar

### Opción 1: Interfaz Gráfica (GUI) - Recomendado
```bash
./run.sh
```
La aplicación se abrirá en una ventana con interfaz gráfica moderna usando VNC.

### Opción 2: Modo Consola
Cambia `MainGUI` por `Main` en run.sh y ejecuta:
```bash
./run.sh
```

### Opción 3: Manual
```bash
# Compilar
javac -cp ".:lib/sqlite-jdbc-3.44.1.0.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" -d bin src/*.java

# Ejecutar
java -cp "bin:lib/sqlite-jdbc-3.44.1.0.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" Main
```

## 📊 Características Técnicas

### 1. Conexión a Base de Datos (DatabaseConnection.java)
- Implementa el patrón Singleton
- Crea automáticamente la tabla si no existe
- Gestiona el ciclo de vida de la conexión

### 2. Modelo de Datos (Estudiante.java)
- POJO (Plain Old Java Object)
- Atributos: id, nombre, apellido, edad, carrera
- Getters/Setters y método toString()

### 3. Capa de Acceso a Datos (EstudianteDAO.java)
- **CREATE**: Insertar estudiantes usando PreparedStatement
- **READ**: Obtener todos los estudiantes o buscar por ID
- **UPDATE**: Actualizar datos de estudiantes existentes
- **DELETE**: Eliminar estudiantes de la base de datos
- Métodos adicionales como contar estudiantes

### 4. Interfaz de Usuario
**MainGUI.java** - Interfaz Gráfica (Swing):
- Tabla visual para mostrar estudiantes
- Formularios con validación
- Botones para todas las operaciones CRUD
- Diálogos de confirmación y mensajes informativos
- Búsqueda interactiva
- Diseño moderno con colores y formato

**Main.java** - Interfaz de Consola:
- Menú interactivo en terminal
- Validación de entrada del usuario
- Confirmación para operaciones destructivas
- Mensajes claros y formateo visual

## 🎓 Conceptos Enseñados

1. **Conexión JDBC**: Cómo establecer conexión con una base de datos
2. **SQL Dinámico**: Uso de PreparedStatement para consultas parametrizadas
3. **Seguridad**: Prevención de inyección SQL
4. **Patrones de Diseño**: 
   - DAO (Data Access Object)
   - Singleton (para conexión)
5. **Manejo de Recursos**: Try-with-resources para cerrar conexiones
6. **Manejo de Excepciones**: Captura y gestión de SQLException
7. **CRUD Completo**: Todas las operaciones básicas de base de datos

## 📝 Esquema de Base de Datos

```sql
CREATE TABLE estudiantes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    apellido TEXT NOT NULL,
    edad INTEGER NOT NULL,
    carrera TEXT NOT NULL
);
```

## 💡 Ejemplo de Uso

```
MENÚ PRINCIPAL
=============================================
1. Crear nuevo estudiante (CREATE)
2. Listar todos los estudiantes (READ)
3. Buscar estudiante por ID (READ)
4. Actualizar estudiante (UPDATE)
5. Eliminar estudiante (DELETE)
6. Mostrar estadísticas
0. Salir
=============================================
Seleccione una opción: 1

--- CREAR NUEVO ESTUDIANTE ---
Nombre: Juan
Apellido: Pérez
Edad: 20
Carrera: Ingeniería en Sistemas
✓ Estudiante creado exitosamente
```

## 🔒 Buenas Prácticas Implementadas

- ✅ Uso de PreparedStatement para evitar inyección SQL
- ✅ Try-with-resources para gestión automática de recursos
- ✅ Separación de responsabilidades (MVC simplificado)
- ✅ Código comentado y documentado
- ✅ Manejo adecuado de excepciones
- ✅ Validación de datos
- ✅ Mensajes informativos al usuario

## 📚 Recursos para Estudiantes

### Documentación Oficial
- [Java JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
- [PreparedStatement](https://docs.oracle.com/javase/8/docs/api/java/sql/PreparedStatement.html)

### Conceptos Clave
1. **JDBC**: Java Database Connectivity
2. **DAO**: Data Access Object Pattern
3. **CRUD**: Create, Read, Update, Delete
4. **PreparedStatement**: Consultas SQL parametrizadas
5. **ResultSet**: Conjunto de resultados de una consulta

## 🎯 Objetivos de Aprendizaje

Al estudiar este proyecto, los alumnos aprenderán a:
1. Conectar una aplicación Java a una base de datos
2. Ejecutar consultas SQL desde Java
3. Implementar operaciones CRUD completas
4. Usar PreparedStatement de forma segura
5. Aplicar patrones de diseño básicos
6. Manejar excepciones en aplicaciones de base de datos
7. Estructurar un proyecto Java correctamente

---

**Proyecto Académico - Desarrollado con fines educativos**
