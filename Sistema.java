public class Sistema {
    public static void main(String[] args) {
        System.out.println("Inicializacion del sistema");

        validarParImpar(10);
    }

    public static void validarParImpar(int numero) {
        if (numero % 2 == 0) {
            System.out.println("El numero " + numero + " es par");
        } else {
            System.out.println("El numero " + numero + " es impar");
        }
    }
}
