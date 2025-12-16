package model;

/**
 * Clase direccion: donde se guarda la información de la dirección del empleado.
 */

public class Direccion implements Registrable {
    private String calle;
    private int numero;
    private String ciudad;
    private String region;
    private String pais;

    public Direccion(String calle, int numero, String ciudad, String region, String pais) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.region = region;
        this.pais = pais;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return """
                Calle: %s 
                Número: %d
                Ciudad: %s 
                Region: %s 
                País: %s
                """.formatted(calle, numero, ciudad, region, pais);
    }

    @Override
    public void mostrarResumen() {
        System.out.println("""
                Calle: %s 
                Número: %d
                Ciudad: %s 
                Region: %s 
                País: %s
                """.formatted(calle, numero, ciudad, region, pais));
    }
}
