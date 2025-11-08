/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadunidad_4;

/**
 *
 * @author Sebastian
 */
public class AlmacenamientoNube implements Almacenamiento {
    
    @Override
    public void guardar(String nombreArchivo) {
        System.out.println("Guardando archivo en la nube.... " + nombreArchivo);
    }

    @Override
    public String recuperar(String nombreArchivo) {
        System.out.println("Recuperando archivo de la nube... " + nombreArchivo);
        return nombreArchivo;
    }
}
