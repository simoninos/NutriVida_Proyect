package cl.duoc.nutrivida.citas.model;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · Experto] P: ¿Cómo funciona el recordatorio automático?
 *   R: La regla está (ReglasCita.necesitaRecordatorio: confirmada y faltan 24 h o menos) y Mis
 *      citas lo muestra. El envío automático con @Scheduled y correo quedó para el EFT. Si lo
 *      preguntan, decirlo así: es honesto y es una mejora concreta.
 *
 * [Simón · IE3.1.2] P: ¿Qué representa esta entidad en la base?
 *   R: RN-07 (S-34): recordatorio enviado para una cita confirmada a la que le faltan 24 h o menos.
 *      Uno por cita (UNIQUE en la base); al reprogramar se borra para que la nueva fecha tenga el
 *      suyo. Entidad JPA de la tabla recordatorio, con 1 columnas mapeadas con @Column. Relaciones:
 *      @ManyToOne cita (Cita). La tabla la crea el script de database/ y Hibernate solo valida que
 *      calce (ddl-auto=validate).
 * ==================================================================================
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * RN-07 (S-34): recordatorio enviado para una cita confirmada a la que le faltan 24 h o menos.
 * Uno por cita (UNIQUE en la base); al reprogramar se borra para que la nueva fecha tenga el suyo.
 */
@Entity
@Table(name = "recordatorio")
public class Recordatorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cita_id", nullable = false, unique = true)
    private Cita cita;

    @Column(name = "enviado_en", nullable = false)
    private Instant enviadoEn;

    protected Recordatorio() { }

    public Recordatorio(Cita cita, Instant enviadoEn) {
        this.cita = cita;
        this.enviadoEn = enviadoEn;
    }

    public Long getId() { return id; }
    public Cita getCita() { return cita; }
    public Instant getEnviadoEn() { return enviadoEn; }
}
