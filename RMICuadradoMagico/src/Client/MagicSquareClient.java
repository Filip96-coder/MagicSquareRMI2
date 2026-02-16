package Client;

import Interface.MagicSquare;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.Naming;

public class MagicSquareClient {
    
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int choice = 0;
        
        try {
            MagicSquare magicSquare = (MagicSquare) Naming.lookup("rmi://localhost:1090/MagicSquareService");
            System.out.println("✓ Conexión con el servidor establecida.\n");
            
            System.out.print("Ingrese el tamaño del cuadrado mágico (número impar, ej: 3, 5, 7): ");
            int n = Integer.parseInt(br.readLine());
            
            while (n <= 0 || n % 2 == 0) {
                System.out.println("✗ Error: Debe ingresar un número impar positivo.");
                System.out.print("Ingrese el tamaño: ");
                n = Integer.parseInt(br.readLine());
            }
            
            magicSquare.fillMagicSquare(n);
            System.out.println("\n✓ Cuadrado mágico " + n + "x" + n + " generado.\n");
            
            do {
                System.out.println("╔════════════════════════════════════════╗");
                System.out.println("║    MENÚ - CUADRADO MÁGICO RMI          ║");
                System.out.println("╚════════════════════════════════════════╝");
                System.out.println("1. Mostrar cuadrado mágico");
                System.out.println("2. Suma de una fila");
                System.out.println("3. Suma de una columna");
                System.out.println("4. Suma de diagonal principal");
                System.out.println("5. Suma de diagonal secundaria");
                System.out.println("6. Verificar si es cuadrado mágico");
                System.out.println("7. Mostrar constante mágica");
                System.out.println("8. Recorrer todas las posiciones");
                System.out.println("9. Salir");
                System.out.print("OPCIÓN: ");
                choice = Integer.parseInt(br.readLine());
                
                switch (choice) {
                    case 1:
                        displaySquare(magicSquare);
                        break;
                        
                    case 2:
                        System.out.print("Ingrese número de fila (1 a " + n + "): ");
                        int row = Integer.parseInt(br.readLine()) - 1;
                        if (row >= 0 && row < n) {
                            System.out.println("→ Suma fila " + (row+1) + ": " + magicSquare.getSumRow(row));
                        } else {
                            System.out.println("✗ Fila inválida.");
                        }
                        break;
                        
                    case 3:
                        System.out.print("Ingrese número de columna (1 a " + n + "): ");
                        int col = Integer.parseInt(br.readLine()) - 1;
                        if (col >= 0 && col < n) {
                            System.out.println("→ Suma columna " + (col+1) + ": " + magicSquare.getSumColumn(col));
                        } else {
                            System.out.println("✗ Columna inválida.");
                        }
                        break;
                        
                    case 4:
                        System.out.println("→ Suma diagonal principal: " + magicSquare.getSumMainDiagonal());
                        break;
                        
                    case 5:
                        System.out.println("→ Suma diagonal secundaria: " + magicSquare.getSumSecondaryDiagonal());
                        break;
                        
                    case 6:
                        if (magicSquare.isMagicSquare()) {
                            System.out.println("✓ ¡SÍ es un cuadrado mágico!");
                        } else {
                            System.out.println("✗ NO es un cuadrado mágico.");
                        }
                        break;
                        
                    case 7:
                        int constant = magicSquare.getMagicConstant();
                        System.out.println("→ Constante mágica: " + constant);
                        System.out.println("   Fórmula: n(n²+1)/2 = " + n + "(" + (n*n) + "+1)/2");
                        break;
                        
                    case 8:
                        traverseAllPositions(magicSquare);
                        break;
                        
                    case 9:
                        System.out.println("Saliendo...");
                        break;
                        
                    default:
                        System.out.println("✗ Opción inválida.");
                }
            } while (choice != 9);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (br != null) br.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private static void displaySquare(MagicSquare magicSquare) throws Exception {
        int[][] square = magicSquare.getSquare();
        int n = magicSquare.getSize();
        int constant = magicSquare.getMagicConstant();
        
        System.out.println("\n┌─ CUADRADO MÁGICO " + n + "x" + n + " ─┐");
        for (int i = 0; i < n; i++) {
            System.out.print("│ ");
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d ", square[i][j]);
            }
            System.out.println("│ = " + constant);
        }
        System.out.print("└");
        for (int j = 0; j < n; j++) System.out.print("─────");
        System.out.println("┘");
        System.out.print("  ");
        for (int j = 0; j < n; j++) System.out.printf("%4d ", constant);
        System.out.println("  Diag: " + constant + "\n");
    }
    
    private static void traverseAllPositions(MagicSquare magicSquare) throws Exception {
        int[][] square = magicSquare.getSquare();
        int n = magicSquare.getSize();
        System.out.println("\n→ Recorriendo todas las posiciones:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("  [%d][%d] = %d\n", i, j, square[i][j]);
            }
        }
    }
}
