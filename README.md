# 📦 CasoAlmacen — Guía de conexión SQL Server (Windows y Linux)

> Proyecto: `CasoAlmacen`  
> Lenguaje: Java (NetBeans + ANT)  
> Base de datos: SQL Server

Este README deja el proyecto listo para conectarse de forma **portable** (Windows/Linux) sin depender de credenciales hardcodeadas.

---

## ✅ Requisitos

1. JDK 11 o superior.
2. NetBeans (si trabajarás con interfaz gráfica del proyecto).
3. Driver JDBC de SQL Server (ejemplo: `mssql-jdbc-8.2.2.jre11.jar` o versión compatible con tu JDK).
4. Instancia de SQL Server accesible (local o remota).

---

## 1) Agregar el driver JDBC

En NetBeans:

1. Clic derecho en el proyecto → `Properties`.
2. `Libraries` → pestaña `Compile`.
3. `Add JAR/Folder...` y selecciona el `.jar` del driver.

> Recomendación: evita rutas personales fijas en documentación (ej. `C:\Users\...`) para que el proyecto sea multiplataforma.

---

## 2) Configuración por variables de entorno

La clase `Modelo.Conexion` ahora toma los datos desde variables de entorno (o propiedades `-D`) y usa valores por defecto solo si no existen.

Variables soportadas:

- `DB_HOST` (default: `localhost`)
- `DB_PORT` (default: `1433`)
- `DB_NAME` (default: `Inventario`)
- `DB_USER` (default: `Sofia sa`)
- `DB_PASSWORD` (default: `1234567`)
- `DB_ENCRYPT` (default: `true`)
- `DB_TRUST_SERVER_CERTIFICATE` (default: `true`)

---

## 3) Ejemplo en Windows (PowerShell)

```powershell
$env:DB_HOST = "localhost"
$env:DB_PORT = "1433"
$env:DB_NAME = "Inventario"
$env:DB_USER = "tu_usuario"
$env:DB_PASSWORD = "tu_password"
$env:DB_ENCRYPT = "true"
$env:DB_TRUST_SERVER_CERTIFICATE = "true"
```

Si luego abres NetBeans desde esa misma terminal, heredará esas variables.

---

## 4) Ejemplo en Linux/macOS (bash/zsh)

```bash
export DB_HOST="localhost"
export DB_PORT="1433"
export DB_NAME="Inventario"
export DB_USER="tu_usuario"
export DB_PASSWORD="tu_password"
export DB_ENCRYPT="true"
export DB_TRUST_SERVER_CERTIFICATE="true"
```

Opcional (persistente): agregar esas líneas en `~/.bashrc` o `~/.zshrc`.

---

## 5) Alternativa: propiedades Java con `-D`

También puedes pasar configuración al iniciar Java:

```bash
java -DDB_HOST=localhost -DDB_PORT=1433 -DDB_NAME=Inventario -DDB_USER=tu_usuario -DDB_PASSWORD=tu_password -jar tu_app.jar
```

---

## 6) Verificación rápida

1. Inicia la app.
2. En `VentanaPrincipal`, presiona **Conectar**.
3. Si la conexión es correcta, abre la ventana de inventario.

---

## 🛠 Problemas comunes

- **Driver no encontrado / errores de clase JDBC**: verifica que el `.jar` esté agregado en `Libraries`.
- **Login failed for user**: revisa `DB_USER` y `DB_PASSWORD`.
- **No se puede conectar al servidor**: revisa `DB_HOST`, `DB_PORT`, firewall y que SQL Server esté activo.

---

## 👨‍💻 Proyecto

Repositorio del proyecto del curso de Programación Orientada a Objetos (P.O.O), con mejoras de portabilidad y configuración para uso en CV.
