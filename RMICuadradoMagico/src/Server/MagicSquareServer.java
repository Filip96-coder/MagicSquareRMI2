package Server;

import Implement.MagicSquareImpl;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class MagicSquareServer {
    
    public static void main(String[] args) {
        try {
            int port = 1090;
            LocateRegistry.createRegistry(port);
            MagicSquareImpl magicSquareImpl = new MagicSquareImpl();
            Naming.rebind("rmi://localhost:"+ port +"/MagicSquareService", magicSquareImpl);
            
            System.out.println("╔════════════════════════════════════════╗");
            System.out.println("║  Servidor RMI - Cuadrado Mágico        ║");
            System.out.println("║  Puerto: "+ port +"                         ║");
            System.out.println("║  Estado: ACTIVO ✓                      ║");
            System.out.println("╚════════════════════════════════════════╝");
            
        } catch (Exception e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
