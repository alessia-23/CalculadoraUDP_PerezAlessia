package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
/*
    public double sumar(double n1, double n2){    // Para ir modularizando se puede separar la suma
        return n1+n2;
    }

 */

    private  Modelo modelo = new Modelo();
    // Colocar la lógica del servidor
    // Para evitar inconvenientes por bloqueos por parte del firewall o demás usar exepciones, usar throws Exception

    public void operar(int puerto) throws Exception{
        // Crear el socket del datagrama
        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("Servidor corrieno en el puerto: "+ puerto); // Si todo está correcto se envia este mensaje
        while (true) {
            // Recibir petición del cliente
            byte[] bufferE = new byte[1024];
            DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);
            socket.receive(entrada);

            // Procesar
            // Del datagrama extraer la información, y convertirlo
            String recibido = new String(entrada.getData(), 0, entrada.getLength());
            String[] partes = recibido.trim().split(",");  //split para poderle separar, separa el arreglo y cada parte del arreglo
            double n1 = Double.parseDouble(partes[0]);
            double n2 = Double.parseDouble(partes[1]);

            String operacion = partes [2];
            double respuesta = 0.0;

            if (operacion.equals("+")){respuesta = modelo.sumar(n1, n2);}
            if (operacion.equals("-")){respuesta = modelo.restar(n1, n2);}
            if (operacion.equals("*")){respuesta = modelo.multiplicar(n1, n2);}
            if (operacion.equals("/")){ respuesta = modelo.dividir(n1, n2);}
            // Sumamos las respuestas
            //double respuesta = n1 + n2;
            //double respuesta = sumar(2, 3);

            // Devolver la solicitud  // crear un buffer de salida
            byte[] bufferS = String.valueOf(respuesta).getBytes(); // Convertir a Bytes NO enviar String o doubles    // Se está creando el buffer de salida
            DatagramPacket salida = new DatagramPacket(bufferS, bufferS.length, entrada.getAddress(), entrada.getPort()); // en el length poner dos parámetros más para enviar al cliente colocar su respectivo ip y su puerto
            socket.send(salida);  // Para enviar la info al cliente
            // En la cabecera del datagrama viene anexado la ip y el puerto deldestinatario-cliente
        }

    }


}