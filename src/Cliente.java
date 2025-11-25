import java.io.IOException;
import java.net.*;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Cliente {

    public static void main(String[] args) {

        int puerto_servidor = 6666;
        byte[] buffer = new byte[1024];
        String[] listaPalabras = {
                "datagrama",
                "paralelepipedo",
                "hipotenusa",
                "sinteleysincerveza",
                "homeropierdelacabeza"
        };


        try {
            InetAddress direccionServidor = InetAddress.getByName("localhost");

            DatagramSocket datagramSocket = new DatagramSocket();
            DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);


            String msj = Arrays.toString(listaPalabras);
            buffer = msj.getBytes();

            DatagramPacket pregunta = new DatagramPacket(buffer, buffer.length, direccionServidor, puerto_servidor);
            datagramSocket.send(pregunta);
            System.out.println("Enviado el mensaje al servidor");

            datagramSocket.receive(peticion);

            System.out.println("Recibo msj del servidor");

            String msjServidor = new String(peticion.getData(),0, peticion.getLength());
            System.out.println("Respuesta del servidor = " + msjServidor);
            System.out.println("La longitud de la palabra es = " + msjServidor.length() + " letras");

        } catch (SocketException e) {
            System.out.println("Error con el socket(cliente): "+ e.getMessage());
        } catch (UnknownHostException e) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, e);
        } catch (IOException e) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}