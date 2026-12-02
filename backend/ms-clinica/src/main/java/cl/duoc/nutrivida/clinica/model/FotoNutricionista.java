package cl.duoc.nutrivida.clinica.model;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.1.2] P: ¿Qué representa esta entidad en la base?
 *   R: Foto de perfil de un nutricionista. Va aparte para no cargar la imagen al listar el
 *      catálogo. Entidad JPA de la tabla nutricionista_foto, con 4 columnas mapeadas con @Column.
 *      La tabla la crea el script de database/ y Hibernate solo valida que calce (ddl-
 *      auto=validate).
 * ==================================================================================
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.Instant;

/** Foto de perfil de un nutricionista. Va aparte para no cargar la imagen al listar el catálogo. */
@Entity
@Table(name = "nutricionista_foto")
public class FotoNutricionista {

    @Id
    @Column(name = "nutricionista_id", length = 10)
    private String nutricionistaId;

    @Column(length = 20, nullable = false)
    private String tipo;

    @Lob
    @Column(nullable = false, columnDefinition = "longblob")
    private byte[] datos;

    @Column(name = "actualizada_en", nullable = false)
    private Instant actualizadaEn;

    public FotoNutricionista() { }

    public FotoNutricionista(String nutricionistaId, String tipo, byte[] datos, Instant actualizadaEn) {
        this.nutricionistaId = nutricionistaId;
        this.tipo = tipo;
        this.datos = datos;
        this.actualizadaEn = actualizadaEn;
    }

    public String getNutricionistaId() { return nutricionistaId; }
    public String getTipo() { return tipo; }
    public byte[] getDatos() { return datos; }
    public Instant getActualizadaEn() { return actualizadaEn; }
}
