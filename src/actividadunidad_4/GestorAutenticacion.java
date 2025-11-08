/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadunidad_4;

/**
 *
 * @author Sebastian
 */
public class GestorAutenticacion {
    private ServicioAutenticacion ServAutenticacion;

    public GestorAutenticacion(ServicioAutenticacion servicioAutenticacion) {
        this.ServAutenticacion = servicioAutenticacion;
    }

    public boolean autenticarUsuario(String usuario, String contrasena) {
        return ServAutenticacion.autenticar(usuario, contrasena);
    }
}

