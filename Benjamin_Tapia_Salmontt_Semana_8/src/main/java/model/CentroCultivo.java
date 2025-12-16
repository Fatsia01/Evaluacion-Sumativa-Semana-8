package model;

public class CentroCultivo extends UnidadOperativa implements Registrable {

    private double toneladas;

    public CentroCultivo(String nombre, String comuna, double toneladas) {
        super(nombre, comuna);
        this.toneladas = toneladas;
    }

    public CentroCultivo() {
        super(); // Inicialización de la lista vacía
    }

    public double getToneladas() {
        return toneladas;
    }

    public void setToneladas(double toneladas) {
        this.toneladas = toneladas;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("""
                Centro: %s
                Comuna: %s
                Toneladas: %s   
                """.formatted(nombre, comuna, toneladas));
    }

    @Override
    public void mostrarResumen() {
        System.out.println("""
                Centro: %s
                Comuna: %s
                Toneladas: %s   
                """.formatted(nombre, comuna, toneladas));
    }
}
