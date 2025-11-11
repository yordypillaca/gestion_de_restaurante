# Sistema de Gestión de Restaurante - Sabor Gourmet

Sistema desarrollado con Spring Boot 3, AOP y Spring Security para la gestión de un restaurante.

## Características Implementadas

✅ **Proyecto Spring Boot** - Configurado con todas las dependencias necesarias
✅ **JPA y MySQL** - Persistencia de datos con anotaciones JPA
✅ **AOP (Auditoría)** - Registro automático de acciones (crear, actualizar, eliminar) en bitácora
✅ **Spring Security** - Autenticación y autorización con roles (ADMIN, MOZO, COCINERO, CAJERO)
✅ **CRUD Completo** - Gestión de Clientes y Mesas
✅ **Vistas Thymeleaf** - Interfaz web con Bootstrap 5

## Módulo Implementado

### Módulo de Clientes y Mesas

- **Gestión de Clientes**: CRUD completo con validaciones
- **Gestión de Mesas**: CRUD completo con control de estados (Disponible, Ocupada, Reservada, Mantenimiento)

## Requisitos Previos

- Java 21 o superior
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Configuración

### 1. Base de Datos

#### Opción A: Usando XAMPP (Recomendado)

1. **Iniciar MySQL en XAMPP**:
   - Abre el Panel de Control de XAMPP
   - Haz clic en "Start" en el servicio MySQL

2. **Crear la base de datos**:
   - Abre phpMyAdmin: http://localhost/phpMyAdmin
   - O desde la terminal MySQL de XAMPP ejecuta:
   ```sql
   CREATE DATABASE gestion_restaurante;
   ```

3. **Credenciales por defecto de XAMPP**:
   - Usuario: `root`
   - Contraseña: (vacía, sin contraseña)
   
   **Nota**: Si configuraste una contraseña en XAMPP, actualiza `application.properties`

#### Opción B: MySQL Standalone

Crear la base de datos en MySQL:

```sql
CREATE DATABASE gestion_restaurante;
```

### 2. Configuración de aplicación

La configuración ya está lista para XAMPP (usuario: root, sin contraseña).

Si tu MySQL tiene contraseña, editar `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=tu_contraseña
```

### 3. Compilar y Ejecutar

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

## Usuarios por Defecto

Al iniciar la aplicación, se crean automáticamente los siguientes usuarios:

- **Administrador**: 
  - Usuario: `admin`
  - Contraseña: `admin123`
  - Rol: ADMIN

- **Mozo**:
  - Usuario: `mozo`
  - Contraseña: `mozo123`
  - Rol: MOZO

## Estructura del Proyecto

```
src/main/java/com/ypillaca/gestion_de_restaurante/
├── aspect/
│   └── AuditoriaAspect.java          # Aspecto AOP para auditoría
├── config/
│   ├── SecurityConfig.java            # Configuración de Spring Security
│   └── DataInitializer.java          # Inicialización de datos
├── controller/
│   ├── ClienteController.java        # Controlador de Clientes
│   ├── MesaController.java           # Controlador de Mesas
│   ├── HomeController.java           # Controlador principal
│   └── LoginController.java          # Controlador de login
├── entity/
│   ├── Cliente.java                  # Entidad Cliente
│   ├── Mesa.java                     # Entidad Mesa
│   ├── Usuario.java                  # Entidad Usuario
│   └── Bitacora.java                 # Entidad Bitácora
├── repository/
│   ├── ClienteRepository.java        # Repositorio de Clientes
│   ├── MesaRepository.java           # Repositorio de Mesas
│   ├── UsuarioRepository.java        # Repositorio de Usuarios
│   └── BitacoraRepository.java       # Repositorio de Bitácora
└── service/
    ├── ClienteService.java           # Servicio de Clientes
    ├── MesaService.java              # Servicio de Mesas
    └── UsuarioDetailsService.java    # Servicio de detalles de usuario
```

## Funcionalidades de Seguridad

- **Autenticación**: Login con usuario y contraseña cifrada (BCrypt)
- **Autorización por Roles**:
  - `/admin/**` → Solo ADMIN
  - `/clientes/**` → ADMIN, MOZO, CAJERO
  - `/mesas/**` → ADMIN, MOZO, CAJERO

## Auditoría (AOP)

El sistema registra automáticamente en la tabla `bitacora` todas las acciones de:
- **Crear** (guardar)
- **Actualizar** (actualizar)
- **Eliminar** (eliminar)

Cada registro incluye:
- Usuario que realizó la acción
- Tipo de acción
- Entidad afectada
- ID de la entidad
- Fecha y hora

## Acceso a la Aplicación

Una vez ejecutada la aplicación, acceder a:

```
http://localhost:8080
```

Será redirigido al login si no está autenticado.

## Tecnologías Utilizadas

- Spring Boot 3.5.7
- Spring Data JPA
- Spring Security
- Spring AOP
- Thymeleaf
- Bootstrap 5
- MySQL
- Maven

## Autor

Yordy Pillaca Ramos - C24D - Ciclo IV

