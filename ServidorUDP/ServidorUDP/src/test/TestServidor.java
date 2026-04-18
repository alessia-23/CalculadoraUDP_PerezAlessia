package test;
import  entidades.Servidor;

public class TestServidor {
    public static void main(String[] args) throws Exception {
        // Crear una instancia
        Servidor servidor = new Servidor();
        servidor.operar(5000);
    }
}
