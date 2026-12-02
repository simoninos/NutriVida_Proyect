# Defensa EP3 · Índice de estudio

Copia de estudio de NutriVida con comentarios `DEFENSA EP3` en los archivos clave. Cada archivo comentado empieza con sus preguntas probables y la respuesta corta. **No es el repositorio de entrega**: no subir estos comentarios al repo del grupo.

Cómo estudiar: lee la pregunta, tápate la respuesta, contesta en voz alta con la plantilla (respuesta directa · cómo funciona · fragmento · caso real · límite) y después compara.

Buscar todos los comentarios: `git grep -n "DEFENSA"`

## Simón · ms-citas, citas y pagos

- **Experto** · ¿Por qué una sola sentencia y no INSERT y después SELECT FOR UPDATE?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/AgendaDiaRepository.java`
  <details><summary>Respuesta</summary>Porque serían dos bloqueos, y dos reservas simultáneas podrían quedar esperándose mutuamente (deadlock).</details>
- **Experto** · ¿Qué es público en ms-citas y por qué?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/SecurityConfig.java`
  <details><summary>Respuesta</summary>Swagger y GET /api/disponibilidad (cualquier visitante puede ver horas libres). Ojo: un 200 en una ruta pública no demuestra autenticación; para eso se usa /api/citas/mias.</details>
- **Experto** · En cambiarEstado no hay ningún save(). ¿Cómo se guarda el cambio?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/CitaService.java`
  <details><summary>Respuesta</summary>La cita se leyó dentro de la transacción, así que Hibernate la administra. Al hacer COMMIT detecta los atributos modificados y genera el UPDATE solo (dirty checking).</details>
- **Experto** · ¿Cómo se generan los ids C0006, P0006 sin repetirse?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/CitaService.java`
  <details><summary>Respuesta</summary>siguienteId lee el contador con bloqueo (contadores.bloquear), así dos reservas simultáneas nunca reciben el mismo número.</details>
- **Experto** · ¿Por qué no hay FOREIGN KEY hacia usuarios o nutricionistas?  
  `database/02_citas.sql`
  <details><summary>Respuesta</summary>Porque están en otros esquemas de otros microservicios. Cada microservicio es dueño de sus datos.</details>
- **Experto** · ¿Por qué recargar la lista y no cambiar el estado localmente?  
  `frontend/src/pages/citas/MisCitas.jsx`
  <details><summary>Respuesta</summary>Para mostrar lo que realmente quedó en la base, por ejemplo si la secretaria la modificó entretanto.</details>
- **Experto** · ¿Qué queda sin cubrir en el pago? (la trampa de la EP2)  
  `frontend/src/pages/citas/Pago.jsx`
  <details><summary>Respuesta</summary>Es simulado: no hay banco real ni 3-D Secure, las tarjetas de prueba son fijas (4242 aprueba, 0002 rechaza) y no se prueba una caída de red a mitad del pago. 100% de cobertura mide líneas, no escenarios.</details>
- **IE2** · ¿Por qué el asistente guarda su estado en sessionStorage?  
  `frontend/src/pages/citas/SolicitarCita.jsx`
  <details><summary>Respuesta</summary>Para no perder los pasos ya completados si se recarga antes de pagar. Es estado de la interfaz, no datos de negocio, así que está permitido.</details>
- **IE3.1.2** · ¿Qué representa esta clase y cómo llega a MySQL?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Cita.java`
  <details><summary>Respuesta</summary>Es la entidad JPA de la tabla cita (@Entity @Table). Hibernate traduce cada save() a un INSERT o UPDATE sobre nutrivida_citas.cita. Las tablas las crea database/02_citas.sql; con ddl-auto=validate, Hibernate solo comprueba que esta clase calce con la tabla.</details>
- **IE3.1.2** · ¿Por qué pacienteId y nutricionistaId son String y no relaciones @ManyToOne?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Cita.java`
  <details><summary>Respuesta</summary>Porque el paciente vive en ms-usuarios y el nutricionista en ms-clinica, cada uno con su propio esquema. Entre microservicios no hay claves foráneas: se guarda el id por valor y la consistencia la cuida el service, que le pregunta al otro microservicio por REST. Límite: si se borra el paciente, la cita queda huérfana.</details>
- **IE3.1.2** · ¿Qué relaciones JPA tiene la cita?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Cita.java`
  <details><summary>Respuesta</summary>@OneToOne con Pago (pago_id UNIQUE: un pago respalda una sola cita) y @OneToMany con HistorialCita y Recordatorio, con cascade ALL y orphanRemoval: al borrar la cita se borran su historial y su recordatorio.</details>
- **IE3.1.2** · ¿Para qué existe la tabla agenda_dia si no guarda datos?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/AgendaDiaRepository.java`
  <details><summary>Respuesta</summary>Es un candado. bloquear() hace INSERT ... ON DUPLICATE KEY UPDATE: crea la fila del nutricionista y el día, o la toma si ya existe, y en ambos casos la deja bloqueada hasta el COMMIT. Dos reservas del mismo día con el mismo nutricionista se hacen una después de la otra.</details>
- **IE3.1.2** · ¿Por qué se bloquea el día y no la cita?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/AgendaDiaRepository.java`
  <details><summary>Respuesta</summary>Porque la cita nueva todavía no existe: no hay fila que bloquear. Bloquear el día cubre también citas que se pisan por duración aunque empiecen a distinta hora.</details>
- **IE3.1.2** · ¿Por qué no hay SQL en métodos como findByPacienteIdOrderByFechaAscHoraAsc?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/CitaRepository.java`
  <details><summary>Respuesta</summary>Son consultas derivadas de Spring Data JPA: Spring lee el nombre y genera SELECT * FROM cita WHERE paciente_id=? ORDER BY fecha, hora. Devuelve LAS CITAS del paciente (Mis citas), no al paciente. Cuando el nombre no alcanza, se usa @Query (ver buscar y bloquear).</details>
- **IE3.1.2** · ¿Qué hace bloquear(id) con @Lock(PESSIMISTIC_WRITE)?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/CitaRepository.java`
  <details><summary>Respuesta</summary>Genera SELECT ... FOR UPDATE: la fila queda bloqueada hasta el COMMIT. Si la secretaria confirma mientras el paciente cancela, los dos cambios se hacen de a uno y el segundo ve el estado que dejó el primero.</details>
- **IE3.1.2** · ¿Cómo se evita que dos pacientes reserven la misma hora? (la pregunta más probable)  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/CitaService.java`
  <details><summary>Respuesta</summary>1) crear es @Transactional. 2) agendas.bloquear toma el candado del día hasta el COMMIT. 3) exigirHoraLibre busca las citas que ocupan agenda y usa ReglasCita.horariosDisponibles, la misma función de GET /api/disponibilidad. 4) Si la hora ya no está: 409. 5) Si está libre: se simula el pago, se guarda el Pago y la Cita queda PENDIENTE. Caso: Javiera y Tomás piden las 10:00 con Carolina al mismo tiempo; el primero recibe 201 y el segundo 409.</details>
- **IE3.1.2** · ¿Para qué sirve noRollbackFor = PagoRechazadoException.class?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/CitaService.java`
  <details><summary>Respuesta</summary>Para que un pago rechazado quede guardado como evidencia del intento aunque no se cree la cita. Es la excepción a la regla de todo o nada.</details>
- **IE3.1.2** · ¿Qué reglas aplica cambiarEstado al cancelar?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/CitaService.java`
  <details><summary>Respuesta</summary>1) La cita existe (404). 2) Es tuya: exigirCitaPropia (403). 3) Tu rol puede pedir ese estado (403). 4) La transición es válida: PENDIENTE o CONFIRMADA -> CANCELADA sí; desde un estado final no (409). 5) Faltan más de 24 h, solo para el paciente (409). 6) Queda en el historial y el pago pasa a REEMBOLSADO.</details>
- **IE3.1.2** · ¿Por qué las reglas están en una clase aparte con métodos static?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasCita.java`
  <details><summary>Respuesta</summary>Son lógica pura, sin base de datos ni Spring: se prueban en ReglasCitaTest sin levantar nada. Es la traducción a Java de utils/citas.js de la EP2.</details>
- **IE3.1.2** · ¿Qué transiciones de estado existen?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasCita.java`
  <details><summary>Respuesta</summary>PENDIENTE -> CONFIRMADA o CANCELADA. CONFIRMADA -> ATENDIDA, INASISTENCIA o CANCELADA. ATENDIDA, CANCELADA e INASISTENCIA son finales. Ojo: una CONFIRMADA sí se puede cancelar.</details>
