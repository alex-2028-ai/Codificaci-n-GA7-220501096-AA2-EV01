import com.example.jdbc.model.Usuario;
import com.example.jdbc.dao.UsuarioDAO;

public class PruebaUsuarioDAO {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        // Insertar usuario
        Usuario nuevo = new Usuario("Wilmer", "wilmer@email.com");
        dao.insertarUsuario(nuevo);
        System.out.println("Usuario insertado correctamente.");
    }
}



        // Consulta
        /*
        for (Usuario u : dao.listarUsuarios()) {
            System.out.println("ID: " + u.getId() + ", Nombre: " + u.getNombre() + ", Correo: " + u.getCorreo());
        }
        */


        // Actualización
        //Usuario actualizado = new Usuario(9, "Laura Gomez", "Laura@example.com");
        //dao.actualizarUsuario(actualizado);

        // Eliminación
        
        boolean existe = dao.listarUsuarios().stream()
            .anyMatch(u -> u.getId() == 6);

        if (existe) {
            dao.eliminarUsuario(6);
            System.out.println("Usuario con ID 7 eliminado.");
        } else {
            System.out.println(" No se encontró el usuario con ID 7.");
        }
        
        
    }
}