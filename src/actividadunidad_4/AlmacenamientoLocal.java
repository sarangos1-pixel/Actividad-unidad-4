/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadunidad_4;

/**
 *
 * @author Sebastian
 */
public class AlmacenamientoLocal implements Almacenamiento {
    
   @Override
   public void guardar(String nombreArchivo){
        System.out.println("Guardando archivo en local...." + nombreArchivo);
   }  
   
   @Override
   public  String recuperar(String nombreArchivo){
       System.out.println("Recuperando achivo local...." + nombreArchivo);
       return nombreArchivo;
  
   }
     
}
