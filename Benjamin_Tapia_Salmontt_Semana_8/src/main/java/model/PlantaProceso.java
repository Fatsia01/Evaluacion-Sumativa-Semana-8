package model;

public class PlantaProceso extends UnidadOperativa implements Registrable {

    private double capacidadProceso;

    public PlantaProceso(String nombre, String comuna, double capacidadProceso) {
        super(nombre, comuna);
        this.capacidadProceso = capacidadProceso;
    }

    public PlantaProceso(){
        super();
    }

    public double getCapacidadProceso() {
        return capacidadProceso;
    }

    public void setCapacidadProceso(double capacidadProceso) {
        this.capacidadProceso = capacidadProceso;
    }

    @Override
    public void  mostrarInformacion() {
        System.out.println("""
                Nombre: %s
                Comuna: %s
                Capacidad de la planta: %s toneladas
                """.formatted(nombre, comuna, capacidadProceso));
    }

    @Override
    public void mostrarResumen() {
        System.out.println("""
                Nombre: %s
                Comuna: %s
                Capacidad de la planta: %s toneladas
                """.formatted(nombre, comuna, capacidadProceso));
    }

}
