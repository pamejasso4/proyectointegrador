public class Tecnico extends Usuario {

    private int id;
    private String especialidad;

    public Tecnico(int id, String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.id = id;
        this.especialidad = especialidad;
    }

    public int getId() {
        return id;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String getIdentificador() {
        return String.valueOf(id);
    }

    @Override
    public String toString() {
        return "Tecnico{" +
                "id=" + id +
                ", especialidad='" + especialidad + '\'' +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}


