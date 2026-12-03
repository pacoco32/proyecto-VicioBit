# Proyecto-VicioBit

API REST enfocada en una tienda de videojuegos.

Proyecto en parejas del módulo Programación Web Avanzada.

- **Versión 1:** API REST sin base de datos, con almacenamiento de datos en memoria.
- **Versión 2:** incorporación de persistencia mediante Spring Data JPA, MariaDB y Lombok.

## Temática

- Tienda de videojuegos, llamada VicioBit.

## Integrantes

- Ángel Rodríguez Claver
- Francisco Manuel Cabrerizo Guerrero (Paco)

## Ramas

| Rama | Persona |
| --- | --- |
| main | Versión estable (etiquetas v1, v2...) |
| develop | Integración de las Pull Requests |
| feature/pacoDAW | Francisco Manuel |
| feature/angelDAW | Ángel |

Flujo de trabajo: cada persona hace commits solo en su rama. Al terminar una tarea se abre una Pull Request hacia develop, que revisa y aprueba la otra persona. Al terminar la versión se fusiona develop en main y se crea la etiqueta correspondiente a la versión (v1, v2...). Los mensajes de commit siguen la convención Conventional Commits (feat, fix, docs, test...).

## Nombre específico de las clases

| Clase genérica | En este proyecto |
| --- | --- |
| Producto | Videojuego |
| Categoria | Genero |

Atributos propios de la temática de los videojuegos: plataforma (PC, PS5, XBOX o SWITCH) y PEGI (3, 7, 12, 16 o 18).

Las rutas de la API mantienen el nombre genérico en el caso de los videojuegos: `/api/productos` y `/api/admin/productos`. Los géneros usan `/api/generos` y `/api/admin/generos`.

## Tecnologías

- Java 21
- Spring Boot (Spring Web y Spring Security)
- Spring Data JPA (Hibernate)
- MariaDB
- Laragon
- Lombok
- Bean Validation
- Maven
- Firebase Authentication (verificación de tokens con Firebase Admin SDK)
- Postman (colección de pruebas)

## Estructura del repositorio

```text
proyecto-VicioBit/
├── backend/            Proyecto Spring Boot (com.viciobit)
│   └── src/main/java/com/viciobit/
│       ├── config/       SecurityConfig, FirebaseConfig
│       ├── controller/   Controladores (públicos y /api/admin)
│       ├── dto/          DTOs de entrada y salida
│       ├── exception/    Excepciones propias
│       ├── model/        Modelos
│       ├── security/     Filtro de autenticación con Firebase
│       └── service/      Lógica de negocio
├── postman/            Colección de Postman
├── docs/
│   ├── api.md          Tabla de endpoints
│   └── memorias/       Memorias en PDF de cada versión
└── README.md
```

## Cómo arrancar el proyecto

### 1. Requisitos

- Java 21.
- Maven instalado, o un IDE con Maven integrado (IntelliJ IDEA, Eclipse, VS Code con las extensiones de Java).
- Laragon con MariaDB instalado.
- Una cuenta de servicio de Firebase (archivo JSON). Se facilita en la entrega de Moodle y no se sube al repositorio.

### 2. Configuración (application.properties)

El archivo `backend/src/main/resources/application.properties` está incluido en el repositorio y no contiene ningún secreto. Estas son sus propiedades:

```properties
spring.application.name=viciobit

# Muestra el mensaje de error personalizado en el JSON
spring.web.error.include-message=always

# Correos de los usuarios administradores (separados por comas)
viciobit.admins=admin@viciobit.com,admin2@viciobit.com

# Configuración del carrito
viciobit.carrito.max-unidades-por-videojuego=10

# Configuración de los gastos de envío
viciobit.envio.coste=4.99
viciobit.envio.gratis-desde=50.00

# Conexión con MariaDB
spring.datasource.url=jdbc:mariadb://localhost:3306/viciobit?createDatabaseIfNotExist=true&connectionTimeZone=Europe/Madrid
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver

# Configuración de JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Configuración de errores
spring.mvc.problemdetails.enabled=true
server.error.include-binding-errors=always
```