- **IE3.1.2** · ¿Qué hace cada rol con una cita?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasCita.java`
  <details><summary>Respuesta</summary>PACIENTE solo cancela (o reprograma). SECRETARIA confirma, cancela o marca inasistencia. NUTRICIONISTA marca atendida o inasistencia en su agenda. ADMIN puede todo.</details>
- **IE3.1.2** · ¿Qué significa que el modelo esté en 3FN?  
  `database/02_citas.sql`
  <details><summary>Respuesta</summary>Cada dato vive en un solo lugar: los estados en su tabla, el pago separado de la cita, el historial aparte, y nada derivado guardado (como el IMC). No hay columnas que dependan de otra columna que no sea la clave.</details>
- **IE3.1.2** · ¿Qué se guarda de la tarjeta?  
  `frontend/src/pages/citas/Pago.jsx`
  <details><summary>Respuesta</summary>Solo los 4 últimos dígitos (ReglasPago.ultimos4). El número completo nunca se guarda ni se devuelve. Riesgo si se guardara: robo de datos de pago y violación de PCI-DSS.</details>
- **IE3.2.3** · Explica PATCH /api/citas/{id}/estado: método, entrada, respuesta y errores.  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/CitaController.java`
  <details><summary>Respuesta</summary>PATCH porque cambia un solo campo. Entrada: id en la ruta (@PathVariable) y {"estado":"CANCELADA"} validado con @Valid. 200 con la cita; 401 sin token; 403 si no es tuya o tu rol no puede; 404 si no existe; 409 si la transición no vale o faltan menos de 24 h. Todos los errores con el mismo JSON de GlobalExceptionHandler.</details>
- **IE3.2.3** · ¿Cuál es el CRUD de citas?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/CitaController.java`
  <details><summary>Respuesta</summary>C: POST /api/citas (201). R: GET /mias, /agenda, /{id} y GET /api/citas con filtros. U: PATCH /{id}/estado y PATCH /{id}/reprogramar. D: DELETE /{id}, solo ADMIN y solo citas canceladas (204; si no, 409).</details>
- **IE3.2.3** · ¿Cómo funcionan los filtros opcionales de GET /api/citas?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/CitaRepository.java`
  <details><summary>Respuesta</summary>En buscar(...), cada condición es (:param is null or campo = :param): si el filtro no viene, no restringe.</details>
- **IE3.2.4** · ¿Cómo se comunica ms-citas con ms-clinica?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ClinicaHttp.java`
  <details><summary>Respuesta</summary>Por REST: pide el horario del nutricionista y la duración del servicio (GET /api/nutricionistas/{id} y /api/servicios/{codigo}). Si ms-clinica no responde, lanza una excepción que termina en 503. En las pruebas este cliente se reemplaza por un mock.</details>
- **IE3.2.4** · Recorre la cancelación de una cita desde el botón hasta la base.  
  `frontend/src/pages/citas/MisCitas.jsx`
  <details><summary>Respuesta</summary>Botón -> DialogoConfirmacion -> confirmarCancelacion -> cambiarEstado(id, "CANCELADA") -> apiFetch PATCH /api/citas/{id}/estado con Bearer -> Vite o Nginx -> ms-citas -> CitaService.cambiarEstado -> COMMIT en MySQL. Si sale bien, recargarCitas pide la lista de nuevo y setDatos actualiza el estado: React vuelve a dibujar sin F5. setAviso muestra "Cita cancelada. El pago quedó reembolsado". Si falla, el catch muestra error.message.</details>
- **IE3.2.4** · ¿Cómo llegan las horas disponibles a la pantalla?  
  `frontend/src/pages/citas/SolicitarCita.jsx`
  <details><summary>Respuesta</summary>useHorasLibres llama a GET /api/disponibilidad?nutricionistaId&fecha, que es público. El backend calcula los bloques libres con la misma función que usa al crear, así no se ofrece una hora que después se rechace (salvo que otro paciente la tome antes: 409).</details>
- **IE3.2.4** · ¿Por qué los componentes no llaman a fetch directamente?  
  `frontend/src/services/citasService.js`
  <details><summary>Respuesta</summary>Porque el service es el contrato: los componentes llaman a cambiarEstado, listarCitas, etc., y no saben cómo se habla con el backend. Así se pasó de localStorage (EP2) a la API (EP3) sin tocar los componentes, y en las pruebas se simula el service con vi.mock.</details>
- **IE3.3.4** · Da un ejemplo de hasRole y uno de hasAnyRole.  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/CitaController.java`
  <details><summary>Respuesta</summary>hasRole('ADMIN'): GET /estadisticas y DELETE /{id}. hasAnyRole('SECRETARIA','ADMIN'): GET /api/citas. hasRole('PACIENTE'): POST /api/citas y GET /mias. hasAnyRole es un O lógico.</details>
- **IE3.3.4** · Si el token dura 8 h, ¿cómo se bloquea a una cuenta desactivada antes?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/VerificadorCuenta.java`
  <details><summary>Respuesta</summary>En cada petición con token válido, el filtro le pregunta a ms-usuarios si la cuenta sigue activa. La respuesta se recuerda 30 s por usuario, así que el acceso se pierde a más tardar 30 s después.</details>
- **IE3.3.6** · ¿Por qué se revisa la regla de 24 h también en el frontend?  
  `frontend/src/pages/citas/MisCitas.jsx`
  <details><summary>Respuesta</summary>Para avisar antes y no hacer una petición inútil. Pero la regla que manda es la del backend (409), porque el frontend se puede saltar.</details>

## Todos · lo que cualquiera puede recibir

- **Experto** · ¿Por qué el frontend no habla con MySQL?  
  `docker-compose.yml`
  <details><summary>Respuesta</summary>Porque el navegador no debe tener credenciales de la base. React solo llama a la API REST y cada microservicio es el único que toca su esquema.</details>
- **Experto** · ¿Por qué localStorage y no sessionStorage como en el taller?  
  `frontend/src/auth/auth.js`
  <details><summary>Respuesta</summary>localStorage sobrevive al cerrar la pestaña, así el paciente vuelve al día siguiente sin volver a entrar. El riesgo es XSS, acotado porque el token vence a las 8 h. La mejora sería una cookie HttpOnly, Secure y SameSite.</details>
- **Experto** · ¿Qué pasa si al recargar el backend está apagado?  
  `frontend/src/auth/auth.js`
  <details><summary>Respuesta</summary>Punto débil conocido: si /me falla por red, hoy se mantiene la sesión guardada (las peticiones siguientes igual fallan con el error). La mejora, que pide el taller S15, es no darla por válida y ofrecer Reintentar.</details>
- **IE3.1.2** · ¿Por qué registrarCambio está en la entidad y no en el service?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Cita.java`
  <details><summary>Respuesta</summary>Porque cambia el estado y agrega la entrada al historial en el mismo paso, así no puede existir un cambio sin registro. Validar si la transición es posible sí lo hace el service, con ReglasCita.</details>
- **IE3.1.2** · ¿Por qué el profesor observó H2 y qué cambiaron?  
  `backend/ms-citas/src/main/resources/application.properties`
  <details><summary>Respuesta</summary>H2 venía del laboratorio de DoggySpa (la infografía del curso lo llama persistencia de laboratorio) y quedó como perfil por defecto, con create-drop: al apagar se borraba todo. Ahora la base por defecto es MySQL con ddl-auto=validate, y H2 queda solo para pruebas.</details>
- **IE3.1.2** · ¿Diferencia entre create-drop y validate?  
  `backend/ms-citas/src/main/resources/application.properties`
  <details><summary>Respuesta</summary>create-drop crea las tablas al arrancar y las borra al apagar. validate no toca nada: solo verifica que las entidades calcen con las tablas de los scripts SQL; si no calzan, el servicio no arranca.</details>
- **IE3.1.2** · ¿Cómo se demuestra que los datos persisten?  
  `docker-compose.yml`
  <details><summary>Respuesta</summary>MySQL guarda en el volumen mysql-datos. Se crea un registro, se detienen front y back, se reinicia mysql (docker compose restart mysql, nunca down -v), se vuelve a levantar y el SELECT lo sigue mostrando.</details>
- **IE3.2.3** · ¿Qué es @RestControllerAdvice y para qué sirve aquí?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/exception/GlobalExceptionHandler.java`
  <details><summary>Respuesta</summary>Captura las excepciones de todos los controladores y las convierte en un JSON común: timestamp, status, error, mensaje y ruta. Los 3 microservicios responden errores con el mismo formato, y el frontend muestra siempre el campo mensaje.</details>
- **IE3.2.4** · ¿Qué es CORS y por qué casi no aplica?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/SecurityConfig.java`
  <details><summary>Respuesta</summary>Regla del NAVEGADOR que bloquea leer respuestas de otro origen; el servidor solo declara qué orígenes permite. Con el proxy de Vite o con Nginx todo sale del mismo origen. No protege a la API: Postman lo ignora.</details>
- **IE3.2.4** · ¿Qué hace Nginx en Docker?  
  `frontend/nginx.conf`
  <details><summary>Respuesta</summary>Sirve el build de React (try_files ... /index.html para que funcionen las rutas de React Router) y reparte /api/... a cada microservicio. Si uno está caído, responde 503 con el mismo JSON de error.</details>
