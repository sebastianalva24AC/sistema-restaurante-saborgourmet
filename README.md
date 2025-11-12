# 🍽️ Sistema de Gestión de Restaurante "Sabor Gourmet"
Sistema de gestión integral para restaurantes desarrollado con Spring Boot, implementando Spring Security, AOP (Programación Orientada a Aspectos) y arquitectura MVC.

## 📋 Descripción del Proyecto

Sistema web empresarial para la gestión completa de operaciones de un restaurante, incluyendo:
- Control de pedidos y mesas
- Gestión de clientes
- Administración de menú y platos
- Sistema de roles y permisos
- Auditoría automática de operaciones

## 🚀 Tecnologías Utilizadas

- **Backend:**
    - Spring Boot 3.2.0
    - Spring Security (Autenticación y Autorización)
    - Spring Data JPA (Persistencia)
    - Spring AOP (Auditoría transversal)
    - Hibernate
    - Lombok

- **Frontend:**
    - Thymeleaf
    - Bootstrap 5
    - Bootstrap Icons
    - HTML5, CSS3, JavaScript

- **Base de Datos:**
    - MySQL 8.0

- **Herramientas:**
    - Maven
    - Git

## 📁 Estructura del Proyecto
```
restaurante/
├── src/
│   ├── main/
│   │   ├── java/com/tecsup/restaurante/
│   │   │   ├── aspect/          # Aspectos de AOP
│   │   │   ├── config/          # Configuraciones
│   │   │   ├── controller/      # Controladores MVC
│   │   │   ├── entity/          # Entidades JPA
│   │   │   ├── repository/      # Repositorios
│   │   │   ├── service/         # Servicios
│   │   │   └── RestauranteApplication.java
│   │   └── resources/
│   │       ├── templates/       # Vistas Thymeleaf
│   │       └── application.properties
│   └── test/
├── .gitignore
├── pom.xml
└── README.md
```

## 🔧 Requisitos Previos

- Java 17 o superior
- Maven 3.8+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse o VS Code)

### 1. Clonar el repositorio
```bash
git clone https://github.com/sebastianalva24AC/sistema-restaurante-saborgourmet.git
cd restaurante-sabor-gourmet
```

### 2. Configurar credenciales

Editar `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/restaurante_saborgourmet
spring.datasource.username=root
spring.datasource.password=
```

### 3. Compilar y ejecutar
```bash
mvn clean install
mvn spring-boot:run
```

### 4. Acceder al sistema

Abrir navegador en: `http://localhost:8080`

## 👥 Usuarios de Prueba

| Usuario | Contraseña | Rol |
|---------|------------|-----|
| admin | admin123 | ADMIN |
| mozo | mozo123 | MOZO |
| cocinero | cocinero123 | COCINERO |
| cajero | cajero123 | CAJERO |

## 🔐 Roles y Permisos

### ADMIN
- Acceso total al sistema
- Gestión de usuarios
- Gestión de todos los módulos

### MOZO
- Gestión de clientes
- Gestión de mesas
- Creación de pedidos
- Visualización de platos

### COCINERO
- Vista de cocina
- Gestión de estados de pedidos
- Preparación de órdenes

### CAJERO
- Gestión de ventas
- Facturación
- Reportes de ingresos

## ✨ Características Principales

### 1. Gestión de Clientes
- Registro de clientes
- Validación de DNI
- Control de estado (activo/inactivo)

### 2. Gestión de Mesas
- Control de disponibilidad
- Estados: Disponible, Ocupada, Reservada, Mantenimiento
- Capacidad personalizada

### 3. Gestión de Platos
- Catálogo de menú
- Tipos: Entrada, Fondo, Postre, Bebida
- Control de precios y disponibilidad

### 4. Gestión de Pedidos
- Creación de pedidos por mesa
- Asignación opcional de cliente
- Adición de platos con cantidades
- Estados: Pendiente, En Preparación, Servido, Cerrado
- Vista especial para cocina

### 5. Spring Security
- Autenticación basada en usuario y contraseña
- Contraseñas cifradas con BCrypt
- Autorización por roles
- Protección de rutas según permisos

### 6. Auditoría con AOP
- Registro automático de todas las operaciones CRUD
- Captura de usuario, fecha/hora e IP
- Almacenamiento en tabla bitácora
- Logging de errores

## 📊 Modelo de Base de Datos

### Entidades Principales

- **Usuario**: Gestión de acceso al sistema
- **Bitácora**: Registro de auditoría
- **Cliente**: Información de clientes
- **Mesa**: Control de mesas del restaurante
- **Plato**: Catálogo de menú
- **Pedido**: Órdenes de clientes
- **DetallePedido**: Platos incluidos en cada pedido

## 🧪 Pruebas

Ejecutar pruebas unitarias:
```bash
mvn test
```

## 📝 Requerimientos Funcionales Implementados

✅ RF1: Registrar y consultar clientes  
✅ RF2: Asignar y liberar mesas  
✅ RF3: Mostrar mesas disponibles en tiempo real  
✅ RF4: Registrar platos con precios  
✅ RF7: Registrar pedidos asociados a mesas  
✅ RF8: Cambiar estados de pedidos  
✅ RF9: Mostrar pedidos pendientes en cocina  
✅ RF16: Crear usuarios y roles  
✅ RF17: Registrar acciones en bitácora  
✅ RF18: Restringir accesos según rol

## 🔒 Requerimientos No Funcionales

✅ RNF1: Contraseñas cifradas con BCrypt  
✅ RNF2: Solo usuarios autenticados acceden al sistema  
✅ RNF3: Registro de acciones en bitácora  
✅ RNF8: Interfaz simple e intuitiva  
✅ RNF10: Arquitectura modular MVC

## 🚧 Mejoras Futuras

- [ ] Módulo de inventario de insumos
- [ ] Sistema de facturación completo
- [ ] Reportes en PDF
- [ ] Gráficos de ventas
- [ ] Sistema de reservas online
- [ ] Notificaciones en tiempo real
- [ ] API REST para aplicación móvil

## 👨‍💻 Autor

**Aldo Sebastian Alva Capcha**
- GitHub: https://github.com/sebastianalva24AC/sistema-restaurante-saborgourmet.git

## 📄 Licencia

Este proyecto fue desarrollado como proyecto académico para el curso de Desarrollo de Aplicaciones Web Avanzado.