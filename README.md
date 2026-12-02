> **Copia de estudio para la defensa EP3 (Simón).** Tiene comentarios `DEFENSA EP3` con preguntas probables y respuestas en 33 archivos clave. El índice está en [DEFENSA.md](DEFENSA.md). No es el repositorio de entrega: el oficial es `Sandy-Yera/NutriVida_Proyect`.

Saltar a: [Comandos para la defensa](#comandos-para-la-defensa) · [Índice de preguntas](DEFENSA.md)

## Comandos para la defensa

Chuleta para cuando el profesor pida "muéstrame las pruebas", "levanta el sistema" o "enséñame la base". Todos los comandos son para **PowerShell en Windows** y se corren desde la **raíz del repo**, salvo que se indique otra carpeta. Se necesita Docker Desktop abierto.

### 1. Levantar y detener el sistema

| Para qué | Comando |
| --- | --- |
| Levantar todo (crea `.env` si falta, compila y espera a que esté sano) | `.\scripts\levantar.ps1` |
| Ver el estado de los 5 contenedores | `docker compose ps` |
| Abrir la app | `start http://localhost:8080` |
| Ver los logs de un servicio en vivo (Ctrl+C para salir) | `docker compose logs -f ms-citas` |
| Detener todo **sin borrar datos** | `docker compose stop` |
| Volver a levantar | `docker compose up -d` |
| Apagar un solo servicio (prueba de backend caído) | `docker compose stop ms-clinica` |
| Encenderlo de nuevo | `docker compose start ms-clinica` |
| Reiniciar solo la base | `docker compose restart mysql` |
| **Nunca durante la demo**: borra el volumen y todos los datos | `docker compose down -v` |

Puertos: app y API por Nginx en `8080`; ms-usuarios en `8081`, ms-citas en `8082` y ms-clinica en `8083`; MySQL en `3306`.

### 2. Swagger

| Microservicio | URL |
| --- | --- |
| ms-usuarios | `http://localhost:8081/swagger-ui.html` |
| ms-citas | `http://localhost:8082/swagger-ui.html` |
| ms-clinica | `http://localhost:8083/swagger-ui.html` |

Pasos: en ms-usuarios, `POST /api/auth/login` con `{"correo":"admin@nutrivida.cl","clave":"Admin2026!"}` → copiar **solo** el `token` → botón **Authorize** (en cada Swagger) → pegar → "Try it out" en el endpoint que pidan.

### 3. Pruebas del backend (JUnit 5 + Mockito)

Con Java 21 instalado, entrar a la carpeta del servicio:

```powershell
cd backend\ms-citas
.\mvnw test                                          # todas las pruebas del servicio
.\mvnw test -Dtest=CitaServiceTest                   # una clase
.\mvnw test -Dtest=CitaServiceTest#reglaDe24Horas    # un solo método
.\mvnw test -Dtest="ReglasCita*"                     # varias clases con comodín
```

Sin Java en el equipo (usa Maven dentro de Docker, igual que `verificar.ps1`):

```powershell
docker run --rm -v "${PWD}\backend\ms-citas:/app" -v nutrivida-m2:/root/.m2 -w /app maven:3.9-eclipse-temurin-21 mvn -B test
```

Los resultados quedan en `backend\ms-citas\target\surefire-reports\`. Pruebas por servicio: ms-usuarios 78, ms-clinica 156 y ms-citas 81.

Pruebas que conviene tener ubicadas en ms-citas:

| Archivo | Qué demuestra |
| --- | --- |
| `service/CitaServiceTest.java` | Transición inválida (409), regla de 24 h, pago rechazado sin cita, cita ajena (403) |
| `service/ReglasCitaTest.java` | Disponibilidad, solapamientos y transiciones como lógica pura |
| `service/ReglasPagoTest.java` | Validación de tarjeta y simulación del pago |
| `controller/ApiCitasTest.java` | Los endpoints con MockMvc: 200, 201, 401, 403 y 409 |
| `repository/CitaRepositoryTest.java` | Las consultas JPA sobre la base de prueba |

### 4. Pruebas del frontend (Vitest + React Testing Library)

```powershell
cd frontend
npm install                                           # solo la primera vez
npm test                                              # las 490 pruebas
npx vitest run src/pages/citas/MisCitas.test.jsx      # un archivo
npx vitest run -t "24 h"                              # solo las pruebas cuyo nombre contiene "24 h"
npm run test:coverage                                 # cobertura
start coverage\index.html                             # abrir el informe de cobertura
npm run test:watch                                    # modo observación mientras se edita
```

Hoy hay 1 prueba que falla por la fecha: `Reportes.test.jsx` ("al cambiar el rango…"). Si la ven, explicar que depende del día actual y se arregla fijando el reloj con `vi.setSystemTime`.

### 5. Todo de una vez

```powershell
.\scripts\verificar.ps1                  # backend, pruebas mutantes (PIT), frontend y humo en Docker
.\scripts\verificar.ps1 -Solo backend    # solo JUnit de los 3 servicios
```

Termina con una tabla PASA/FALLA y una línea VEREDICTO. Las **pruebas mutantes (PIT)** cambian a propósito el código de cálculo (por ejemplo `>` por `>=`) y comprueban que alguna prueba falle: miden si las pruebas detectan errores, no solo si recorren líneas.

### 6. Frontend en modo desarrollo

```powershell
cd frontend
npm run dev        # http://localhost:5173, con el proxy de Vite hacia 8081, 8082 y 8083
```

Necesita los microservicios arriba (`docker compose up -d mysql ms-usuarios ms-citas ms-clinica`). Hasta que entre el commit de Gabriel, crear `frontend\.env.local` con `VITE_API_MODE=api`, porque el valor por defecto todavía es `local`.

### 7. Mostrar la base de datos (MySQL)

```powershell
docker compose exec mysql mysql -u nutrivida -p nutrivida_citas     # pide la clave: no mostrarla en pantalla
```

Dentro de MySQL:

```sql
SHOW TABLES;
DESCRIBE cita;
SELECT id, paciente_id, nutricionista_id, fecha, hora, estado FROM cita ORDER BY fecha DESC LIMIT 5;
SELECT id, estado, ultimos4 FROM pago ORDER BY id DESC LIMIT 5;
SELECT * FROM historial_cita WHERE cita_id = 'C0001';
EXIT;
```

Los otros esquemas son `nutrivida_usuarios` (tabla `usuario`) y `nutrivida_clinica` (tablas `servicio`, `ficha`, `medicion`). Antes de la defensa, confirmar los nombres de columna con `DESCRIBE`.

### 8. Probar la seguridad desde la consola (401, 403 y 200)

```powershell
# Login: guarda el token de Javiera (PACIENTE) en una variable
$t = (Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/auth/login -ContentType 'application/json' -Body '{"correo":"javiera.soto@correo.cl","clave":"Paciente2026!"}').token

curl.exe -i http://localhost:8080/api/citas/mias                                   # 401: sin token
curl.exe -i -H "Authorization: Bearer $t" http://localhost:8080/api/citas          # 403: el paciente no ve todas las citas
curl.exe -i -H "Authorization: Bearer $t" http://localhost:8080/api/citas/mias     # 200: sus propias citas
curl.exe -i "http://localhost:8080/api/disponibilidad?nutricionistaId=NUT001&fecha=2026-12-10"   # 200 sin token: es público (comillas por el &)
```

Para decir: un 200 en una ruta **pública** no demuestra autenticación; la prueba es la pareja 401/403 en una ruta protegida.

Para leer el contenido del token (no la firma): pegar el valor de `$t` en `jwt.io` o correr:

```powershell
[Text.Encoding]::UTF8.GetString([Convert]::FromBase64String(($t.Split('.')[1] + '==').Substring(0, (($t.Split('.')[1].Length + 3) -band -4))))
```

### 9. Demostrar la persistencia (la observación del profesor)

1. Crear un registro desde la app (por ejemplo, un paciente de prueba en Administración → Usuarios)
2. Mostrarlo con un `SELECT` en MySQL (punto 7)
3. `docker compose stop frontend ms-usuarios ms-citas ms-clinica` y después `docker compose restart mysql`
4. `docker compose up -d`, entrar de nuevo y mostrar que el registro sigue, en la app y con el `SELECT`

### 10. Encontrar código rápido durante la defensa

| Para qué | Cómo |
| --- | --- |
| Abrir un archivo por nombre | VS Code: `Ctrl+P` y escribir `CitaService` |
| Ir a una línea | `Ctrl+G` y el número |
| Buscar en todo el proyecto | `Ctrl+Shift+F` |
| Ir a la definición de un método | `F12` sobre el nombre |
| Ver todos los comentarios de estudio | `git grep -n "DEFENSA EP3"` |
| Ver las preguntas de un compañero | `git grep -n "\[Gabriel ·"` o `git grep -n "\[Catalina ·"` |

---

# NutriVida · Clínica Nutricional (EP3)

DSY1104 Desarrollo Fullstack II · Forma D "Clínica Nutricional NutriVida", Temuco · Sección 005 · 2026-2.

Aplicación web de la clínica: catálogo de servicios, solicitud y pago simulado de citas, agendas, fichas nutricionales y administración, con 4 roles (paciente, secretaria, nutricionista y administrador). Frontend React integrado por REST con 3 microservicios Spring Boot y MySQL, con autenticación JWT y control de acceso por rol.

| Integrante | Módulo | Backend | Frontend |
| --- | --- | --- | --- |
| Gabriel | Acceso y administración | `backend/ms-usuarios` (:8081) | acceso, contenido, `auth.js`, `usuariosService` |
| Simon | Citas y pago | `backend/ms-citas` (:8082) | citas, `citasService`, `pagosService` |
| Catalina | Clínica | `backend/ms-clinica` (:8083) | clínica, `serviciosService`, `fichasService` |

## Repositorio

Un solo repositorio con el frontend y el backend en carpetas separadas:

| Carpeta | Contenido |
| --- | --- |
| [`frontend/`](frontend/) | **Frontend**: React 19 + Vite, React Router 7, Bootstrap 5, Vitest. `nginx.conf` sirve el build y hace de proxy de `/api` |
| [`backend/`](backend/) | **Backend**: `ms-usuarios`, `ms-citas` y `ms-clinica` (Spring Boot 4.1, Java 21, JPA, Spring Security + JWT, Swagger) |
| [`database/`](database/) | Esquemas y semillas de MySQL 8.4 (uno por microservicio) |
| [`scripts/`](scripts/) | `levantar.ps1` / `levantar.sh` (arranque en un paso) y `verificar.ps1` (pruebas y humo) |
| [`documentacion/`](documentacion/) | Documento de integración, manual de usuario, ERS y contrato |
| `docker-compose.yml` | MySQL + 3 microservicios + frontend, con healthchecks |

## Ejecutar (solo se necesita Docker)

Requisito: Docker Desktop (Windows y macOS) o Docker Engine (Linux). Java, Maven y Node van dentro de las imágenes.

```powershell
git clone https://github.com/Sandy-Yera/NutriVida_Proyect.git
cd NutriVida_Proyect
.\scripts\levantar.ps1      # Windows (PowerShell)
./scripts/levantar.sh       # Linux, macOS o Git Bash
```

Si en otro PC Windows dice que la ejecución de scripts está deshabilitada, en la misma ventana:

```powershell
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass -Force   # solo esta ventana, sin admin
.\scripts\levantar.ps1
```

El script crea `.env` desde `.env.example` con un `JWT_SECRET` aleatorio (si no existe), ejecuta `docker compose up -d --build`, espera a que los servicios queden *healthy* y muestra las URLs. La primera vez tarda varios minutos.

Sin el script: `copy .env.example .env` (o `cp`), definir `JWT_SECRET` (32 caracteres o más) y `docker compose up -d --build`.

| Qué | URL |
| --- | --- |
| Aplicación | http://localhost:8080 |
| Swagger ms-usuarios | http://localhost:8081/swagger-ui.html |
| Swagger ms-citas | http://localhost:8082/swagger-ui.html |
| Swagger ms-clinica | http://localhost:8083/swagger-ui.html |

Volver a los datos de demostración: `docker compose down -v` y de nuevo el script.

### Cuentas de demostración

Credenciales ficticias de las semillas (`database/01_usuarios.sql`). En Swagger: `POST /api/auth/login` en :8081, copiar el `token` y pegarlo en **Authorize**.

| Rol | Correo | Contraseña |
| --- | --- | --- |
| Administrador | admin@nutrivida.cl | Admin2026! |
| Secretaria | recepcion@nutrivida.cl | Recepcion2026! |
| Nutricionista | cfuentes@nutrivida.cl (también rsepulveda, dmorales, faraya) | Nutri2026! |
| Paciente | javiera.soto@correo.cl (también tomas.h, ana.perez) | Paciente2026! |
| Paciente desactivado | pedro.lagos@correo.cl | Paciente2026! |

Pago simulado: 4242 4242 4242 4242 (aprobada) · 4000 0000 0000 0002 (rechazada).

## Pruebas

| Qué | Comando | Resultado |
| --- | --- | --- |
| Todo (JUnit en Docker, Vitest, contenedores y humo) | `.\scripts\verificar.ps1` | Tabla PASA/FALLA |
| JUnit de un microservicio | `cd backend\ms-usuarios; .\mvnw.cmd test` | ms-usuarios 78 · ms-citas 156 · ms-clinica 81 |
| Frontend | `cd frontend; npm ci; npm test` | 490 pruebas |

## Documentación

| Documento | Para qué |
| --- | --- |
| [Documento de integración frontend–backend](documentacion/documento-integracion.md) | Arquitectura, componentes, flujo REST, configuración, pasos y pruebas de integración |
| [Manual de usuario](documentacion/manual-usuario.md) | Uso por módulo y por rol, con capturas |
| [Contrato del backend](documentacion/ep3/contrato-backend.md) | Errores, JWT, roles, puertos e integridad comunes a los 3 servicios |
| [Registro de integración](documentacion/integracion-ep3.md) | Detalle por módulo y decisiones técnicas |
| [ERS V3](documentacion/ers/) | Requisitos por módulo |

## Flujo de Git

- Una rama por integrante (`gabriel-ep3`, `catalina-ep3`, `simon-ep3`) y unión a `main` con `git merge --no-ff`, nunca squash.
- Mensajes `tipo(módulo): qué cambió` (feat, fix, test, docs, style, refactor, chore).
- Nunca se suben secretos: el `.env` real está en `.gitignore`; solo se versiona `.env.example`.
