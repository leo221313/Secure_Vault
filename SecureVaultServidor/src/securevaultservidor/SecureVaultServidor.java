package securevaultservidor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;


public class SecureVaultServidor {
    
    private static final int PUERTO = 5005;
    
    public static void main(String[] args) {
        
        System.out.println("[SecureVaultServidor] INICIANDO SERVIDOR DE TRANSACCIONES EN EL PUERTO"+PUERTO);
        
        try(ServerSocket serverSocket = new ServerSocket(PUERTO)){
            
            while (true){
                System.out.println("[Banco 5T] Esperando conexion de cliente para tansacciones...");
                Socket socketCliente = serverSocket.accept();
                System.out.println("[Banco 5T] Cliente conectado desde la IP:" + socketCliente.getInetAddress());
                manejarPeticion(socketCliente);
            }
            
        }catch (Exception e){
            System.out.println("[SecureVaultServidor] Error al encender el servidor: "+e.getMessage());
        }
    }
    
 
    
}
