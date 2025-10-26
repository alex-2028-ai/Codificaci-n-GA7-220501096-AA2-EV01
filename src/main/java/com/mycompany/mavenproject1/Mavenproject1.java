package com.mycompany.mavenproject1;

import com.example.jdbc.dao.UsuarioDAO;
import com.example.jdbc.model.Usuario;

public class Mavenproject1 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Wilmer", "wilmer@email.com");
        usuario.setNombre("Ana Torres");
        usuario.setCorreo("ana.torres@example.com");

        UsuarioDAO dao = new UsuarioDAO();
        if (!dao.existeCorreo(usuario.getCorreo())) {
            dao.insertarUsuario(usuario);
            System.out.println("Usuario insertado correctamente.");
        } else {
            System.out.println(" El usuario ya existe. No se insertó.");
        }
        
        //dao.insertarUsuario(usuario);
        

        //System.out.println("Usuario insertado correctamente.");
        System.out.println("?Lista de usuarios:");
        for (Usuario u : dao.listarUsuarios()) {
        System.out.println("ID: " + u.getId() + ", Nombre: " + u.getNombre() + ", Correo: " + u.getCorreo());
}
        
        
    }
    
    
    
}
