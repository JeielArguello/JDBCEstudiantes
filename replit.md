# Proyecto Java + JDBC + SQLite

## 📌 Información General
- **Tipo de Proyecto**: Aplicación Java con interfaz gráfica (GUI) y consola
- **Propósito**: Proyecto académico para enseñar CRUD con JDBC y SQLite
- **Lenguaje**: Java (GraalVM 22.3)
- **Interfaz**: Swing (GUI) con VNC + Consola
- **Base de Datos**: SQLite
- **Última actualización**: 6 de noviembre de 2025

## 🏗️ Arquitectura del Proyecto

### Estructura de Archivos
```
├── src/
│   ├── Main.java              # Clase principal con menú de consola
│   ├── MainGUI.java           # Interfaz gráfica con Swing (VNC)
│   ├── Estudiante.java        # Modelo de datos (POJO)
│   ├── EstudianteDAO.java     # Data Access Object con operaciones CRUD
│   └── DatabaseConnection.java # Singleton para gestión de conexión
├── lib/
│   └── sqlite-jdbc-3.44.1.0.jar # Driver JDBC de SQLite
├── bin/                        # Archivos compilados
├── estudiantes.db             # Base de datos SQLite (generada automáticamente)
├── run.sh                     # Script de compilación y ejecución
└── README.md                  # Documentación completa
```

### Componentes Principales

1. **DatabaseConnection.java**: Gestiona la conexión a SQLite usando patrón Singleton
2. **Estudiante.java**: Clase modelo que representa un estudiante
3. **EstudianteDAO.java**: Implementa todas las operaciones CRUD
4. **Main.java**: Interfaz de usuario con menú interactivo

## 🔧 Configuración Técnica

### Workflow Configurado
- **Nombre**: Java JDBC App
- **Comando**: `bash run.sh`
- **Tipo**: VNC (Visual Desktop - Interfaz Gráfica)
- **Nota**: Para usar la versión de consola, cambiar MainGUI por Main en run.sh

### Dependencias
- Java GraalVM 22.3
- SQLite JDBC Driver 3.44.1.0

### Base de Datos
- **Archivo**: `estudiantes.db` (se crea automáticamente al ejecutar)
- **Tabla**: `estudiantes`
- **Campos**: id, nombre, apellido, edad, carrera

## 📚 Conceptos Demostrados

- Conexión JDBC a SQLite
- Operaciones CRUD completas (Create, Read, Update, Delete)
- PreparedStatement para prevenir inyección SQL
- Patrón DAO (Data Access Object)
- Patrón Singleton
- Try-with-resources para gestión de recursos
- Manejo de excepciones SQL

## 🚀 Cómo Ejecutar

El proyecto se ejecuta automáticamente con el workflow configurado. También puede ejecutarse manualmente:

```bash
./run.sh
```

## 💡 Notas para Desarrollo Futuro

### Posibles Mejoras
- Agregar interfaz gráfica (JavaFX o Swing)
- Implementar búsquedas y filtros avanzados
- Agregar validación de datos más robusta
- Implementar transacciones
- Exportar datos a CSV o JSON

### Preferencias del Usuario
- Proyecto enfocado en claridad y fines didácticos
- Código bien comentado para estudiantes
- Ejemplos claros de cada operación CRUD
- Interfaz simple de consola con menú interactivo

## 📝 Cambios Recientes

**6 de noviembre de 2025**
- ✨ Nueva interfaz gráfica con Swing (MainGUI.java)
- Tabla visual para mostrar estudiantes
- Formularios con validación en tiempo real
- Diálogos de confirmación y mensajes informativos
- Configuración de VNC para ejecutar GUI en navegador
- Instalación de dependencias X11 para soporte gráfico
- Actualización de documentación

**3 de noviembre de 2025**
- Creación inicial del proyecto
- Implementación completa de CRUD con JDBC y SQLite
- Configuración de workflow para compilación y ejecución
- Documentación completa en README.md
- Código comentado para fines educativos
