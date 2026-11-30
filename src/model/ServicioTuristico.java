package model;

public class ServicioTuristico {
    private String nombre;
    private Double duracionHoras;

    public ServicioTuristico() {
    }

    public ServicioTuristico(ServicioTuristico servicioTuristico) {
        this.nombre = servicioTuristico.nombre;
        this.duracionHoras = servicioTuristico.duracionHoras;
    }

    public ServicioTuristico(String nombre, Double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(Double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                '}';
    }
}
