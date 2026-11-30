package model;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroParadas;

    public RutaGastronomica() {
        super();
    }

    public RutaGastronomica(int numeroParadas) {
        super();
        this.numeroParadas = numeroParadas;
    }

    public RutaGastronomica(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    public RutaGastronomica(ServicioTuristico servicioTuristico, int numeroParadas) {
        super(servicioTuristico);
        this.numeroParadas = numeroParadas;
    }

    public RutaGastronomica(String nombre, Double duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        this.numeroParadas = numeroParadas;
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    @Override
    public String toString() {
        return "RutaGastronomica{" +
                super.toString() +
                ", numeroParadas=" + numeroParadas +
                '}';
    }
}
