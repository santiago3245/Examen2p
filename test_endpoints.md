# Guía de Pruebas de Endpoints

Esta guía contiene comandos `curl` y payloads JSON listos para probar el sistema de simulación financiera en tu entorno Docker local. La aplicación corre en `http://localhost:8080`.

---

## 1. Listar Usuarios (`GET /usuarios`)

Obtiene la lista de todos los usuarios registrados en el sistema (sembrados en el archivo `data.sql`).

### Comando:
```bash
curl -X GET http://localhost:8080/usuarios
```

### Respuesta Esperada (JSON):
```json
[
  {
    "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "nombre": "Juan Pérez",
    "email": "juan.perez@email.com",
    "capital_disponible": 5000.00,
    "fecha_creacion": "2026-06-19 15:47:00",
    "fecha_actualizacion": "2026-06-19 15:47:00"
  },
  {
    "id": "b2c3d4e5-f6a7-8901-bcde-f23456789012",
    "nombre": "María García",
    "email": "maria.garcia@email.com",
    "capital_disponible": 8000.00,
    "fecha_creacion": "2026-06-19 15:47:00",
    "fecha_actualizacion": "2026-06-19 15:47:00"
  }
  // ... (otros usuarios)
]
```

---

## 2. Listar Productos Activos (`GET /productos`)

Obtiene la lista de todos los productos financieros marcados como activos (`activo = true`).

### Comando:
```bash
curl -X GET http://localhost:8080/productos
```

### Respuesta Esperada (JSON):
```json
[
  {
    "id": "c3d4e5f6-a7f8-9012-cdef-345678901234",
    "nombre": "Fondo Acciones Tech",
    "descripcion": "Fondo de inversión en acciones tecnológicas",
    "costo": 1000.00,
    "porcentaje_retorno": 8.50,
    "activo": true,
    "fecha_creacion": "2026-06-19 15:47:00",
    "fecha_actualizacion": "2026-06-19 15:47:00"
  },
  {
    "id": "d4e5f6a7-f8a9-0123-defa-456789012345",
    "nombre": "Bonos Corporativos AAA",
    "descripcion": "Bonos corporativos de alta calificación",
    "costo": 500.00,
    "porcentaje_retorno": 5.25,
    "activo": true,
    "fecha_creacion": "2026-06-19 15:47:00",
    "fecha_actualizacion": "2026-06-19 15:47:00"
  }
  // ... (otros productos)
]
```

---

## 3. Crear una Simulación de Inversión (`POST /simulaciones`)

Ejecuta el algoritmo de optimización 0-1 Knapsack para determinar qué combinación de productos maximiza las ganancias sin superar el capital disponible indicado.

### Comando:
```bash
curl -X POST http://localhost:8080/simulaciones \
  -H "Content-Type: application/json" \
  -d '{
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
  }'
```

### Respuesta Esperada (JSON):
Determina de forma óptima elegir: *ETF Global* ($1500, 12% = $180), *Fondo Acciones Tech* ($1000, 8.5% = $85) y *Bonos Corporativos AAA* ($500, 5.25% = $26.25), gastando exactamente $3000 de presupuesto con una ganancia total de $291.25.

```json
{
  "id": "e6a2b8e3-0d5b-43d4-9ad2-63b7df023ca2",
  "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "fecha_simulacion": "2026-06-19 15:48:15",
  "capital_disponible": 3000.00,
  "ganancia_total": 291.25,
  "productos_seleccionados": [
    {
      "id": "c3d4e5f6-a7f8-9012-cdef-345678901234",
      "nombre": "Fondo Acciones Tech",
      "descripcion": "Fondo de inversión en acciones tecnológicas",
      "costo": 1000.00,
      "porcentaje_retorno": 8.50,
      "activo": true,
      "fecha_creacion": "2026-06-19 15:47:00",
      "fecha_actualizacion": "2026-06-19 15:47:00"
    },
    {
      "id": "d4e5f6a7-f8a9-0123-defa-456789012345",
      "nombre": "Bonos Corporativos AAA",
      "descripcion": "Bonos corporativos de alta calificación",
      "costo": 500.00,
      "porcentaje_retorno": 5.25,
      "activo": true,
      "fecha_creacion": "2026-06-19 15:47:00",
      "fecha_actualizacion": "2026-06-19 15:47:00"
    },
    {
      "id": "e5f6a7f8-a9a0-1234-efba-567890123456",
      "nombre": "ETF Global",
      "descripcion": "ETF que replica índice global diversificado",
      "costo": 1500.00,
      "porcentaje_retorno": 12.00,
      "activo": true,
      "fecha_creacion": "2026-06-19 15:47:00",
      "fecha_actualizacion": "2026-06-19 15:47:00"
    }
  ],
  "fecha_creacion": "2026-06-19 15:48:15",
  "fecha_actualizacion": "2026-06-19 15:48:15"
}
```

---

## 4. Consultar Simulaciones de un Usuario (`GET /simulaciones/{usuarioId}`)

Lista todas las simulaciones que ha realizado un usuario específico, ordenadas de la más reciente a la más antigua.

### Comando:
```bash
curl -X GET http://localhost:8080/simulaciones/a1b2c3d4-e5f6-7890-abcd-ef1234567890
```

### Respuesta Esperada (JSON):
```json
[
  {
    "id": "e6a2b8e3-0d5b-43d4-9ad2-63b7df023ca2",
    "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "fecha_simulacion": "2026-06-19 15:48:15",
    "capital_disponible": 3000.00,
    "ganancia_total": 291.25,
    "productos_seleccionados": [
      // ... (productos seleccionados descritos arriba)
    ],
    "fecha_creacion": "2026-06-19 15:48:15",
    "fecha_actualizacion": "2026-06-19 15:48:15"
  }
]
```

---

## 5. Endpoints CRUD Adicionales (Opcionales)

### Crear un nuevo Usuario (`POST /usuarios`)
```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Carlos Mendoza",
    "email": "carlos@email.com",
    "capital_disponible": 10000.00
  }'
```

### Crear un nuevo Producto (`POST /productos`)
```bash
curl -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Fondo Mutual Conservador",
    "descripcion": "Fondo diversificado de renta fija estable",
    "costo": 2000.00,
    "porcentaje_retorno": 6.50,
    "activo": true
  }'
```
