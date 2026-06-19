# AndesFin Microservicio - Optimización de Inversiones

## Descripción del Proyecto

AndesFin es un microservicio backend desarrollado en **Java 17 con Spring Boot 3.x** que proporciona una plataforma digital de optimización de inversiones para clientes minoristas. El sistema calcula automáticamente la propuesta óptima de inversión respetando el límite de capital disponible del usuario, maximizando las ganancias esperadas.

### Características Principales

- **Optimización Automática**: Algoritmo knapsack 0/1 que evalúa combinaciones de productos para maximizar ganancia
- **Persistencia Relacional**: Base de datos MySQL 8.x con ORM Hibernate (Spring Data JPA)
- **Identificadores UUID**: Uso de UUID v4 como estrategia de generación de claves primarias
- **Trazabilidad**: Todas las simulaciones se guardan para auditoría y consulta posterior
- **Manejo de Errores**: Excepciones personalizadas para validaciones de negocio
- **Containerización**: Docker y docker-compose para despliegue inmediato

---

## Tecnologías Utilizadas

| Componente | Versión |
|-----------|---------|
| Java | 17+ |
| Spring Boot | 3.3.0 |
| Spring Data JPA | 3.3.0 |
| MySQL | 8.0 |
| Hibernate | 6.2 (incluido en Spring Boot) |
| Lombok | 1.18+ |
| Maven | 3.9+ |
| Docker | 24.0+ |
| Docker Compose | 2.0+ |

---

## Arquitectura del Proyecto

```
andesfin-microservice/
├── pom.xml                                  # Configuración Maven
├── Dockerfile                               # Multi-stage build
├── docker-compose.yml                       # Orquestación de servicios
├── README.md                                # Este archivo
├── src/
│   ├── main/
│   │   ├── java/com/andesfin/
│   │   │   ├── AndesFinApplication.java    # Clase principal
│   │   │   ├── model/
│   │   │   │   ├── Usuario.java            # Entidad Usuario (UUID)
│   │   │   │   ├── ProductoFinanciero.java # Entidad Producto
│   │   │   │   ├── Simulacion.java         # Entidad Simulación
│   │   │   │   └── SimulacionProducto.java # Tabla intermedia
│   │   │   ├── dto/
│   │   │   │   ├── UsuarioDTO.java
│   │   │   │   ├── ProductoDTO.java
│   │   │   │   ├── ProductoDinamicoDTO.java
│   │   │   │   ├── SimulacionRequestDTO.java
│   │   │   │   ├── SimulacionResponseDTO.java
│   │   │   │   ├── ProductoSeleccionadoDTO.java
│   │   │   │   └── ErrorResponseDTO.java
│   │   │   ├── repository/
│   │   │   │   ├── UsuarioRepository.java
│   │   │   │   ├── ProductoFinancieroRepository.java
│   │   │   │   └── SimulacionRepository.java
│   │   │   ├── service/
│   │   │   │   ├── UsuarioService.java
│   │   │   │   ├── ProductoService.java
│   │   │   │   ├── SimulacionService.java
│   │   │   │   └── impl/
│   │   │   │       ├── UsuarioServiceImpl.java
│   │   │   │       ├── ProductoServiceImpl.java
│   │   │   │       └── SimulacionServiceImpl.java
│   │   │   ├── controller/
│   │   │   │   ├── UsuarioController.java
│   │   │   │   ├── ProductoController.java
│   │   │   │   └── SimulacionController.java
│   │   │   └── exception/
│   │   │       ├── FondosInsuficientesException.java
│   │   │       ├── ResourceNotFoundException.java
│   │   │       └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── init.sql                   # Script de inicialización
│   └── test/
│       └── java/                          # Tests (opcional)
```

### Patrones de Diseño Implementados

✅ **DTO Pattern**: Separación entre entidades y transfer objects
✅ **Repository Pattern**: Abstracción de acceso a datos con JpaRepository
✅ **Service Pattern**: Lógica de negocio encapsulada
✅ **Exception Handler Pattern**: Manejo centralizado de excepciones
✅ **Algorithm Pattern**: Knapsack 0/1 para optimización

