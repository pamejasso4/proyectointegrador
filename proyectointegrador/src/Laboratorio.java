import java.util.ArrayList;
import java.util.List;

public class Laboratorio {

    private List<Usuario> usuarios;
    private List<Tecnico> tecnicos;
    private List<Equipo> equipos;
    private List<Incidencia> incidencias;
    private int siguienteIdIncidencia = 1;

    public Laboratorio() {
        this.usuarios    = new ArrayList<Usuario>();
        this.tecnicos    = new ArrayList<Tecnico>();
        this.equipos     = new ArrayList<Equipo>();
        this.incidencias = new ArrayList<Incidencia>();

        tecnicos.add(new Tecnico(1, "Técnico Angel", "hard@lab.com", "HARDWARE"));
        tecnicos.add(new Tecnico(2, "Técnico Edgar", "soft@lab.com", "SOFTWARE"));
        tecnicos.add(new Tecnico(3, "Técnico Toño",      "red@lab.com",  "RED"));
    }

    public List<Usuario> getUsuarios()       { return usuarios; }
    public List<Tecnico> getTecnicos()       { return tecnicos; }
    public List<Equipo>  getEquipos()        { return equipos; }
    public List<Incidencia> getIncidencias() { return incidencias; }


    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void registrarEstudiante(String matricula, String nombre, String correo) {
        Estudiante e = new Estudiante(nombre, correo, matricula);
        usuarios.add(e);
        System.out.println("Estudiante registrado correctamente.");
    }


    public void registrarEquipo(Equipo equipo) {
        equipos.add(equipo);
    }

    public void registrarEquipo(int id, String codigo, String ubicacion, String descripcion) {
        Equipo e = new Equipo(id, codigo, ubicacion, descripcion);
        equipos.add(e);
        System.out.println("Equipo registrado correctamente.");
    }


    public Incidencia crearIncidencia(Usuario reportante,
                                      Equipo equipo,
                                      String descripcion,
                                      TipoIncidencia tipo) {

        Incidencia incidencia = new Incidencia(
                siguienteIdIncidencia++,
                reportante,
                equipo,
                descripcion,
                tipo
        );
        incidencias.add(incidencia);
        return incidencia;
    }

    public void registrarIncidencia(String matriculaEstudiante,
                                    int idEquipo,
                                    String descripcion,
                                    TipoIncidencia tipo) {

        Usuario rep = null;
        for (Usuario u : usuarios) {
            if (u instanceof Estudiante) {
                Estudiante e = (Estudiante) u;
                if (e.getIdentificador().equals(matriculaEstudiante)) {
                    rep = e;
                    break;
                }
            }
        }
        if (rep == null) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        Equipo eq = null;
        for (Equipo e : equipos) {
            if (e.getId() == idEquipo) {
                eq = e;
                break;
            }
        }
        if (eq == null) {
            System.out.println("Equipo no encontrado.");
            return;
        }

        // crear incidencia
        Incidencia inc = crearIncidencia(rep, eq, descripcion, tipo);

        // asignar técnico automático según tipo
        Tecnico tec = buscarTecnicoPorTipo(tipo);
        if (tec != null) {
            inc.asignarTecnico(tec);
            System.out.println("Incidencia registrada y asignada a: " + tec.getNombre());
        } else {
            System.out.println("Incidencia registrada, pero no hay técnico para ese tipo.");
        }
    }


    public Incidencia buscarIncidenciaPorId(int id) {
        for (Incidencia i : incidencias) {
            if (i.getId() == id) return i;
        }
        return null;
    }


    public void listarIncidencias() {
        if (incidencias.isEmpty()) {
            System.out.println("No hay incidencias.");
            return;
        }
        for (Incidencia inc : incidencias) {
            System.out.println(inc);
        }
    }


    public void asignarTecnicoAIncidencia(int idIncidencia, int idTecnico) {

        Incidencia inc = buscarIncidenciaPorId(idIncidencia);
        if (inc == null) {
            System.out.println("No existe esa incidencia.");
            return;
        }

        Tecnico tec = null;
        for (Tecnico t : tecnicos) {
            if (t.getId() == idTecnico) {
                tec = t;
                break;
            }
        }

        if (tec == null) {
            System.out.println("No existe ese técnico.");
            return;
        }

        inc.asignarTecnico(tec);
        System.out.println("Técnico asignado correctamente.");
    }


    public void cambiarEstadoIncidencia(int idIncidencia,
                                        int idTecnico,
                                        EstadoIncidencia nuevoEstado) {

        Tecnico tecnico = null;
        for (Tecnico t : tecnicos) {
            if (t.getId() == idTecnico) {
                tecnico = t;
                break;
            }
        }
        if (tecnico == null) {
            System.out.println("Error: el técnico no existe.");
            return;
        }

        Incidencia inc = buscarIncidenciaPorId(idIncidencia);
        if (inc == null) {
            System.out.println("Error: la incidencia no existe.");
            return;
        }

        inc.cambiarEstado(nuevoEstado);
        System.out.println("Estado actualizado correctamente.");
    }


    public void imprimirReporteGeneral() {
        int abiertas   = 0;
        int enProgreso = 0;
        int cerradas   = 0;

        int hardware = 0;
        int software = 0;
        int red      = 0;

        for (Incidencia inc : incidencias) {

            switch (inc.getEstado()) {
                case ABIERTA:
                    abiertas++;
                    break;
                case EN_PROGRESO:
                    enProgreso++;
                    break;
                case CONCLUIDA:   // usas CONCLUIDA en tu enum
                    cerradas++;
                    break;
            }

            switch (inc.getTipo()) {
                case HARDWARE:
                    hardware++;
                    break;
                case SOFTWARE:
                    software++;
                    break;
                case RED:
                    red++;
                    break;
            }
        }

        System.out.println("===== REPORTE GENERAL DEL LABORATORIO =====");
        System.out.println("Por estado:");
        System.out.println("  Abiertas:    " + abiertas);
        System.out.println("  En progreso: " + enProgreso);
        System.out.println("  Concluidas:  " + cerradas);
        System.out.println();
        System.out.println("Por tipo:");
        System.out.println("  Hardware:    " + hardware);
        System.out.println("  Software:    " + software);
        System.out.println("  Red:         " + red);
        System.out.println("===========================================");
    }


    private Tecnico buscarTecnicoPorTipo(TipoIncidencia tipo) {
        String esp;

        switch (tipo) {
            case HARDWARE:
                esp = "HARDWARE";
                break;
            case SOFTWARE:
                esp = "SOFTWARE";
                break;
            case RED:
                esp = "RED";
                break;
            default:
                return null;
        }

        for (Tecnico t : tecnicos) {
            if (t.getEspecialidad().equalsIgnoreCase(esp)) {
                return t;
            }
        }
        return null;
    }
}