`application-example.properties` se mantiene como plantilla de referencia, con las mismas propiedades y sin contraseñas.

Si el usuario de MariaDB tiene contraseña, deberá configurarse localmente en `application.properties`, sin subirla al repositorio.

No se fija ningún puerto para la API, así que la aplicación arranca en el puerto por defecto de Spring Boot (8080). Si ese puerto está ocupado, se puede cambiar al arrancar con `--server.port=XXXX`.

### 3. Credenciales de Firebase

Guardar el JSON de la cuenta de servicio fuera del repositorio y definir la variable de entorno `GOOGLE_APPLICATION_CREDENTIALS` con su ruta. Sin esta variable la aplicación no arranca.

Linux / macOS:

```bash
export GOOGLE_APPLICATION_CREDENTIALS="/ruta/a/cuenta-servicio.json"
```

Windows (PowerShell):

```powershell
$env:GOOGLE_APPLICATION_CREDENTIALS="C:\ruta\a\cuenta-servicio.json"
```

Estas variables solo valen para la terminal donde se definen, así que hay que arrancar la aplicación desde esa misma terminal. Para dejarla definida de forma permanente en Windows, se crea como variable de usuario en Variables de entorno (paso explicado en la memoria) y se reinicia el IDE o la terminal.

### 4. Preparación de la base de datos

En la segunda versión del proyecto hemos incorporado Spring Data JPA, Lombok y el driver de MariaDB para sustituir el almacenamiento de datos en memoria por una base de datos relacional.

Para gestionar la base de datos MariaDB utilizamos Laragon.

1. Abrir Laragon y pulsar "Iniciar Todo".
2. Comprobar que MariaDB está utilizando el puerto 3306.
3. Comprobar los datos de conexión en `application.properties`.
4. Si el usuario de MariaDB tiene contraseña, configurarla localmente sin subirla al repositorio.

Al ejecutar la aplicación, la base de datos `viciobit` se crea automáticamente si no existe, gracias al parámetro `createDatabaseIfNotExist=true`.

Hibernate se encarga de crear y actualizar las tablas a partir de las entidades JPA definidas en el modelo, mediante la propiedad `spring.jpa.hibernate.ddl-auto=update`.

Podemos comprobar la base de datos y sus tablas desde phpMyAdmin o HeidiSQL.

Si el puerto 3306 está ocupado por otra instalación de MySQL o MariaDB, será necesario detener dicho servidor o configurar otro puerto y modificar la URL de conexión en `application.properties`.

### 5. Ejecutar

Antes de ejecutar la aplicación, debemos comprobar que MariaDB está iniciado.

Desde la terminal (con Maven instalado):

```bash
cd backend
mvn spring-boot:run
```

Desde un IDE: ejecutar la clase `ViciobitApplication` (`backend/src/main/java/com/viciobit/ViciobitApplication.java`) con la variable `GOOGLE_APPLICATION_CREDENTIALS` definida en su configuración de ejecución:

- **IntelliJ IDEA:** Run → Edit Configurations..., seleccionar ViciobitApplication, Modify options → Environment variables y añadir `GOOGLE_APPLICATION_CREDENTIALS=/ruta/a/cuenta-servicio.json`.

- **Eclipse / Spring Tool Suite:** Run → Run Configurations..., seleccionar ViciobitApplication, pestaña Environment → New..., con nombre `GOOGLE_APPLICATION_CREDENTIALS` y como valor la ruta al JSON.

- **Visual Studio Code:** añadir la variable en `.vscode/launch.json` (este archivo no debe subirse al repositorio):

```json
{
  "type": "java",
  "name": "ViciobitApplication",
  "request": "launch",
  "mainClass": "com.viciobit.ViciobitApplication",
  "env": {
    "GOOGLE_APPLICATION_CREDENTIALS": "/ruta/a/cuenta-servicio.json"
  }
}
```

La API queda disponible en http://localhost:8080.

## Autenticación y roles

La autenticación se implementa con Firebase Authentication:

