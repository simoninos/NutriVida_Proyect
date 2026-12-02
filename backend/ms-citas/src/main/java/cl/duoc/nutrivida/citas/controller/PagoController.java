package cl.duoc.nutrivida.citas.controller;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Qué endpoints expone y quién puede usar cada uno?
 *   R: GET /api/pagos/{id}  ·  cualquier usuario con token (o público según SecurityConfig) | GET
 *      /api/pagos  ·  hasRole('ADMIN')
 *
 * [Simón · IE3.2.3] P: ¿Qué hace el controlador y qué NO debe hacer?
 *   R: Recibe la petición, valida el cuerpo con @Valid, revisa el rol con @PreAuthorize y llama al
 *      service. No tiene reglas de negocio ni habla con la base: eso es del service y del
 *      repository. Swagger lee estas anotaciones (@Operation, @ApiResponse) para documentar.
 * ==================================================================================
 */

import cl.duoc.nutrivida.citas.dto.PagoRespuesta;
import cl.duoc.nutrivida.citas.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Comprobantes. Los pagos se crean solo con POST /api/citas (pago y cita en una transacción). */
@RestController
@RequestMapping("/api/pagos")
@Tag(name = "Pagos", description = "Comprobantes de pago simulado (solo los 4 últimos dígitos)")
public class PagoController {

    private final PagoService servicio;

    public PagoController(PagoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Comprobante", description = "Quien pagó o el admin.")
    @GetMapping("/{id}")
    public PagoRespuesta obtener(@PathVariable String id) {
        return servicio.obtener(id);
    }

    @Operation(summary = "Pagos (admin)", description = "Todos, o solo los de las citas indicadas: ?citaIds=C0001,C0002")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<PagoRespuesta> listar(@RequestParam(required = false) List<String> citaIds) {
        return servicio.listar(citaIds);
    }
}
