/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadunidad_4;

/**
 *
 * @author Sebastian
 */
    public class ReporteExcel implements GeneradorReporte {
        
    @Override
    public void Reporte(String datos) {
        System.out.println("Generando reporte enExcel.... " + datos);
    }
}