- **IE3.2.4** · ¿Qué hace apiFetch?  
  `frontend/src/services/http.js`
  <details><summary>Respuesta</summary>Es el único punto por donde React llama al backend: arma la URL, agrega Authorization: Bearer <token>, envía el JSON y convierte la respuesta. Si viene un error, lanza una excepción con el campo mensaje del backend, que es lo que ve el usuario.</details>
- **IE3.2.4** · ¿Para qué sirve el proxy de Vite?  
  `frontend/vite.config.js`
  <details><summary>Respuesta</summary>En desarrollo, redirige /api/citas a localhost:8082, /api/usuarios a 8081, etc. Para el navegador todo viene de localhost:5173, así que no hay CORS. Replica las mismas rutas que tiene Nginx en Docker.</details>
- **IE3.3.4** · ¿Qué hace @PreAuthorize y en qué se diferencia de RutaProtegida?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/CitaController.java`
  <details><summary>Respuesta</summary>@PreAuthorize protege ENDPOINTS en el backend: antes de ejecutar el método, Spring revisa el rol del JWT y si no calza responde 403. RutaProtegida protege PÁGINAS en React y solo redirige: no es seguridad real.</details>
- **IE3.3.4** · ¿Dónde se crea, se valida y se usa el JWT?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/JwtFiltro.java`
  <details><summary>Respuesta</summary>Se CREA solo en ms-usuarios (JwtService.generar: HS256, 8 h, claims sub, rol, nombre y nutricionistaId). Se VALIDA en cada microservicio con el mismo JWT_SECRET, en este filtro. Se USA para dejar al usuario en el SecurityContext con ROLE_<rol>, que es lo que revisa @PreAuthorize.</details>
- **IE3.3.4** · ¿El token está cifrado?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/JwtFiltro.java`
  <details><summary>Respuesta</summary>No, está FIRMADO. Cualquiera puede leer el payload (Base64), pero nadie puede cambiarlo sin el secreto: si alguien cambia rol a ADMIN, la firma deja de calzar y responde 401. Por eso nunca lleva la clave.</details>
- **IE3.3.4** · ¿Qué pasa si el token venció o es falso?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/JwtFiltro.java`
  <details><summary>Respuesta</summary>Se guarda el motivo en la petición y no se autentica. ManejadorErroresSeguridad responde 401 con "Tu sesión expiró" o "La sesión no es válida", y el frontend cierra la sesión.</details>
- **IE3.3.4** · ¿Qué significa STATELESS?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/SecurityConfig.java`
  <details><summary>Respuesta</summary>Que el servidor no guarda sesiones en memoria: cada petición trae su JWT y el filtro lo valida. La sesión vive en el navegador (localStorage). Por eso cualquier microservicio puede validar el token por su cuenta.</details>
- **IE3.3.4** · ¿Por qué está desactivado CSRF?  
  `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/SecurityConfig.java`
  <details><summary>Respuesta</summary>CSRF aprovecha las cookies que el navegador manda solo. Aquí el token va en el header Authorization, que el navegador no agrega por su cuenta, así que ese ataque no aplica.</details>
- **IE3.3.5** · ¿Para qué sirve GET /api/auth/me?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/AuthService.java`
  <details><summary>Respuesta</summary>Para que el frontend confirme al recargar (F5) que el token sigue válido y obtenga los datos actuales del usuario desde el servidor. Sin token o con token vencido: 401.</details>
- **IE3.3.5** · ¿Para qué está <SesionExpirada /> arriba de todo?  
  `frontend/src/App.jsx`
  <details><summary>Respuesta</summary>Escucha el evento de sesión expirada que emite http.js ante un 401 y lleva al login con el aviso, esté el usuario en la página que esté.</details>
- **IE3.3.5** · ¿Dónde vive la sesión y qué pasa al recargar (F5)?  
  `frontend/src/auth/auth.js`
  <details><summary>Respuesta</summary>El token (tokenSesion) y la sesión se guardan en localStorage, que no se borra al recargar. Al iniciar la app, verificarSesion llama a GET /api/auth/me para confirmar que sigue válido y actualizar los datos.</details>
- **IE3.3.5** · Si el frontend lee el exp del token, ¿valida el token?  
  `frontend/src/auth/token.js`
  <details><summary>Respuesta</summary>No. Solo lee el vencimiento para no mandar un token que ya expiró. La firma la valida el backend; el frontend no tiene el secreto.</details>
- **IE3.3.5** · ¿Qué pasa con un 401 y con un 403?  
  `frontend/src/services/http.js`
  <details><summary>Respuesta</summary>401: se borran el token y la sesión y se emite el evento de sesión expirada (va al login con el aviso). 403: se muestra el mensaje SIN cerrar la sesión, porque el usuario sigue siendo válido. Es lo que pide el taller S15.</details>
- **IE3.3.6** · ¿Cómo está organizado el enrutamiento?  
  `frontend/src/App.jsx`
  <details><summary>Respuesta</summary>App.jsx junta las rutas de cada módulo (rutas/rutasAcceso, rutasCitas y rutasClinica) dentro de LayoutPrincipal. Todo /admin va envuelto una sola vez en <RutaProtegida roles={["ADMIN"]}> con LayoutAdmin. Cada módulo protege sus propias rutas: por ejemplo, rutasCitas usa protegida(["PACIENTE"], <MisCitas />).</details>
- **IE3.3.6** · ¿Cómo se restringen las páginas por rol?  
  `frontend/src/components/comunes/RutaProtegida.jsx`
  <details><summary>Respuesta</summary>Cada ruta privada en App.jsx va envuelta en <RutaProtegida roles={[...]}>. Sin sesión: <Navigate to="/login"> guardando la ruta de origen. Con un rol que no corresponde: vuelve al inicio con "No tienes acceso a esa sección".</details>
- **IE3.3.6** · ¿Por qué no basta con esto?  
  `frontend/src/components/comunes/RutaProtegida.jsx`
  <details><summary>Respuesta</summary>Porque el frontend es experiencia de usuario, no seguridad: se puede editar el localStorage o llamar a la API con Swagger o curl. Si alguien cambia su rol a ADMIN en el navegador, ve el menú, pero cada petición responde 403, porque el rol que vale es el que viene firmado en el JWT.</details>

## Gabriel · ms-usuarios, acceso y JWT

- **Experto** · ¿Por qué el error es el mismo si falla el correo o la clave?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/AuthService.java`
  <details><summary>Respuesta</summary>Para no revelar qué correos existen en el sistema (enumeración de usuarios).</details>
- **IE3.1.2** · ¿Por qué el usuario no guarda la contraseña?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/model/Usuario.java`
  <details><summary>Respuesta</summary>Guarda solo el hash BCrypt de 60 caracteres en la columna clave. Y UsuarioRespuesta nunca lo devuelve.</details>
- **IE3.1.2** · ¿Cómo se guarda el rol?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/model/Usuario.java`
  <details><summary>Respuesta</summary>Es un enum (ADMIN, SECRETARIA, NUTRICIONISTA, PACIENTE) guardado como texto. El JWT lo lleva como texto y Spring lo ve como ROLE_X.</details>
- **IE3.1.2** · ¿Por qué DELETE responde 409 con una cuenta activa?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/UsuarioService.java`
  <details><summary>Respuesta</summary>Regla de negocio: primero hay que desactivarla, para no borrar por error una cuenta en uso. Además, el admin no puede eliminarse ni desactivarse a sí mismo (403).</details>
- **IE3.1.2** · ¿Qué validaciones hay al crear un usuario?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/UsuarioService.java`
  <details><summary>Respuesta</summary>Correo y RUT únicos (409 si se repiten), formato con @Valid en los DTO (400), clave guardada con BCrypt, y un nutricionista solo se puede vincular a un usuario.</details>
- **IE3.3.4** · ¿Qué hace BCrypt y por qué no se puede desencriptar?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/config/ClaveConfig.java`
  <details><summary>Respuesta</summary>Es un hash de un solo sentido, con sal aleatoria por contraseña y lento a propósito (factor de costo 10). La sal hace inútiles las tablas precalculadas. El login no descifra: usa matches().</details>