---

## Instalación y Ejecución

### Requisitos Previos

- Docker 24.0+
- Docker Compose 2.0+
- Git (opcional, para clonar el repositorio)

### Opción 1: Con Docker Compose (Recomendado)

```bash
# 1. Posicionarse en el directorio del proyecto
cd espe.edu.ec

# 2. Levantar los contenedores (MySQL + Backend)
docker-compose up -d

# 3. Verificar que los servicios estén corriendo
docker-compose ps

# 4. Esperar a que el backend esté listo (30-40 segundos)
# Se puede verificar con:
curl http://localhost:8080/api/usuarios
```

### Opción 2: Construcción Manual

```bash
# 1. Construir imagen del backend
docker build -t andesfin-backend:1.0.0 .

# 2. Levantar solo MySQL (si no está corriendo)
docker run -d \
  --name andesfin-mysql \
  -e MYSQL_ROOT_PASSWORD=rootpassword \
  -e MYSQL_DATABASE=andesfin \
  -p 3306:3306 \
  -v andesfin-data:/var/lib/mysql \
  -v ./src/main/resources/init.sql:/docker-entrypoint-initdb.d/init.sql \
  mysql:8.0

# 3. Levantar backend
docker run -d \
  --name andesfin-backend \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://andesfin-mysql:3306/andesfin \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=rootpassword \
  -p 8080:8080 \
  andesfin-backend:1.0.0
```

### Opción 3: Ejecución Local (sin Docker)