1. El cliente inicia sesión en Firebase y obtiene un ID token (JWT).
2. Envía el token en cada petición: `Authorization: Bearer <token>`.
3. El filtro `FirebaseAuthenticationFilter` lo verifica con Firebase Admin SDK y asigna el rol:
   - `ROLE_ADMIN` si el correo está en `viciobit.admins`.
   - `ROLE_CLIENTE` en cualquier otro caso.

Todas las rutas requieren autenticación. Las rutas `/api/admin/**` solo las puede usar un administrador.

| Situación | Código |
| --- | --- |
| Sin token | 401 |
| Token no válido o caducado | 401 |
| Cliente en una ruta /api/admin/** | 403 |
| Administrador en una ruta /api/admin/** | 200 |

La primera vez que se necesita a un usuario, la API crea su `Usuario` a partir del token, con el rol ADMIN si su correo está en `viciobit.admins` y CLIENTE en caso contrario.

Los ID tokens de Firebase caducan a la hora: si todas las peticiones empiezan a dar 401, hay que volver a hacer login.

## Usuarios de prueba

Cuentas creadas solo para probar la API (Firebase Authentication). Existen en el proyecto de Firebase cuya cuenta de servicio se facilita en la entrega; si se utiliza un proyecto de Firebase propio, hay que crearlas allí.

| Rol | Correo | Contraseña |
| --- | --- | --- |
| Cliente | cliente@viciobit.com | 123456 |
| Cliente | cliente2@viciobit.com | 123456 |
| Administrador | admin@viciobit.com | 123456 |
| Administrador | admin2@viciobit.com | 123456 |

## Pruebas con Postman

La colección está en la carpeta `postman/`.

1. Importar el archivo `.json` en Postman.
2. Rellenar la variable de colección `FIREBASE_API_KEY` con la clave de API web del proyecto de Firebase (se facilita en la entrega de Moodle).
3. Ejecutar primero las peticiones Login - Cliente, Login - Cliente2 y Login - Admin. Guardan los tokens en las variables `FIREBASE_TOKEN`, `FIREBASE_TOKEN_2` y `FIREBASE_ADMIN_TOKEN`, que usa el resto de peticiones.
4. Ejecutar el resto de carpetas: filtros, carrito (incluido el aislamiento entre clientes), géneros y permisos. Incluyen los casos que deben fallar: 400, 401, 403, 404 y 409.

La colección de Postman de la Versión 1 se mantiene para comprobar que los endpoints y las reglas de negocio siguen funcionando durante el desarrollo de la Versión 2.

Actualmente, la migración del almacenamiento en memoria a MariaDB está en desarrollo.

## Endpoints

La tabla completa de endpoints (método, ruta, rol, DTO de entrada, DTO de salida y códigos de respuesta) está en `docs/api.md`.

## Reglas de negocio principales

- El stock nunca queda en negativo y no se puede añadir al carrito más unidades que el stock ni superar el máximo de unidades por videojuego.
- El SKU de un videojuego es único.
- No puede haber dos géneros con el mismo nombre y no se puede eliminar un género con videojuegos.
- Eliminar un videojuego lo marca como retirado; los listados públicos solo muestran videojuegos activos.
- Los importes (subtotal, gastos de envío y total) los calcula siempre el servidor, y los gastos de envío son configurables en `application.properties`.
- Cada cliente solo ve y modifica su propio carrito y sus propios pedidos.
- Al confirmar un pedido se descuenta el stock y se vacía el carrito; al cancelarlo, el stock se repone.
- Los pedidos siguen el ciclo PENDIENTE → PAGADO → ENVIADO → ENTREGADO, o pasan a CANCELADO. Una transición no válida devuelve 409.
- Solo el administrador puede gestionar el catálogo y cambiar el estado de los pedidos.

## Seguridad del repositorio

No se suben al repositorio la cuenta de servicio de Firebase ni la clave de API web. Se facilitan en la entrega de Moodle.

Tampoco se suben las contraseñas de conexión a MariaDB. El archivo `application-example.properties` se mantiene como plantilla de referencia para configurar la aplicación en otros equipos.