package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {

    // El cliente debe conocer la IP y el puerto del servidor
    public String enviar(String IP, int puerto, double n1, double n2, String operacion) throws Exception {

        // Crear el socket del cliente (no se especifica puerto porque es automático)
        DatagramSocket socket = new DatagramSocket();

        // Obtener la dirección IP del servidor
        InetAddress direccion = InetAddress.getByName(IP);

        // Preparar los datos a enviar (formato: n1,n2,operacion)
        String datos = n1 + "," + n2 + "," + operacion;

        // Convertir los datos a bytes (NO se envían Strings directamente)
        byte[] bufferS = datos.getBytes();

        // Crear el paquete de salida con IP y puerto del servidor
        DatagramPacket salida = new DatagramPacket(bufferS, bufferS.length, direccion, puerto);

        // Enviar la petición al servidor
        socket.send(salida);

        // Preparar buffer para recibir la respuesta del servidor
        byte[] bufferE = new byte[1024];
        DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);

        // Esperar la respuesta del servidor
        socket.receive(entrada);

        // Convertir la respuesta a String
        String respuesta = new String(entrada.getData(), 0, entrada.getLength());

        // Cerrar el socket (importante para liberar recursos)
        socket.close();

        // Retornar la respuesta para mostrarla en la interfaz
        return respuesta;
    }
}