```bash
# 1. Instalar dependencias con Maven
mvn clean install

# 2. Ajustar application.properties para conexión local a MySQL
# spring.datasource.url=jdbc:mysql://localhost:3306/andesfin

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

---

## Endpoints de la API

### Base URL
```
http://localhost:8080/api
```

---

### 1. GET /usuarios - Listar todos los usuarios

**Descripción**: Obtiene la lista completa de usuarios registrados.

**Request**:
```http
GET /api/usuarios HTTP/1.1
Host: localhost:8080
```

**Response** (200 OK):
```json
[
  {
    "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "nombre": "Juan Pérez",
    "email": "juan.perez@email.com",
    "capital_disponible": 5000.00
  },
  {
    "id": "b2c3d4e5-f6g7-8901-bcde-f23456789012",
    "nombre": "María García",
    "email": "maria.garcia@email.com",
    "capital_disponible": 8000.00
  }
]
```

---

### 2. GET /productos - Listar productos activos

**Descripción**: Obtiene la lista de productos financieros activos.

**Request**:
```http
GET /api/productos HTTP/1.1
Host: localhost:8080
```

**Response** (200 OK):
```json
[
  {
    "id": "f6g7h8i9-j0k1-2345-fghi-678901234567",
    "nombre": "Fondo Acciones Tech",
    "descripcion": "Fondo de inversión en acciones tecnológicas",
    "costo": 1000.00,
    "porcentaje_retorno": 8.50,
    "activo": true
  },
  {
    "id": "g7h8i9j0-k1l2-3456-ghij-789012345678",
    "nombre": "Bonos Corporativos AAA",
    "descripcion": "Bonos corporativos de alta calificación",
    "costo": 500.00,
    "porcentaje_retorno": 5.25,
    "activo": true
  }
]
```

---

### 3. POST /simulaciones - Realizar una simulación de inversión

**Descripción**: Calcula automáticamente la propuesta óptima de inversión respetando el capital disponible del usuario.

**Request**:
```http
POST /api/simulaciones HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "capital_disponible": 3000.00,
  "productos": [
    {
      "nombre": "Fondo Acciones Tech",
      "precio": 1000.00,
      "porcentaje_ganancia": 8.50
    },
    {
      "nombre": "Bonos Corporativos AAA",
      "precio": 500.00,
      "porcentaje_ganancia": 5.25
    },
    {
      "nombre": "ETF Global",
      "precio": 1500.00,
      "porcentaje_ganancia": 12.00
    },
    {
      "nombre": "Fondo de Dividendos",
      "precio": 800.00,
      "porcentaje_ganancia": 6.75
    }
  ]
}
```

**Response** (201 CREATED):
```json
{
  "id": "f6g7h8i9-j0k1-2345-fghi-678901234567",
  "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "fecha_simulacion": "2024-01-15T10:30:00Z",
  "capital_disponible": 3000.00,
  "productos_seleccionados": [
    {
      "nombre": "ETF Global",
      "precio": 1500.00,
      "porcentaje_ganancia": 12.00,
      "ganancia_esperada": 180.00
    },
    {
      "nombre": "Fondo Acciones Tech",
      "precio": 1000.00,
      "porcentaje_ganancia": 8.50,
      "ganancia_esperada": 85.00
    }
  ],
  "costo_total": 2500.00,
  "capital_restante": 500.00,
  "ganancia_total": 265.00,
  "retorno_total_porcentaje": 10.60,
  "eficiencia_capital": 83.33,
  "mensaje": "Simulación exitosa con ganancias óptimas"
}
```

**Error - Fondos Insuficientes** (400 BAD REQUEST):
```json
{
  "error": "Fondos insuficientes",
  "detalle": "El capital disponible ($500.00) es insuficiente para adquirir cualquier producto de la lista.",
  "capital_disponible": 500.00,
  "producto_mas_barato": 1200.00,
  "diferencia_necesaria": 700.00,
  "recomendacion": "Aumente su capital o consulte productos con menor inversión mínima."
}
```

---

### 4. GET /simulaciones/{usuarioId} - Obtener simulaciones de un usuario

**Descripción**: Retorna el historial completo de simulaciones de un usuario específico.

**Request**:
```http
GET /api/simulaciones/a1b2c3d4-e5f6-7890-abcd-ef1234567890 HTTP/1.1
Host: localhost:8080
```

**Response** (200 OK):
```json
[
  {
    "id": "f6g7h8i9-j0k1-2345-fghi-678901234567",
    "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "fecha_simulacion": "2024-01-15T10:30:00Z",
    "capital_disponible": 3000.00,
    "ganancia_total": 265.00,
    "costo_total": 2500.00,
    "capital_restante": 500.00,
    "retorno_total_porcentaje": 10.60,
    "eficiencia_capital": 83.33,
    "mensaje": "Simulación exitosa con ganancias óptimas"
  },
  {
    "id": "h8i9j0k1-l2m3-4567-hijk-890123456789",
    "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "fecha_simulacion": "2024-01-14T14:20:00Z",
    "capital_disponible": 2000.00,
    "ganancia_total": 150.75,
    "costo_total": 1800.00,
    "capital_restante": 200.00,
    "retorno_total_porcentaje": 8.37,
    "eficiencia_capital": 90.00,
    "mensaje": "Simulación exitosa con ganancias óptimas"
  }
]
```

---

## Tablas de Cálculo de Ejemplo

### Ejemplo 1: Simulación con Ganancias Óptimas

#### Proceso de Cálculo
| Producto | Precio | % Ganancia | Ganancia por Unidad |
|----------|--------|-----------|---------------------|
| ETF Global | $1,500.00 | 12.00% | $180.00 |
| Fondo Acciones Tech | $1,000.00 | 8.50% | $85.00 |
| Fondo de Dividendos | $800.00 | 6.75% | $54.00 |
| Bonos Corporativos AAA | $500.00 | 5.25% | $26.25 |

#### Optimización (Capital: $3,000)
| Combinación | Costo Total | Ganancia Total | Capital Restante |
|-------------|------------|----------------|------------------|
| ETF Global + Fondo Acciones Tech | $2,500.00 | $265.00 | $500.00 |
| ETF Global + Fondo de Dividendos | $2,300.00 | $234.00 | $700.00 |

**Selección Óptima**: ETF Global + Fondo Acciones Tech
- **Costo Total**: $2,500.00
- **Capital Restante**: $500.00
- **Ganancia Total**: $265.00
- **Retorno %**: 10.60%

---

### Ejemplo 2: Fondos Insuficientes

#### Análisis de Viabilidad
| Producto | Precio | % Ganancia | ¿Viable? |
|----------|--------|-----------|----------|
| Fondo Premium | $3,000.00 | 15.00% | NO (excede capital) |
| Acciones Blue Chip | $1,200.00 | 9.50% | NO (excede capital) |

**Capital Disponible**: $500.00
**Producto Más Barato**: $1,200.00
**Diferencia Necesaria**: $700.00

---

## Configuración de Environments

### application.properties (Producción con Docker)
```properties
server.port=8080
server.servlet.context-path=/api

