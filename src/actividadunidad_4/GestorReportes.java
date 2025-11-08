/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadunidad_4;

/**
 *
 * @author Sebastian
 */
public class GestorReportes {
    private GeneradorReporte genReporte;

    public GestorReportes(GeneradorReporte generadorReporte) {
        this.genReporte = generadorReporte;
    }

    public void Reporte(String datos) {
        genReporte.Reporte(datos);
    }
}
