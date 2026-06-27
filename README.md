# TechEvent - Sistema de Gestión de Eventos Tecnológicos

Proyecto de examen parcial — Backend con Spring Boot + PostgreSQL y Frontend con HTML/CSS/JS.

---

## Estructura del proyecto

```
Evaluacion2Progra3/
├── techevent-backend/      → API REST con Spring Boot
└── techevent-frontend/     → Interfaz web con HTML, CSS y JavaScript
```

---

## Backend — techevent-backend

### Requisitos
- Java 21
- Maven
- PostgreSQL (base de datos: `examen_parcial2`)

### Configuración
Edita `src/main/resources/application.properties` con tus credenciales:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/examen_parcial2
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Ejecutar
```bash
cd techevent-backend
mvn spring-boot:run
```
El servidor arranca en `http://localhost:8080`

---

## Endpoints de la API

### Ponentes `/api/ponentes`
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET    | /api/ponentes | Listar todos |
| GET    | /api/ponentes/{id} | Obtener por id |
| POST   | /api/ponentes | Crear |
| PUT    | /api/ponentes/{id} | Actualizar |
| DELETE | /api/ponentes/{id} | Eliminar |
| GET    | /api/ponentes/buscar?especialidad=java | **Consulta 2**: Por especialidad |

### Perfiles Ponente `/api/perfiles-ponente`
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET    | /api/perfiles-ponente | Listar todos |
| GET    | /api/perfiles-ponente/{id} | Obtener por id |
| POST   | /api/perfiles-ponente | Crear |
| PUT    | /api/perfiles-ponente/{id} | Actualizar |
| DELETE | /api/perfiles-ponente/{id} | Eliminar |

### Eventos `/api/eventos`
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET    | /api/eventos | Listar todos |
| GET    | /api/eventos/{id} | Obtener por id |
| POST   | /api/eventos | Crear |
| PUT    | /api/eventos/{id} | Actualizar |
| DELETE | /api/eventos/{id} | Eliminar |
| GET    | /api/eventos/tipo?tipo=Conferencia | **Consulta 1**: Por tipo |
| GET    | /api/eventos/filtro?capacidad=100&ponenteId=1 | **Consulta 3**: Por capacidad y ponente |
| GET    | /api/eventos/ponente/{id} | **Consulta 5**: Por ponente, orden fecha DESC |

### Patrocinadores `/api/patrocinadores`
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET    | /api/patrocinadores | Listar todos |
| GET    | /api/patrocinadores/{id} | Obtener por id |
| POST   | /api/patrocinadores | Crear |
| PUT    | /api/patrocinadores/{id} | Actualizar |
| DELETE | /api/patrocinadores/{id} | Eliminar |
| GET    | /api/patrocinadores/monto?min=1000&max=50000 | **Consulta 4**: Por rango de monto |

### Reporte PDF
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET    | /api/reportes/eventos/pdf | Genera PDF con todos los eventos |

---

## Ejemplos de JSON para Postman

### Crear Ponente (POST /api/ponentes)
```json
{
  "nombre": "Ana García",
  "especialidad": "Inteligencia Artificial",
  "email": "ana.garcia@techevent.com",
  "anosExperiencia": 8
}
```

### Crear Perfil Ponente (POST /api/perfiles-ponente)
```json
{
  "biografia": "Experta en IA con más de 8 años de experiencia en el sector.",
  "linkedin": "https://linkedin.com/in/anagarcia",
  "paginaWeb": "https://anagarcia.dev",
  "ponente": { "id": 1 }
}
```

### Crear Evento (POST /api/eventos)
```json
{
  "nombre": "AWS Summit 2025",
  "tipo": "Conferencia",
  "fecha": "2025-09-20",
  "capacidad": 500,
  "ponente": { "id": 1 }
}
```

### Crear Patrocinador (POST /api/patrocinadores)
```json
{
  "empresa": "Amazon Web Services",
  "sector": "Tecnología",
  "montoAporte": 25000.00,
  "eventos": [{ "id": 1 }]
}
```

---

## Frontend — techevent-frontend

Abre `index.html` directamente en el navegador (o con Live Server en VS Code).

### Funcionalidades:
- Registrar un nuevo evento seleccionando un ponente existente
- Listar todos los eventos con el nombre del ponente
- Eliminar un evento (con confirmación)
- Descargar el reporte PDF

---

## Relaciones entre entidades

```
Ponente 1 ──── 1 PerfilPonente
Ponente 1 ──── N Evento
Evento  N ──── M Patrocinador
```
