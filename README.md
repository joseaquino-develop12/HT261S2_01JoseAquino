# TechFix - Sistema de Gestión de Reparaciones (Hackathon 261-S2)

Aplicación de escritorio en **JavaFX** para gestionar solicitudes de reparación de dispositivos tecnológicos, con persistencia en **MySQL** (por ejemplo AWS RDS) usando **JDBC**.

## Stack
- Java 17, Maven
- JavaFX (FXML)
- MySQL 8.x + MySQL Connector/J
- JasperReports (reporte PDF, básico)

## Estructura del proyecto (MVC)
```
src/main/java/jose/aquino/Hackaton/
├── ProjectApplication.java      # Punto de entrada JavaFX
├── Launcher.java                # Launcher alternativo
├── controller/                  # Controladores (UI)
├── model/                       # Entidades, DAOs y servicios (POO)
└── view/                        # Clases auxiliares de capa vista
src/main/resources/
├── main-view.fxml               # Pantalla principal (menú/acciones)
├── reparacion-view.fxml         # Gestión de reparaciones
├── reporte_reparaciones.jrxml   # Plantilla reporte Jasper
└── db.properties.example        # Plantilla de credenciales (copiar a db.properties)
```

## Requisitos
- JDK 17
- Maven 3.x
- MySQL (local o RDS). Ejecutar scripts SQL incluidos.

## Configuración de base de datos
1. Ejecuta en MySQL Workbench el script **`script_base_datos.sql`** (crea BD `techfix_db`, tablas maestras y transaccional, y datos de ejemplo).
2. Copia `src/main/resources/db.properties.example` a `src/main/resources/db.properties`.
3. Edita `db.properties` (no se sube a Git):
   ```properties
   db.url=jdbc:mysql://TU_HOST:3306/techfix_db?useSSL=false&serverTimezone=UTC
   db.user=TU_USUARIO
   db.password=TU_PASSWORD
   ```

## Ejecutar la aplicación
Desde la raíz del proyecto:
```bash
mvn clean javafx:run
```

## Funcionalidades
- Pantalla principal con accesos (Gestionar reparaciones, Generar reporte PDF, Salir).
- CRUD de reparaciones (JavaFX): `TextField`, `ComboBox`, `DatePicker`, `RadioButton`, `CheckBox`, `Button`, `TableView`.
- Listado desde BD, alta con upsert de cliente, actualización y **eliminación lógica** (`eliminado_logico`).
- Reporte básico con JasperReports (requiere `reporte_reparaciones.jrxml` y datos en BD).

## Archivos SQL
- `script_base_datos.sql`: creación de tablas maestras (`cliente`, `tecnico`, `tipo_dispositivo`) y transaccional (`reparacion`) + inserts de ejemplo.
- `script_datos_ejemplo.sql`: ejemplos adicionales (si los usas por separado).

## Notas
- No subir `db.properties` ni credenciales al repositorio.
- Rama de trabajo sugerida: `develop`.