spring.datasource.url=jdbc:mysql://mysql:3306/andesfin
spring.datasource.username=root
spring.datasource.password=rootpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

logging.level.root=INFO
logging.level.com.andesfin=DEBUG
```

### application.properties (Desarrollo Local)
```properties
server.port=8080
server.servlet.context-path=/api

spring.datasource.url=jdbc:mysql://localhost:3306/andesfin
spring.datasource.username=root
spring.datasource.password=rootpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

logging.level.root=INFO
logging.level.com.andesfin=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

---

## Datos de Prueba Iniciales

Cuando se levanta el contenedor, se cargan automáticamente:

**Usuarios (5)**:
- Juan Pérez (juan.perez@email.com) - $5,000
- María García (maria.garcia@email.com) - $8,000
- Carlos López (carlos.lopez@email.com) - $3,500
- Ana Martínez (ana.martinez@email.com) - $12,000
- Roberto Sánchez (roberto.sanchez@email.com) - $4,500

**Productos (8)**:
1. Fondo Acciones Tech ($1,000, 8.50%)
2. Bonos Corporativos AAA ($500, 5.25%)
3. ETF Global ($1,500, 12.00%)
4. Fondo de Dividendos ($800, 6.75%)
5. Bonos del Tesoro ($1,200, 4.50%)
6. Fondo Conservador ($600, 3.25%)
7. Fondos de Crowdfunding ($400, 14.50%)
8. Acciones Blue Chip ($1,200, 9.50%)

---

## Algoritmo de Optimización

### Knapsack 0/1 (Problema de la Mochila)

El sistema utiliza **Programación Dinámica** para resolver el problema de la mochila 0/1:

```
Objetivo: Maximizar ganancia total
Restricción: Costo total ≤ Capital disponible
Decisión: Incluir o no cada producto

DP[i][w] = Ganancia máxima con primeros i productos y peso w

Recurrencia:
- Si costo[i] > w: DP[i][w] = DP[i-1][w]
- Si costo[i] ≤ w: DP[i][w] = max(DP[i-1][w], DP[i-1][w-costo[i]] + ganancia[i])
```

**Complejidad**:
- **Tiempo**: O(n × capacidad)
- **Espacio**: O(n × capacidad)

---

## Parar y Limpiar

```bash
# Parar los contenedores
docker-compose down

# Parar y eliminar volúmenes (borra datos)
docker-compose down -v

# Ver logs en tiempo real
docker-compose logs -f backend

# Ver logs de MySQL
docker-compose logs -f mysql
```

---

## Troubleshooting

### Error: "Conexión rechazada" en puerto 3306
```bash
# Verificar que MySQL está corriendo
docker ps | grep mysql

# Si no corre, reiniciar docker-compose
docker-compose restart mysql
docker-compose logs mysql
```

### Error: "Connection refused" en backend
```bash
# Esperar más tiempo a que la BD esté lista
docker-compose logs backend

# Reiniciar el backend
docker-compose restart backend
```

### Base de datos no se inicializa
```bash
# Limpiar volúmenes y reiniciar
docker-compose down -v
docker-compose up -d

# Si persiste el problema, ejecutar init.sql manualmente
docker exec andesfin-mysql mysql -uroot -prootpassword < src/main/resources/init.sql
```

---

## Contacto y Soporte

**Autora**: Solución para examen práctico de Arquitectura de Software
**Universidad**: Universidad de las Fuerzas Armadas ESPE
**Carrera**: Ingeniería en Tecnologías de la Información
**Docente**: Geovanny Cudco
**Fecha**: 19 de junio de 2026

---

## Licencia

Este proyecto es de propósito educativo y forma parte de la evaluación de la materia de Arquitectura de Software.

