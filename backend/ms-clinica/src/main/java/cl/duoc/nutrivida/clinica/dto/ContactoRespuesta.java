package cl.duoc.nutrivida.clinica.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Mensaje de contacto con los campos de EP2 (nv_contactos). Es el contrato JSON de la API:
 *      controla qué entra y qué sale sin exponer la entidad. No lleva validaciones: es de salida
 *      (respuesta).
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.Contacto;
import java.time.LocalDate;

/** Mensaje de contacto con los campos de EP2 (nv_contactos). */
public record ContactoRespuesta(String id, String nombre, String correo, String telefono, String motivo,
        String mensaje, LocalDate fecha) {

    public static ContactoRespuesta de(Contacto c) {
        return new ContactoRespuesta(c.getId(), c.getNombre(), c.getCorreo(), c.getTelefono(), c.getMotivo(),
                c.getMensaje(), c.getFecha());
    }
}
