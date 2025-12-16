package model;

public class UnidadOperativa { //Super clase, para ser heredada a las clases CentroCultivo y PlantaProceso
    protected String nombre;
    protected String comuna;

    public UnidadOperativa(String nombre, String comuna) {
        this.nombre = nombre;
        this.comuna = comuna;
    }

    public UnidadOperativa() {

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public void mostrarInformacion() {
        System.out.println("""
                Nombre: %s
                Comuna: %s
                """.formatted(nombre, comuna));
    }
}
