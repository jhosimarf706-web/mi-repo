public class Sistema {
    public static void main(String[] args) {
        System.out.println("Inicializacion del sistema");

        validarParImpar(10);

        if (autenticarUsuario("admin", "1234")) {
            System.out.println("Autenticacion exitosa");
        } else {
            System.out.println("Usuario o contrasena incorrectos");
        }
    }

    public static void validarParImpar(int numero) {
        if (numero % 2 == 0) {
            System.out.println("El numero " + numero + " es par");
        } else {
            System.out.println("El numero " + numero + " es impar");
        }
    }

    public static boolean autenticarUsuario(String usuario, String contrasena) {
        String usuarioValido = "admin";
        String contrasenaValida = "1234";

        return usuario.equals(usuarioValido) && contrasena.equals(contrasenaValida);
    }
}
