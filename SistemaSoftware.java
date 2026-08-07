/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producto;

/**
 *
 * @author elvis
 */
public class SistemaSoftware {

    private int id;
    private String nombreModulo;
    private double precioLicencia;
    private String tipoLicencia;

    public SistemaSoftware(int id, String nombreModulo, double precioLicencia, String tipoLicencia) {
        this.id = id;
        this.nombreModulo = nombreModulo;
        this.precioLicencia = precioLicencia;
        this.tipoLicencia = tipoLicencia;
    }

    public int getId() {
        return id;
    }

    public String getNombreModulo() {
        return nombreModulo;
    }

    public double getPrecioLicencia() {
        return precioLicencia;
    }

    public String getTipoLicencia() {
        return tipoLicencia;
    }

    @Override
    public String toString() {
        return nombreModulo + " (" + tipoLicencia + ")";
    }
}
