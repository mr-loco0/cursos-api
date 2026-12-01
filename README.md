# Cursos API – Servicio web de inscripción a cursos de capacitación

Servicio web REST que centraliza cursos, participantes e inscripciones de un centro de capacitación.
Resuelve los tres problemas del caso: **inscripciones duplicadas**, **cursos que exceden su cupo** y
**desconocimiento de los lugares disponibles**.

## 1. Requerimientos del software

### Funcionales
| Código | Requerimiento |
|---|---|
| RF-01 | Registrar, consultar, editar y eliminar cursos (nombre, descripción, instructor, cupo). |
| RF-02 | Registrar, consultar, editar y eliminar participantes (nombre y correo único). |
| RF-03 | Inscribir a un participante en un curso. |
| RF-04 | Rechazar la inscripción si el participante ya está inscrito en ese curso. |
| RF-05 | Rechazar la inscripción si el curso ya llegó a su cupo. |
| RF-06 | Mostrar, por cada curso, cuántas personas están inscritas y cuántos lugares quedan. |
| RF-07 | Cancelar una inscripción para liberar el lugar. |

### No funcionales
- **Integridad**: validación de datos de entrada y restricciones únicas en la base de datos.
- **Concurrencia**: el último cupo no puede asignarse a dos personas a la vez (bloqueo de la fila del curso).
- **Mantenibilidad**: código en capas (controlador, servicio, repositorio/DAO, modelo) y documentado.
- **Persistencia**: los datos se guardan en un archivo y no se pierden al apagar el servidor.
- **Interoperabilidad**: respuestas en JSON y errores con formato uniforme.

## 2. Metodología de desarrollo
Desarrollo **iterativo e incremental**, en etapas cortas con entrega funcional al final de cada una:
1. Análisis y diseño (requerimientos, entidades y reglas).
2. Modelo y acceso a datos (entidades y repositorios).
3. Lógica de negocio y servicio web REST.
4. Pruebas y documentación.
5. Aplicación web cliente (proyecto aparte: `cursos-web`).

## 3. Tecnología
Java 17 · Spring Boot 4 · Spring Web MVC · Spring Data JPA (Hibernate) · Bean Validation · base de datos H2 en archivo · JUnit · Maven.

## 4. Arquitectura (MVC + DAO)
```
Cliente  ->  Controller (REST)  ->  Service (reglas)  ->  Repository (DAO)  ->  Base de datos
                  |                      |                      |
                 DTO                  Excepciones            Entidades (Modelo)
```
- **Modelo**: `model/` (Curso, Participante, Inscripcion) y `dto/` (datos que viajan por la red).
- **Controlador**: `controller/` recibe la petición, valida y delega.
- **Servicio**: `service/` aplica las reglas del negocio.
- **DAO**: `repository/` es la única capa que habla con la base de datos.

## 5. Endpoints
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/cursos` | Lista cursos con inscritos y cupos disponibles |
| GET | `/api/cursos/{id}` | Un curso |
| POST | `/api/cursos` | Crea un curso |
| PUT | `/api/cursos/{id}` | Edita un curso |
| DELETE | `/api/cursos/{id}` | Elimina un curso sin inscritos |
| GET/POST | `/api/participantes` | Lista / registra participantes |
| GET/PUT/DELETE | `/api/participantes/{id}` | Consulta / edita / elimina |
| GET | `/api/inscripciones?cursoId=1` | Lista inscripciones (opcionalmente de un curso) |
| POST | `/api/inscripciones` | Inscribe: `{"cursoId":1,"participanteId":1}` |
| DELETE | `/api/inscripciones/{id}` | Cancela una inscripción |

Códigos de respuesta: `200/201/204` éxito · `400` datos inválidos · `404` no existe · `409` regla de negocio (duplicado, sin cupo).

## 6. Cómo ejecutarlo
1. Requiere JDK 17 o superior.
2. Abrir `pom.xml` como proyecto en IntelliJ y ejecutar `CursosApiApplication`, o desde la terminal: `.\mvnw.cmd spring-boot:run`.
3. El servicio queda en `http://localhost:8080`. La primera vez carga 3 cursos y 4 participantes de ejemplo.

## 7. Pruebas
**Automáticas** (reglas del negocio): `.\mvnw.cmd test`

**Manuales** (PowerShell, con el servidor encendido):
```powershell
# Ver cursos con lugares disponibles
Invoke-RestMethod http://localhost:8080/api/cursos

# Inscribir al participante 1 en el curso 3
Invoke-RestMethod -Uri http://localhost:8080/api/inscripciones -Method Post -ContentType "application/json" -Body '{"cursoId":3,"participanteId":1}'

# Repetir el mismo comando provoca el error 409 (inscripción duplicada)
```
Para llenar el curso 3 (cupo 3), inscribe a los participantes 1, 2 y 3; el cuarto recibirá el error 409 "ya no tiene cupos disponibles".

## 8. Limitaciones conocidas
- No incluye autenticación ni roles de usuario.
- La base H2 es adecuada para desarrollo y demostración; para producción se cambiaría el driver y la URL por MySQL o PostgreSQL sin tocar el código.
