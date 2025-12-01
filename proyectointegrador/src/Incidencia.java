import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Incidencia {

    private int id;
    private Usuario reportante;
    private Equipo equipo;
    private String descripcion;
    private TipoIncidencia tipo;
    private Prioridad prioridad;
    private EstadoIncidencia estado;
    private Tecnico tecnicoAsignado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaCierre;
    private List<String> historial;

    public Incidencia(int id, Usuario reportante, Equipo equipo, String descripcion, TipoIncidencia tipo) {

        this.id = id;
        this.reportante = reportante;
        this.equipo = equipo;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.prioridad = Prioridad.MEDIA;
        this.estado = EstadoIncidencia.ABIERTA;
        this.fechaCreacion = LocalDateTime.now();
        this.historial = new ArrayList<String>();
        this.historial.add("Incidencia creada: " + fechaCreacion);
    }

    public void asignarTecnico(Tecnico tecnico) {
        this.tecnicoAsignado = tecnico;
        historial.add("Técnico asignado: " + tecnico.getNombre() + " - " + LocalDateTime.now());
    }

    public void cambiarPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
        historial.add("Prioridad cambiada a: " + prioridad + " - " + LocalDateTime.now());
    }

    public void cambiarEstado(EstadoIncidencia nuevoEstado) {
        this.estado = nuevoEstado;
        historial.add("Estado cambiado a: " + nuevoEstado + " - " + LocalDateTime.now());

        // Cuando pase a CERRADA, ponemos fecha de cierre
        if (nuevoEstado == EstadoIncidencia.CONCLUIDA) {
            this.fechaCierre = LocalDateTime.now();
        }
    }

    public int getId() {
        return id;
    }

    public Usuario getReportante() {
        return reportante;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public TipoIncidencia getTipo() {
        return tipo;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public EstadoIncidencia getEstado() {
        return estado;
    }

    public Tecnico getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }

    public List<String> getHistorial() {
        return historial;
    }

    @Override
    public String toString() {
        return "\n===== INCIDENCIA #" + id + " =====" +
                "\nReportante:       " + (reportante != null ? reportante.getNombre() : "N/A") +
                "\nEquipo:           " + (equipo != null ? equipo.getCodigo() : "N/A") +
                "\nDescripción:      " + descripcion +
                "\nTipo:             " + tipo +
                "\nPrioridad:        " + prioridad +
                "\nEstado:           " + estado +
                "\nTécnico asignado: " + (tecnicoAsignado != null ? tecnicoAsignado.getNombre() : "SIN ASIGNAR") +
                "\nFecha creación:   " + fechaCreacion +
                "\nFecha cierre:     " + (fechaCierre != null ? fechaCierre : "Aún abierta") +
                "\n==============================\n";
    }
}

