package model;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre() {
        super();
    }

    public PaseoLacustre(String tipoEmbarcacion) {
        super();
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public PaseoLacustre(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    public PaseoLacustre(ServicioTuristico servicioTuristico, String tipoEmbarcacion) {
        super(servicioTuristico);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public PaseoLacustre(String nombre, Double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return "PaseoLacustre{" +
                super.toString() +
                ", tipoEmbarcacion='" + tipoEmbarcacion + '\'' +
                '}';
    }
}