- **IE3.3.4** · ¿Qué lleva el token de NutriVida?  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/JwtService.java`
  <details><summary>Respuesta</summary>Header con HS256. Payload: sub (id), rol, nombre, nutricionistaId si corresponde y exp (8 h). Firma HMAC con JWT_SECRET, que sale de una variable de entorno y nunca se sube al repositorio. Nunca lleva la clave.</details>
- **IE3.3.4** · Recorre un login completo.  
  `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/AuthService.java`
  <details><summary>Respuesta</summary>POST /api/auth/login con correo y clave. Se busca el usuario y se compara con codificador.matches(clave, hash): BCrypt toma la sal del hash guardado, hashea lo escrito y compara. Si la cuenta está desactivada: 403. Si todo está bien, JwtService firma el token y se devuelve con los datos del usuario.</details>

## Catalina · ms-clinica, fichas y servicios

- **IE3.1.2** · ¿Por qué la medición no guarda el IMC?  
  `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Medicion.java`
  <details><summary>Respuesta</summary>Porque es un dato derivado (peso / talla²). Guardarlo rompería la 3FN y podría quedar inconsistente si se corrige el peso. Se calcula al mostrarlo (utils/clinica.js en el frontend).</details>
- **IE3.1.2** · ¿Por qué peso_kg es BigDecimal y no double?  
  `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Medicion.java`
  <details><summary>Respuesta</summary>Para guardar el valor decimal exacto (precision 5, scale 1) sin errores de redondeo de punto flotante.</details>
- **IE3.1.2** · ¿Por qué crear una ficha puede responder 409?  
  `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/FichaService.java`
  <details><summary>Respuesta</summary>Porque cada paciente tiene una sola ficha: si ya existe, es un conflicto.</details>
- **IE3.2.3** · ¿Por qué los servicios no tienen DELETE?  
  `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/ServicioService.java`
  <details><summary>Respuesta</summary>Porque las citas guardan el código del servicio: si se borrara, quedarían citas apuntando a nada. Se desactiva (activo=false) y sale del catálogo, pero el historial se mantiene.</details>
- **IE3.3.4** · ¿Cómo se evita que un nutricionista vea la ficha de un paciente ajeno?  
  `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/FichaService.java`
  <details><summary>Respuesta</summary>Además de @PreAuthorize, el service revisa la propiedad: exigirLectura y exigirEscritura comprueban que la ficha sea del nutricionista a cargo (aCargo). Si no: 403 "Solo el nutricionista a cargo puede modificar esta ficha". El paciente solo ve la suya; el admin ve todas.</details>

## Anexo · Todos los demás archivos

Cada archivo de código tiene ahora su cabecera `DEFENSA EP3`. Estas son las preguntas generadas para el resto, agrupadas por persona.

### Simón

- **IE3.2.4** · ¿Qué hace ChipEstado.jsx y de dónde saca los datos? · `frontend/src/components/citas/ChipEstado.jsx`
- **IE3.2.4** · ¿Qué hace PanelReprogramar.jsx y de dónde saca los datos? · `frontend/src/components/citas/PanelReprogramar.jsx`
- **Pruebas** · ¿Qué verifica ComponentesCita.test.jsx? · `frontend/src/components/citas/ComponentesCita.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/citas/ComponentesCita.test.jsx`
- **IE3.2.4** · ¿Qué hace PasosWizard.jsx y de dónde saca los datos? · `frontend/src/components/citas/PasosWizard.jsx`
- **IE3.2.4** · ¿Qué hace FormPago.jsx y de dónde saca los datos? · `frontend/src/components/citas/FormPago.jsx`
- **IE3.2.4** · ¿Qué hace TablaCitasAdmin.jsx y de dónde saca los datos? · `frontend/src/components/citas/TablaCitasAdmin.jsx`
- **IE3.2.4** · ¿Qué hace ComprobantePago.jsx y de dónde saca los datos? · `frontend/src/components/citas/ComprobantePago.jsx`
- **IE3.2.4** · ¿Qué hace HistorialCita.jsx y de dónde saca los datos? · `frontend/src/components/citas/HistorialCita.jsx`
- **IE3.2.4** · ¿Qué hace ResumenCita.jsx y de dónde saca los datos? · `frontend/src/components/citas/ResumenCita.jsx`
- **IE3.2.4** · ¿Qué hace TarjetaCita.jsx y de dónde saca los datos? · `frontend/src/components/citas/TarjetaCita.jsx`
- **Pruebas** · ¿Qué verifica SelectorHorario.test.jsx? · `frontend/src/components/citas/SelectorHorario.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/citas/SelectorHorario.test.jsx`
- **Pruebas** · ¿Qué verifica GrillaAgenda.test.jsx? · `frontend/src/components/citas/GrillaAgenda.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/citas/GrillaAgenda.test.jsx`
- **IE3.2.4** · ¿Qué hace SelectorHorario.jsx y de dónde saca los datos? · `frontend/src/components/citas/SelectorHorario.jsx`
- **IE3.2.4** · ¿Qué hace FiltroCitas.jsx y de dónde saca los datos? · `frontend/src/components/citas/FiltroCitas.jsx`
- **IE3.2.4** · ¿Qué hace GrillaAgenda.jsx y de dónde saca los datos? · `frontend/src/components/citas/GrillaAgenda.jsx`
- **Pruebas** · ¿Qué verifica pagosService.test.js? · `frontend/src/services/pagosService.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/pagosService.test.js`
- **Pruebas** · ¿Qué verifica citasService.test.js? · `frontend/src/services/citasService.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/citasService.test.js`
- **IE3.2.4** · ¿Qué funciones ofrece este service y a qué endpoints llama? · `frontend/src/services/pagosService.js`
- **Pruebas** · ¿Qué verifica pagosData.test.js? · `frontend/src/data/pagosData.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/data/pagosData.test.js`
- **IE3.2.4** · ¿Qué contiene pagosData.js? · `frontend/src/data/pagosData.js`
- **IE3.2.4** · ¿Qué contiene citasData.js? · `frontend/src/data/citasData.js`
- **Pruebas** · ¿Qué verifica citasData.test.js? · `frontend/src/data/citasData.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/data/citasData.test.js`
- **IE3.2.4** · ¿Qué contiene citas.js? · `frontend/src/data/semillas/citas.js`
- **IE3.2.4** · ¿Qué contiene pagos.js? · `frontend/src/data/semillas/pagos.js`
- **IE3.3.6** · ¿Cómo se protegen estas rutas? · `frontend/src/rutas/rutasCitas.jsx`
- **Pruebas** · ¿Qué verifica pagos.test.js? · `frontend/src/utils/pagos.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/pagos.test.js`
- **IE3.2.4** · ¿Qué queda en este archivo si las reglas ya están en ms-citas? · `frontend/src/utils/citas.js`
- **IE3.2.4** · ¿Qué contiene citas.js? · `frontend/src/utils/citas.js`
- **Pruebas** · ¿Qué verifica citas.test.js? · `frontend/src/utils/citas.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/citas.test.js`
- **IE3.2.4** · ¿Qué contiene pagos.js? · `frontend/src/utils/pagos.js`
- **Pruebas** · ¿Qué verifica PagoResultado.test.jsx? · `frontend/src/pages/citas/PagoResultado.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/PagoResultado.test.jsx`
- **Pruebas** · ¿Qué verifica MisCitas.test.jsx? · `frontend/src/pages/citas/MisCitas.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/MisCitas.test.jsx`
- **Pruebas** · ¿Qué verifica AgendaNutricionista.test.jsx? · `frontend/src/pages/citas/AgendaNutricionista.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/AgendaNutricionista.test.jsx`
- **IE3.2.4** · ¿Cómo se actualiza la agenda después de confirmar una cita? (fue pregunta en la EP2) · `frontend/src/pages/citas/AgendaSecretaria.jsx`
- **IE3.2.4** · ¿Qué hace AgendaSecretaria.jsx y de dónde saca los datos? · `frontend/src/pages/citas/AgendaSecretaria.jsx`
- **IE3.2.4** · ¿Qué hace PagoError.jsx y de dónde saca los datos? · `frontend/src/pages/citas/PagoError.jsx`
- **Pruebas** · ¿Qué verifica SolicitarCita.test.jsx? · `frontend/src/pages/citas/SolicitarCita.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/SolicitarCita.test.jsx`
- **IE3.3.6** · ¿Por qué el nutricionista solo ve sus citas? · `frontend/src/pages/citas/AgendaNutricionista.jsx`
- **IE3.2.4** · ¿Qué hace AgendaNutricionista.jsx y de dónde saca los datos? · `frontend/src/pages/citas/AgendaNutricionista.jsx`
- **Pruebas** · ¿Qué verifica PagoApi.test.jsx? · `frontend/src/pages/citas/PagoApi.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/PagoApi.test.jsx`
- **Pruebas** · ¿Qué verifica RecorridoCitas.test.jsx? · `frontend/src/pages/citas/RecorridoCitas.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/RecorridoCitas.test.jsx`
- **Pruebas** · ¿Qué verifica AgendaSecretaria.test.jsx? · `frontend/src/pages/citas/AgendaSecretaria.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/AgendaSecretaria.test.jsx`
- **Pruebas** · ¿Qué verifica Pago.test.jsx? · `frontend/src/pages/citas/Pago.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/Pago.test.jsx`
- **IE3.2.4** · ¿Para qué es este hook? · `frontend/src/pages/citas/useHorasLibres.js`
- **IE3.2.4** · ¿Qué hace useHorasLibres.js y de dónde saca los datos? · `frontend/src/pages/citas/useHorasLibres.js`
- **IE3.2.4** · ¿Qué hace PagoExitoso.jsx y de dónde saca los datos? · `frontend/src/pages/citas/PagoExitoso.jsx`
- **IE3.2.4** · ¿Qué hace AdminCitas.jsx y de dónde saca los datos? · `frontend/src/pages/citas/admin/AdminCitas.jsx`
- **IE3.2.4** · ¿Qué hace AdminCitaDetalle.jsx y de dónde saca los datos? · `frontend/src/pages/citas/admin/AdminCitaDetalle.jsx`
- **Pruebas** · ¿Qué verifica AdminCitaDetalle.test.jsx? · `frontend/src/pages/citas/admin/AdminCitaDetalle.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/admin/AdminCitaDetalle.test.jsx`
- **Pruebas** · ¿Qué verifica AdminCitas.test.jsx? · `frontend/src/pages/citas/admin/AdminCitas.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/citas/admin/AdminCitas.test.jsx`
- **Pruebas** · ¿Qué verifica ApoyoApi.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/ApoyoApi.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/ApoyoApi.java`
- **Pruebas** · ¿Qué verifica CitaTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/model/CitaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/model/CitaTest.java`
- **Pruebas** · ¿Qué verifica ContadorTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/model/ContadorTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/model/ContadorTest.java`
- **Pruebas** · ¿Qué verifica ServicioClinicaTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/dto/ServicioClinicaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/dto/ServicioClinicaTest.java`
- **Pruebas** · ¿Qué verifica ClinicaEnLaAppTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/config/ClinicaEnLaAppTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/config/ClinicaEnLaAppTest.java`
- **Pruebas** · ¿Qué verifica ClinicaConfigTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/config/ClinicaConfigTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/config/ClinicaConfigTest.java`
- **Pruebas** · ¿Qué verifica UsuariosConfigTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/config/UsuariosConfigTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/config/UsuariosConfigTest.java`
- **Pruebas** · ¿Qué verifica CitaRepositoryTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/repository/CitaRepositoryTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/repository/CitaRepositoryTest.java`
- **Pruebas** · ¿Qué verifica FormatoErrorTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/exception/FormatoErrorTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/exception/FormatoErrorTest.java`
- **Pruebas** · ¿Qué verifica ReglasCitaTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/service/ReglasCitaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/service/ReglasCitaTest.java`
- **Pruebas** · ¿Qué verifica CitaServiceTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/service/CitaServiceTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/service/CitaServiceTest.java`
- **Pruebas** · ¿Qué verifica ReglasPagoTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/service/ReglasPagoTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/service/ReglasPagoTest.java`
- **Pruebas** · ¿Qué verifica ClinicaConRespaldoTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/ClinicaConRespaldoTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/ClinicaConRespaldoTest.java`
- **Pruebas** · ¿Qué verifica ClinicaHttpTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/ClinicaHttpTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/ClinicaHttpTest.java`
- **Pruebas** · ¿Qué verifica ClinicaSimuladaTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/ClinicaSimuladaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/ClinicaSimuladaTest.java`
- **Pruebas** · ¿Qué verifica UsuariosClientesTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/UsuariosClientesTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/client/UsuariosClientesTest.java`
- **Pruebas** · ¿Qué verifica ApiCitasTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/controller/ApiCitasTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/controller/ApiCitasTest.java`
- **Pruebas** · ¿Qué verifica VerificadorCuentaTest.java? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/security/VerificadorCuentaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-citas/src/test/java/cl/duoc/nutrivida/citas/security/VerificadorCuentaTest.java`
- **IE3.1.2** · ¿Qué hace esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/MsCitasApplication.java`
- **IE3.1.2** · ¿Qué es EstadoCita? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/EstadoCita.java`
- **IE3.1.2** · ¿Qué estados tiene un pago? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Pago.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Pago.java`
- **Experto** · ¿Cómo funciona el recordatorio automático? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Recordatorio.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Recordatorio.java`
- **IE3.1.2** · ¿Qué es EstadoPago? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/EstadoPago.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/Contador.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/HistorialCita.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/model/AgendaDia.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/HoraLibre.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/CambioEstadoSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/PagoRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/HorarioNutricionista.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/CrearCitaSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/ReprogramarSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/ServicioClinica.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/Estadisticas.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/Tarjeta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/dto/CitaRespuesta.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/config/UsuariosConfig.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/config/OpenApiConfig.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/config/ClinicaConfig.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/ContadorRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/repository/PagoRepository.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/exception/PagoRechazadoException.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/exception/ApiException.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/exception/ErrorRespuesta.java`
- **IE3.2.4** · ¿Cómo se calculan las horas libres? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/DisponibilidadService.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/DisponibilidadService.java`
- **IE3.1.2** · ¿Cómo se simula el pago? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasPago.java`
- **Experto** · ¿Qué queda sin cubrir? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasPago.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasPago.java`
- **IE3.1.2** · ¿Por qué los métodos son static? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/ReglasPago.java`
- **IE3.2.3** · ¿Qué expone el pago por la API? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/PagoService.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/service/PagoService.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ClinicaSimulada.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ClinicaClient.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ClinicaConRespaldo.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/UsuariosHttp.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/UsuariosConRespaldo.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ModoCliente.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ClinicaNoDisponibleException.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/ServicioNoDisponibleException.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/UsuariosClient.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/UsuariosSimulado.java`
- **IE3.2.4** · ¿Para qué sirve este cliente entre microservicios? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/client/UsuariosNoDisponibleException.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/DevTokenController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/DevTokenController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/PagoController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/PagoController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/DisponibilidadController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/controller/DisponibilidadController.java`
- **IE3.3.4** · ¿Qué papel cumple JwtService en la seguridad? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/JwtService.java`
- **IE3.3.4** · ¿Qué papel cumple ManejadorErroresSeguridad en la seguridad? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/ManejadorErroresSeguridad.java`
- **IE3.3.4** · ¿Qué papel cumple UsuarioAutenticado en la seguridad? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/UsuarioAutenticado.java`
- **IE3.3.4** · ¿Qué papel cumple UsuarioActual en la seguridad? · `backend/ms-citas/src/main/java/cl/duoc/nutrivida/citas/security/UsuarioActual.java`

### Gabriel

- **IE3.2.4** · ¿Qué hace CampoSelect.jsx y de dónde saca los datos? · `frontend/src/components/acceso/CampoSelect.jsx`
- **IE3.2.4** · ¿Qué hace CampoTexto.jsx y de dónde saca los datos? · `frontend/src/components/acceso/CampoTexto.jsx`
- **IE3.2.4** · ¿Qué hace FormCambioClave.jsx y de dónde saca los datos? · `frontend/src/components/acceso/FormCambioClave.jsx`
- **IE3.2.4** · ¿Qué hace GraficoBarras.jsx y de dónde saca los datos? · `frontend/src/components/acceso/GraficoBarras.jsx`
- **IE3.2.4** · ¿Qué hace TablaUsuarios.jsx y de dónde saca los datos? · `frontend/src/components/acceso/TablaUsuarios.jsx`
- **IE3.2.4** · ¿Qué hace ArticuloCard.jsx y de dónde saca los datos? · `frontend/src/components/acceso/ArticuloCard.jsx`
- **IE3.2.4** · ¿Qué hace TarjetaKpi.jsx y de dónde saca los datos? · `frontend/src/components/acceso/TarjetaKpi.jsx`
- **IE3.2.4** · ¿Qué hace MedidorInasistencia.jsx y de dónde saca los datos? · `frontend/src/components/acceso/MedidorInasistencia.jsx`
- **IE3.2.4** · ¿Qué hace FiltroUsuarios.jsx y de dónde saca los datos? · `frontend/src/components/acceso/FiltroUsuarios.jsx`
- **IE3.2.4** · ¿Qué hace FormUsuario.jsx y de dónde saca los datos? · `frontend/src/components/acceso/FormUsuario.jsx`
- **IE3.2.4** · ¿Qué hace FormDatosPerfil.jsx y de dónde saca los datos? · `frontend/src/components/acceso/FormDatosPerfil.jsx`
- **Pruebas** · ¿Qué verifica FormUsuario.test.jsx? · `frontend/src/components/acceso/FormUsuario.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/acceso/FormUsuario.test.jsx`
- **Pruebas** · ¿Qué verifica auth.test.js? · `frontend/src/auth/auth.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/auth/auth.test.js`
- **Pruebas** · ¿Qué verifica usuariosService.test.js? · `frontend/src/services/usuariosService.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/usuariosService.test.js`
- **IE3.2.4** · ¿Qué funciones ofrece este service y a qué endpoints llama? · `frontend/src/services/usuariosService.js`
- **Pruebas** · ¿Qué verifica usuariosData.test.js? · `frontend/src/data/usuariosData.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/data/usuariosData.test.js`
- **IE3.2.4** · ¿Qué contiene usuariosData.js? · `frontend/src/data/usuariosData.js`
- **IE3.2.4** · ¿Qué contiene usuarios.js? · `frontend/src/data/semillas/usuarios.js`
- **Pruebas** · ¿Qué verifica Login.test.jsx? · `frontend/src/pages/acceso/Login.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/acceso/Login.test.jsx`
- **Pruebas** · ¿Qué verifica Perfil.test.jsx? · `frontend/src/pages/acceso/Perfil.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/acceso/Perfil.test.jsx`
- **IE3.2.4** · ¿Qué hace Perfil.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/Perfil.jsx`
- **IE3.2.4** · ¿Qué hace Registro.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/Registro.jsx`
- **IE3.3.5** · ¿Qué pasa al enviar el formulario de login? · `frontend/src/pages/acceso/Login.jsx`
- **IE3.2.4** · ¿Qué hace Login.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/Login.jsx`
- **Pruebas** · ¿Qué verifica Registro.test.jsx? · `frontend/src/pages/acceso/Registro.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/acceso/Registro.test.jsx`
- **IE3.2.4** · ¿Qué hace NoEncontrada.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/NoEncontrada.jsx`
- **Pruebas** · ¿Qué verifica Dashboard.test.jsx? · `frontend/src/pages/acceso/admin/Dashboard.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/acceso/admin/Dashboard.test.jsx`
- **IE3.2.4** · ¿Qué hace Reportes.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/admin/Reportes.jsx`
- **Pruebas** · ¿Qué verifica Reportes.test.jsx? · `frontend/src/pages/acceso/admin/Reportes.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/acceso/admin/Reportes.test.jsx`
- **IE3.2.4** · ¿Qué hace AdminUsuarios.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/admin/AdminUsuarios.jsx`
- **IE3.2.4** · ¿Qué hace Dashboard.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/admin/Dashboard.jsx`
- **Pruebas** · ¿Qué verifica AdminUsuarios.test.jsx? · `frontend/src/pages/acceso/admin/AdminUsuarios.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/acceso/admin/AdminUsuarios.test.jsx`
- **IE3.2.4** · ¿Qué hace UsuarioFormulario.jsx y de dónde saca los datos? · `frontend/src/pages/acceso/admin/UsuarioFormulario.jsx`
- **Pruebas** · ¿Qué verifica ApoyoApi.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/ApoyoApi.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/ApoyoApi.java`
- **Pruebas** · ¿Qué verifica SwaggerTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/config/SwaggerTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/config/SwaggerTest.java`
- **Pruebas** · ¿Qué verifica UsuarioRepositoryTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/repository/UsuarioRepositoryTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/repository/UsuarioRepositoryTest.java`
- **Pruebas** · ¿Qué verifica AuthServiceTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/service/AuthServiceTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/service/AuthServiceTest.java`
- **Pruebas** · ¿Qué verifica ReglasUsuarioTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/service/ReglasUsuarioTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/service/ReglasUsuarioTest.java`
- **Pruebas** · ¿Qué verifica ApiUsuariosTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/controller/ApiUsuariosTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/controller/ApiUsuariosTest.java`
- **Pruebas** · ¿Qué verifica ApiAuthTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/controller/ApiAuthTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/controller/ApiAuthTest.java`
- **Pruebas** · ¿Qué verifica MatrizSeguridadTest.java? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/security/MatrizSeguridadTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-usuarios/src/test/java/cl/duoc/nutrivida/usuarios/security/MatrizSeguridadTest.java`
- **IE3.1.2** · ¿Qué hace esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/MsUsuariosApplication.java`
- **IE3.1.2** · ¿Qué es Rol? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/model/Rol.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/model/Contador.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/model/Articulo.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/ArticuloRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/UsuarioSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/Formatos.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/UsuarioRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/CambioClaveSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/ActualizarUsuarioSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/LoginSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/EstadoSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/RegistroSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/RolSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/dto/LoginRespuesta.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/config/OpenApiConfig.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/config/SemillasH2.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/config/EjemplosApi.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/config/RelojConfig.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/repository/ArticuloRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/repository/UsuarioRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/repository/ContadorRepository.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/exception/ApiException.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/exception/GlobalExceptionHandler.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/exception/ErrorRespuesta.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/ArticuloService.java`
- **IE3.1.2** · ¿Qué reglas de cuenta hay aquí? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/ReglasUsuario.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/ReglasUsuario.java`
- **IE3.1.2** · ¿Por qué los métodos son static? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/service/ReglasUsuario.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/ArticuloController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/ArticuloController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/DevTokenController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/DevTokenController.java`
- **IE3.2.3** · ¿Cuál es el CRUD de usuarios que se mostró en Swagger? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/UsuarioController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/UsuarioController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/UsuarioController.java`
- **IE3.2.3** · ¿Por qué /api/auth/** es público? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/AuthController.java`
- **IE3.3.4** · ¿Qué devuelve el login y qué guarda el frontend? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/AuthController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/AuthController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/controller/AuthController.java`
- **IE3.3.4** · ¿Por qué hay un JwtFiltro en cada microservicio? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/JwtFiltro.java`
- **IE3.3.4** · ¿Qué papel cumple JwtFiltro en la seguridad? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/JwtFiltro.java`
- **IE3.3.4** · ¿Qué papel cumple ManejadorErroresSeguridad en la seguridad? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/ManejadorErroresSeguridad.java`
- **IE3.3.4** · ¿En qué se diferencia de la configuración de ms-citas? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/SecurityConfig.java`
- **IE3.3.4** · ¿Qué papel cumple SecurityConfig en la seguridad? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/SecurityConfig.java`
- **IE3.3.4** · ¿Qué papel cumple UsuarioAutenticado en la seguridad? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/UsuarioAutenticado.java`
- **IE3.3.4** · ¿Qué papel cumple UsuarioActual en la seguridad? · `backend/ms-usuarios/src/main/java/cl/duoc/nutrivida/usuarios/security/UsuarioActual.java`

### Catalina

- **IE3.2.4** · ¿Qué hace TablaServicios.jsx y de dónde saca los datos? · `frontend/src/components/clinica/TablaServicios.jsx`
- **IE3.2.4** · ¿Qué hace ErrorCampo.jsx y de dónde saca los datos? · `frontend/src/components/clinica/ErrorCampo.jsx`
- **Pruebas** · ¿Qué verifica FormPlan.test.jsx? · `frontend/src/components/clinica/FormPlan.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/FormPlan.test.jsx`
- **IE3.2.4** · ¿Qué hace ServicioFila.jsx y de dónde saca los datos? · `frontend/src/components/clinica/ServicioFila.jsx`
- **Pruebas** · ¿Qué verifica TarjetaNutricionista.test.jsx? · `frontend/src/components/clinica/TarjetaNutricionista.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/TarjetaNutricionista.test.jsx`
- **IE3.2.4** · ¿Qué hace GraficoProgreso.jsx y de dónde saca los datos? · `frontend/src/components/clinica/GraficoProgreso.jsx`
- **IE3.2.4** · ¿Qué hace FormFicha.jsx y de dónde saca los datos? · `frontend/src/components/clinica/FormFicha.jsx`
- **IE3.2.4** · ¿Qué hace ConfirmarDesactivacion.jsx y de dónde saca los datos? · `frontend/src/components/clinica/ConfirmarDesactivacion.jsx`
- **IE3.2.4** · ¿Qué hace FormServicio.jsx y de dónde saca los datos? · `frontend/src/components/clinica/FormServicio.jsx`
- **IE3.2.4** · ¿Qué hace MapaDiferido.jsx y de dónde saca los datos? · `frontend/src/components/clinica/MapaDiferido.jsx`
- **Pruebas** · ¿Qué verifica FormServicio.test.jsx? · `frontend/src/components/clinica/FormServicio.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/FormServicio.test.jsx`
- **Pruebas** · ¿Qué verifica MapaClinica.test.jsx? · `frontend/src/components/clinica/MapaClinica.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/MapaClinica.test.jsx`
- **Pruebas** · ¿Qué verifica ServicioFila.test.jsx? · `frontend/src/components/clinica/ServicioFila.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/ServicioFila.test.jsx`
- **IE3.2.4** · ¿Qué hace FotoNutricionista.jsx y de dónde saca los datos? · `frontend/src/components/clinica/FotoNutricionista.jsx`
- **Pruebas** · ¿Qué verifica FormContacto.test.jsx? · `frontend/src/components/clinica/FormContacto.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/FormContacto.test.jsx`
- **IE3.2.4** · ¿Qué hace FormPlan.jsx y de dónde saca los datos? · `frontend/src/components/clinica/FormPlan.jsx`
- **IE3.2.4** · ¿Qué hace EditorFotoNutricionista.jsx y de dónde saca los datos? · `frontend/src/components/clinica/EditorFotoNutricionista.jsx`
- **IE3.2.4** · ¿Qué hace MapaClinica.jsx y de dónde saca los datos? · `frontend/src/components/clinica/MapaClinica.jsx`
- **Pruebas** · ¿Qué verifica GraficoProgreso.test.jsx? · `frontend/src/components/clinica/GraficoProgreso.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/GraficoProgreso.test.jsx`
- **Pruebas** · ¿Qué verifica CintaMetrica.test.jsx? · `frontend/src/components/clinica/CintaMetrica.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/CintaMetrica.test.jsx`
- **IE3.2.4** · ¿Qué hace FormMedicion.jsx y de dónde saca los datos? · `frontend/src/components/clinica/FormMedicion.jsx`
- **IE3.2.4** · ¿Qué hace FormContacto.jsx y de dónde saca los datos? · `frontend/src/components/clinica/FormContacto.jsx`
- **IE3.2.4** · ¿Qué hace TarjetaNutricionista.jsx y de dónde saca los datos? · `frontend/src/components/clinica/TarjetaNutricionista.jsx`
- **Pruebas** · ¿Qué verifica FormMedicion.test.jsx? · `frontend/src/components/clinica/FormMedicion.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/FormMedicion.test.jsx`
- **IE3.2.4** · ¿Qué hace CintaMetrica.jsx y de dónde saca los datos? · `frontend/src/components/clinica/CintaMetrica.jsx`
- **Pruebas** · ¿Qué verifica EditorFotoNutricionista.test.jsx? · `frontend/src/components/clinica/EditorFotoNutricionista.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/clinica/EditorFotoNutricionista.test.jsx`
- **IE3.2.4** · ¿Qué funciones ofrece este service y a qué endpoints llama? · `frontend/src/services/fichasService.js`
- **Pruebas** · ¿Qué verifica serviciosService.test.js? · `frontend/src/services/serviciosService.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/serviciosService.test.js`
- **Pruebas** · ¿Qué verifica fichasService.test.js? · `frontend/src/services/fichasService.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/fichasService.test.js`
- **IE3.2.4** · ¿Qué era catalogoConRespaldo y por qué se elimina? · `frontend/src/services/serviciosService.js`
- **IE3.2.4** · ¿Qué funciones ofrece este service y a qué endpoints llama? · `frontend/src/services/serviciosService.js`
- **Pruebas** · ¿Qué verifica clinicaApi.test.js? · `frontend/src/services/clinicaApi.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/clinicaApi.test.js`
- **IE3.2.4** · ¿Qué contiene fichasData.js? · `frontend/src/data/fichasData.js`
- **IE3.2.4** · ¿Qué contiene infoClinica.js? · `frontend/src/data/infoClinica.js`
- **Pruebas** · ¿Qué verifica serviciosData.test.js? · `frontend/src/data/serviciosData.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/data/serviciosData.test.js`
- **IE3.2.4** · ¿Qué contiene serviciosData.js? · `frontend/src/data/serviciosData.js`
- **Pruebas** · ¿Qué verifica fichasData.test.js? · `frontend/src/data/fichasData.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/data/fichasData.test.js`
- **IE3.2.4** · ¿Qué contiene fichas.js? · `frontend/src/data/semillas/fichas.js`
- **IE3.2.4** · ¿Qué contiene servicios.js? · `frontend/src/data/semillas/servicios.js`
- **IE3.3.6** · ¿Cómo se protegen estas rutas? · `frontend/src/rutas/rutasClinica.jsx`
- **Pruebas** · ¿Qué verifica clinica.test.js? · `frontend/src/utils/clinica.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/clinica.test.js`
- **IE3.1.2** · ¿Por qué el IMC se calcula aquí y no se guarda? · `frontend/src/utils/clinica.js`
- **IE3.2.4** · ¿Qué contiene clinica.js? · `frontend/src/utils/clinica.js`
- **Pruebas** · ¿Qué verifica Inicio.test.jsx? · `frontend/src/pages/clinica/Inicio.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/Inicio.test.jsx`
- **Pruebas** · ¿Qué verifica MiProgreso.test.jsx? · `frontend/src/pages/clinica/MiProgreso.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/MiProgreso.test.jsx`
- **IE3.2.4** · ¿Qué pasa si ms-clinica está apagado? · `frontend/src/pages/clinica/Servicios.jsx`
- **IE3.2.4** · ¿Qué hace Servicios.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/Servicios.jsx`
- **Pruebas** · ¿Qué verifica MisPacientes.test.jsx? · `frontend/src/pages/clinica/MisPacientes.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/MisPacientes.test.jsx`
- **Pruebas** · ¿Qué verifica Contacto.test.jsx? · `frontend/src/pages/clinica/Contacto.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/Contacto.test.jsx`
- **IE3.2.4** · ¿Qué hace Planes.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/Planes.jsx`
- **IE3.2.4** · ¿Qué hace Contacto.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/Contacto.jsx`
- **Pruebas** · ¿Qué verifica DetalleServicio.test.jsx? · `frontend/src/pages/clinica/DetalleServicio.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/DetalleServicio.test.jsx`
- **Pruebas** · ¿Qué verifica Nosotros.test.jsx? · `frontend/src/pages/clinica/Nosotros.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/Nosotros.test.jsx`
- **IE3.2.4** · Recorre el registro de una medición. · `frontend/src/pages/clinica/FichaPaciente.jsx`
- **IE3.2.4** · ¿Qué hace FichaPaciente.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/FichaPaciente.jsx`
- **Pruebas** · ¿Qué verifica FichaPaciente.test.jsx? · `frontend/src/pages/clinica/FichaPaciente.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/FichaPaciente.test.jsx`
- **IE3.2.4** · ¿Qué hace MisPacientes.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/MisPacientes.jsx`
- **IE3.2.4** · ¿Qué hace Inicio.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/Inicio.jsx`
- **IE3.2.4** · ¿Qué hace MiProgreso.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/MiProgreso.jsx`
- **Pruebas** · ¿Qué verifica Planes.test.jsx? · `frontend/src/pages/clinica/Planes.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/Planes.test.jsx`
- **Pruebas** · ¿Qué verifica Servicios.test.jsx? · `frontend/src/pages/clinica/Servicios.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/Servicios.test.jsx`
- **IE3.2.4** · ¿Qué hace Nosotros.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/Nosotros.jsx`
- **IE3.2.4** · ¿Qué hace DetalleServicio.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/DetalleServicio.jsx`
- **Pruebas** · ¿Qué verifica ServicioFormulario.test.jsx? · `frontend/src/pages/clinica/admin/ServicioFormulario.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/admin/ServicioFormulario.test.jsx`
- **Pruebas** · ¿Qué verifica AdminServicios.test.jsx? · `frontend/src/pages/clinica/admin/AdminServicios.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/clinica/admin/AdminServicios.test.jsx`
- **IE3.2.4** · ¿Qué hace AdminServicios.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/admin/AdminServicios.jsx`
- **IE3.2.4** · ¿Qué hace ServicioFormulario.jsx y de dónde saca los datos? · `frontend/src/pages/clinica/admin/ServicioFormulario.jsx`
- **Pruebas** · ¿Qué verifica ApoyoApi.java? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/ApoyoApi.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/ApoyoApi.java`
- **Pruebas** · ¿Qué verifica RepositoriosTest.java? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/repository/RepositoriosTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/repository/RepositoriosTest.java`
- **Pruebas** · ¿Qué verifica ReglasClinicaTest.java? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/service/ReglasClinicaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/service/ReglasClinicaTest.java`
- **Pruebas** · ¿Qué verifica SeguridadClinicaTest.java? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/controller/SeguridadClinicaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/controller/SeguridadClinicaTest.java`
- **Pruebas** · ¿Qué verifica ApiClinicaTest.java? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/controller/ApiClinicaTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/controller/ApiClinicaTest.java`
- **Pruebas** · ¿Qué verifica CatalogoTest.java? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/controller/CatalogoTest.java`
- **Pruebas** · ¿Qué tipo de prueba es y cómo la corro? · `backend/ms-clinica/src/test/java/cl/duoc/nutrivida/clinica/controller/CatalogoTest.java`
- **IE3.1.2** · ¿Qué hace esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/MsClinicaApplication.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Servicio.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/FotoNutricionista.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Ficha.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Contador.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/PlanAlimentario.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Nutricionista.java`
- **IE3.1.2** · ¿Qué representa esta entidad en la base? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/model/Contacto.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/MedicionRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/FichaSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/PlanRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/ContactoRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/Comidas.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/PlanSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/EstadoSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/ContactoSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/NutricionistaRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/ServicioRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/ServicioSolicitud.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/FichaRespuesta.java`
- **IE3.2.3** · ¿Por qué existe este DTO y qué valida? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/dto/MedicionSolicitud.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/config/OpenApiConfig.java`
- **IE3.1.2** · ¿Qué configura esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/config/RelojConfig.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/NutricionistaRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/PlanAlimentarioRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/MedicionRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/ContadorRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/FichaRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/ServicioRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/FotoNutricionistaRepository.java`
- **IE3.1.2** · ¿Qué consultas define y cómo se generan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/repository/ContactoRepository.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/exception/ApiException.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/exception/GlobalExceptionHandler.java`
- **IE3.2.3** · ¿Cómo se convierte un error en respuesta HTTP? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/exception/ErrorRespuesta.java`
- **IE3.2.4** · ¿Por qué POST /api/contactos es público? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/ContactoService.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/ContactoService.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/Correlativos.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/NutricionistaService.java`
- **IE3.1.2** · ¿Qué reglas clínicas se validan? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/ReglasClinica.java`
- **IE3.1.2** · ¿Qué lógica de negocio tiene esta clase? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/ReglasClinica.java`
- **IE3.1.2** · ¿Por qué los métodos son static? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/service/ReglasClinica.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/DevTokenController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/DevTokenController.java`
- **IE3.2.3** · ¿Qué endpoints clínicos hay y quién los usa? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/PacienteController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/PacienteController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/PacienteController.java`
- **IE3.2.4** · ¿Quién consume GET /api/nutricionistas/{id}? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/NutricionistaController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/NutricionistaController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/NutricionistaController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/ContactoController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/ContactoController.java`
- **IE3.2.3** · ¿Qué endpoints expone y quién puede usar cada uno? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/ServicioController.java`
- **IE3.2.3** · ¿Qué hace el controlador y qué NO debe hacer? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/controller/ServicioController.java`
- **IE3.3.4** · ¿Qué papel cumple JwtService en la seguridad? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/JwtService.java`
- **IE3.3.4** · ¿Qué papel cumple JwtFiltro en la seguridad? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/JwtFiltro.java`
- **IE3.3.4** · ¿Qué papel cumple ManejadorErroresSeguridad en la seguridad? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/ManejadorErroresSeguridad.java`
- **IE3.3.4** · ¿Qué es público en ms-clinica y por qué? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/SecurityConfig.java`
- **IE3.3.4** · ¿Qué papel cumple SecurityConfig en la seguridad? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/SecurityConfig.java`
- **IE3.3.4** · ¿Qué papel cumple UsuarioAutenticado en la seguridad? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/UsuarioAutenticado.java`
- **IE3.3.4** · ¿Qué papel cumple UsuarioActual en la seguridad? · `backend/ms-clinica/src/main/java/cl/duoc/nutrivida/clinica/security/UsuarioActual.java`

### Todos

- **IE3.2.4** · ¿Qué contiene eslint.config.js? · `frontend/eslint.config.js`
- **Pruebas** · ¿Cómo están configuradas las pruebas del frontend? · `frontend/vitest.config.js`
- **IE3.2.4** · ¿Qué contiene vitest.config.js? · `frontend/vitest.config.js`
- **IE3.2.4** · ¿Qué hace main.jsx? · `frontend/src/main.jsx`
- **Pruebas** · ¿Qué verifica App.test.jsx? · `frontend/src/App.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/App.test.jsx`
- **Pruebas** · ¿Qué verifica RutaProtegida.test.jsx? · `frontend/src/components/comunes/RutaProtegida.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/comunes/RutaProtegida.test.jsx`
- **Pruebas** · ¿Qué verifica Navbar.test.jsx? · `frontend/src/components/comunes/Navbar.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/comunes/Navbar.test.jsx`
- **IE3.2.4** · ¿Qué hace Footer.jsx y de dónde saca los datos? · `frontend/src/components/comunes/Footer.jsx`
- **IE3.3.5** · ¿Cómo se entera la app de que el token venció? · `frontend/src/components/comunes/SesionExpirada.jsx`
- **IE3.2.4** · ¿Qué hace SesionExpirada.jsx y de dónde saca los datos? · `frontend/src/components/comunes/SesionExpirada.jsx`
- **IE3.2.4** · ¿Qué hace Navbar.jsx y de dónde saca los datos? · `frontend/src/components/comunes/Navbar.jsx`
- **Pruebas** · ¿Qué verifica Footer.test.jsx? · `frontend/src/components/comunes/Footer.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/components/comunes/Footer.test.jsx`
- **IE3.2.4** · ¿Qué hace DialogoConfirmacion.jsx y de dónde saca los datos? · `frontend/src/components/comunes/DialogoConfirmacion.jsx`
- **IE3.2.4** · ¿Qué hace LayoutAdmin.jsx y de dónde saca los datos? · `frontend/src/layouts/LayoutAdmin.jsx`
- **IE3.3.6** · ¿Para qué sirve un layout? · `frontend/src/layouts/LayoutAdmin.jsx`
- **IE3.2.4** · ¿Qué hace LayoutPrincipal.jsx y de dónde saca los datos? · `frontend/src/layouts/LayoutPrincipal.jsx`
- **IE3.3.6** · ¿Para qué sirve un layout? · `frontend/src/layouts/LayoutPrincipal.jsx`
- **IE3.2.4** · ¿Qué contiene paleta.js? · `frontend/src/config/paleta.js`
- **IE3.2.4** · ¿Qué contiene menu.js? · `frontend/src/config/menu.js`
- **IE3.2.4** · ¿Qué contiene roles.js? · `frontend/src/config/roles.js`
- **IE3.3.5** · ¿Qué hace este hook? · `frontend/src/auth/useVerificarSesion.js`
- **IE3.2.4** · ¿Qué contiene useVerificarSesion.js? · `frontend/src/auth/useVerificarSesion.js`
- **IE3.2.4** · ¿Qué funciones ofrece este service y a qué endpoints llama? · `frontend/src/services/articulosService.js`
- **Pruebas** · ¿Qué verifica modoApi.test.js? · `frontend/src/services/modoApi.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/modoApi.test.js`
- **Pruebas** · ¿Qué verifica accesoApi.test.js? · `frontend/src/services/accesoApi.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/accesoApi.test.js`
- **IE3.2.4** · ¿Qué funciones ofrece este service y a qué endpoints llama? · `frontend/src/services/actor.js`
- **Pruebas** · ¿Qué verifica http.test.js? · `frontend/src/services/http.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/services/http.test.js`
- **Pruebas** · ¿Qué es un mock y para qué se usa aquí? · `frontend/src/test/setup.js`
- **Pruebas** · ¿Qué verifica setup.js? · `frontend/src/test/setup.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/test/setup.js`
- **IE3.2.4** · ¿Qué contiene almacen.js? · `frontend/src/data/almacen.js`
- **IE3.2.4** · ¿Qué contiene contactosData.js? · `frontend/src/data/contactosData.js`
- **IE3.2.4** · ¿Qué contiene nutricionistasData.js? · `frontend/src/data/nutricionistasData.js`
- **IE3.2.4** · ¿Qué contiene reservaData.js? · `frontend/src/data/reservaData.js`
- **Pruebas** · ¿Qué verifica reservaData.test.js? · `frontend/src/data/reservaData.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/data/reservaData.test.js`
- **IE3.2.4** · ¿Qué contiene nutricionistas.js? · `frontend/src/data/semillas/nutricionistas.js`
- **IE3.2.4** · ¿Qué contiene articulos.js? · `frontend/src/data/semillas/articulos.js`
- **IE3.3.6** · ¿Cómo se protegen estas rutas? · `frontend/src/rutas/rutasAcceso.jsx`
- **Pruebas** · ¿Qué verifica errores.test.js? · `frontend/src/utils/errores.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/errores.test.js`
- **IE3.2.4** · ¿Qué contiene fotos.js? · `frontend/src/utils/fotos.js`
- **Pruebas** · ¿Qué verifica formato.test.js? · `frontend/src/utils/formato.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/formato.test.js`
- **Pruebas** · ¿Qué verifica validaciones.test.js? · `frontend/src/utils/validaciones.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/validaciones.test.js`
- **IE3.2.4** · ¿Qué contiene validaciones.js? · `frontend/src/utils/validaciones.js`
- **Pruebas** · ¿Qué verifica reportes.test.js? · `frontend/src/utils/reportes.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/reportes.test.js`
- **IE3.2.4** · ¿Qué contiene formato.js? · `frontend/src/utils/formato.js`
- **IE3.2.4** · ¿Qué contiene reportes.js? · `frontend/src/utils/reportes.js`
- **IE3.2.4** · ¿Qué contiene errores.js? · `frontend/src/utils/errores.js`
- **Pruebas** · ¿Qué verifica fotos.test.js? · `frontend/src/utils/fotos.test.js`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/utils/fotos.test.js`
- **IE3.2.4** · ¿Qué hace Consejos.jsx y de dónde saca los datos? · `frontend/src/pages/contenido/Consejos.jsx`
- **Pruebas** · ¿Qué verifica Consejos.test.jsx? · `frontend/src/pages/contenido/Consejos.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/contenido/Consejos.test.jsx`
- **IE3.2.4** · ¿Qué hace ConsejoDetalle.jsx y de dónde saca los datos? · `frontend/src/pages/contenido/ConsejoDetalle.jsx`
- **Pruebas** · ¿Qué verifica ConsejoDetalle.test.jsx? · `frontend/src/pages/contenido/ConsejoDetalle.test.jsx`
- **Pruebas** · ¿Cómo la corro y qué herramientas usa? · `frontend/src/pages/contenido/ConsejoDetalle.test.jsx`
