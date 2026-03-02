package com.registrousuario.ui;

import com.registrousuario.dao.UsuarioDAO;
import com.registrousuario.model.Usuario;

public class Main {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        // Registrar un usuario
        Usuario nuevo = new Usuario(0, "Marcela", "marcela@correo.com", "12345");
        dao.registrarUsuario(nuevo);

        // Buscar usuario por correo
        Usuario encontrado = dao.buscarUsuarioPorCorreo("marcela@correo.com");
        if (encontrado != null) {
            System.out.println("Usuario encontrado: " + encontrado.getNombre());
        }

        // Actualizar usuario
        if (encontrado != null) {
            dao.actualizarUsuario(encontrado.getId(), "Marcela Actualizada");
        }

        // Eliminar usuario
        if (encontrado != null) {
            dao.eliminarUsuario(encontrado.getId());
        }
    }
} /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.resgistrousuario.ui;

/**
 *
 * @author USUARIO
 */
public class Main {
    
}
