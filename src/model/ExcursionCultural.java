package model;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural() {
        super();
    }

    public ExcursionCultural(String lugarHistorico) {
        super();
        this.lugarHistorico = lugarHistorico;
    }

    public ExcursionCultural(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    public ExcursionCultural(ServicioTuristico servicioTuristico, String lugarHistorico) {
        super(servicioTuristico);
        this.lugarHistorico = lugarHistorico;
    }

    public ExcursionCultural(String nombre, Double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return "ExcursionCultural{" +
                super.toString() +
                ", lugarHistorico='" + lugarHistorico + '\'' +
                "}";
    }
}
