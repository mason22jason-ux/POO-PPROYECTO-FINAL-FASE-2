package usuarios;

public class SesionUsuario {

    private static String rolUsuario;

    public static void iniciarSesion(String rol) {
        rolUsuario = rol;
    }

    public static String getRolUsuario() {
        return rolUsuario;
    }

    public static void cerrarSesion() {
        rolUsuario = null;
    }
}