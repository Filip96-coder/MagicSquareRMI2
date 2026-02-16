package Client;

import Interface.MagicSquare;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.Dimension;
import java.net.URL;
import java.io.File;
import java.rmi.Naming;

public class MagicSquareClientGUI {
    
    private static MagicSquare magicSquare;
    private static int n;
    
    public static void main(String[] args) {
        try {
            // Conectar con el servidor
            magicSquare = (MagicSquare) Naming.lookup("rmi://localhost:1090/MagicSquareService");
            JOptionPane.showMessageDialog(null, 
                "✓ Conexión con el servidor establecida.", 
                "Conexión Exitosa", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Solicitar tamaño del cuadrado
            boolean validSize = false;
            while (!validSize) {
                String input = JOptionPane.showInputDialog(null,
                    "Ingrese el tamaño del cuadrado mágico\n(número impar, ej: 3, 5, 7):",
                    "Tamaño del Cuadrado",
                    JOptionPane.QUESTION_MESSAGE);
                
                if (input == null) {
                    return; // Usuario canceló
                }
                
                try {
                    n = Integer.parseInt(input);
                    if (n <= 0 || n % 2 == 0) {
                        JOptionPane.showMessageDialog(null,
                            "✗ Error: Debe ingresar un número impar positivo.",
                            "Entrada Inválida",
                            JOptionPane.ERROR_MESSAGE);
                    } else {
                        validSize = true;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                        "✗ Error: Ingrese un número válido.",
                        "Entrada Inválida",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
            
            // Generar el cuadrado
            magicSquare.fillMagicSquare(n);
            JOptionPane.showMessageDialog(null,
                "✓ Cuadrado mágico " + n + "x" + n + " generado.",
                "Cuadrado Generado",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Menú principal
            int choice = 0;
            while (choice != 9) {
                String menu = "╔════════════════════════════════════════╗\n" +
                             "║    MENÚ - CUADRADO MÁGICO RMI          ║\n" +
                             "╚════════════════════════════════════════╝\n\n" +
                             "1. Mostrar cuadrado mágico\n" +
                             "2. Suma de una fila\n" +
                             "3. Suma de una columna\n" +
                             "4. Suma de diagonal principal\n" +
                             "5. Suma de diagonal secundaria\n" +
                             "6. Verificar si es cuadrado mágico\n" +
                             "7. Mostrar constante mágica\n" +
                             "8. Recorrer todas las posiciones\n" +
                             "9. Salir\n\n" +
                             "Seleccione una opción:";
                
                String choiceStr = JOptionPane.showInputDialog(null,
                    menu,
                    "Menú Principal",
                    JOptionPane.QUESTION_MESSAGE);
                
                if (choiceStr == null) break; // Usuario canceló
                
                try {
                    choice = Integer.parseInt(choiceStr);
                    
                    switch (choice) {
                        case 1:
                            displaySquareGUI();
                            break;
                            
                        case 2:
                            sumRowGUI();
                            break;
                            
                        case 3:
                            sumColumnGUI();
                            break;
                            
                        case 4:
                            int sumMainDiag = magicSquare.getSumMainDiagonal();
                            JOptionPane.showMessageDialog(null,
                                "→ Suma diagonal principal: " + sumMainDiag,
                                "Resultado",
                                JOptionPane.INFORMATION_MESSAGE);
                            break;
                            
                        case 5:
                            int sumSecondDiag = magicSquare.getSumSecondaryDiagonal();
                            JOptionPane.showMessageDialog(null,
                                "→ Suma diagonal secundaria: " + sumSecondDiag,
                                "Resultado",
                                JOptionPane.INFORMATION_MESSAGE);
                            break;
                            
                        case 6:
                            if (magicSquare.isMagicSquare()) {
                                showMagicSquareMessageWithImage();
                            } else {
                                JOptionPane.showMessageDialog(null,
                                    "✗ NO es un cuadrado mágico.",
                                    "Verificación",
                                    JOptionPane.WARNING_MESSAGE);
                            }
                            break;
                            
                        case 7:
                            int constant = magicSquare.getMagicConstant();
                            String formulaMsg = "→ Constante mágica: " + constant + "\n" +
                                              "Fórmula: n(n²+1)/2 = " + n + "(" + (n*n) + "+1)/2";
                            JOptionPane.showMessageDialog(null,
                                formulaMsg,
                                "Constante Mágica",
                                JOptionPane.INFORMATION_MESSAGE);
                            break;
                            
                        case 8:
                            traverseAllPositionsGUI();
                            break;
                            
                        case 9:
                            JOptionPane.showMessageDialog(null,
                                "Saliendo...",
                                "Despedida",
                                JOptionPane.INFORMATION_MESSAGE);
                            break;
                            
                        default:
                            JOptionPane.showMessageDialog(null,
                                "✗ Opción inválida.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                        "✗ Error: Ingrese un número válido.",
                        "Entrada Inválida",
                        JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                        "✗ Error: " + e.getMessage(),
                        "Error RMI",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error de conexión: " + e.getMessage(),
                "Error Fatal",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private static void displaySquareGUI() throws Exception {
        int[][] square = magicSquare.getSquare();
        int constant = magicSquare.getMagicConstant();
        
        StringBuilder sb = new StringBuilder();
        sb.append("┌─ CUADRADO MÁGICO ").append(n).append("x").append(n).append(" ─┐\n");
        
        for (int i = 0; i < n; i++) {
            sb.append("│ ");
            for (int j = 0; j < n; j++) {
                sb.append(String.format("%4d ", square[i][j]));
            }
            sb.append("│ = ").append(constant).append("\n");
        }
        
        sb.append("└");
        for (int j = 0; j < n; j++) sb.append("─────");
        sb.append("┘\n  ");
        
        for (int j = 0; j < n; j++) sb.append(String.format("%4d ", constant));
        sb.append("  Diag: ").append(constant);
        
        JOptionPane.showMessageDialog(null,
            sb.toString(),
            "Cuadrado Mágico",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void sumRowGUI() throws Exception {
        String input = JOptionPane.showInputDialog(null,
            "Ingrese número de fila (1 a " + n + "):",
            "Suma de Fila",
            JOptionPane.QUESTION_MESSAGE);
        
        if (input == null) return;
        
        try {
            int row = Integer.parseInt(input) - 1;
            if (row >= 0 && row < n) {
                int sum = magicSquare.getSumRow(row);
                JOptionPane.showMessageDialog(null,
                    "→ Suma fila " + (row + 1) + ": " + sum,
                    "Resultado",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                    "✗ Fila inválida.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "✗ Error: Ingrese un número válido.",
                "Entrada Inválida",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private static void sumColumnGUI() throws Exception {
        String input = JOptionPane.showInputDialog(null,
            "Ingrese número de columna (1 a " + n + "):",
            "Suma de Columna",
            JOptionPane.QUESTION_MESSAGE);
        
        if (input == null) return;
        
        try {
            int col = Integer.parseInt(input) - 1;
            if (col >= 0 && col < n) {
                int sum = magicSquare.getSumColumn(col);
                JOptionPane.showMessageDialog(null,
                    "→ Suma columna " + (col + 1) + ": " + sum,
                    "Resultado",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                    "✗ Columna inválida.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "✗ Error: Ingrese un número válido.",
                "Entrada Inválida",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private static void traverseAllPositionsGUI() throws Exception {
        int[][] square = magicSquare.getSquare();
        StringBuilder sb = new StringBuilder();
        sb.append("→ Recorriendo todas las posiciones:\n\n");
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(String.format("  [%d][%d] = %d\n", i, j, square[i][j]));
            }
        }
        
        JOptionPane.showMessageDialog(null,
            sb.toString(),
            "Todas las Posiciones",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showMagicSquareMessageWithImage() {
        try {
            // Obtener la ruta base del proyecto (directorio donde se ejecuta)
            String basePath = System.getProperty("user.dir");
            System.out.println("[DEBUG] Ruta base: " + basePath);
            
            // Intentar cargar la imagen desde varias rutas posibles
            java.io.File imageFile = null;
            URL imageUrl = null;
            
            // Ruta 1: src/Client/resources/creanme.avif (desde raíz del proyecto)
            imageFile = new java.io.File(basePath + "/src/Client/resources/creanme.png");
            System.out.println("[DEBUG] Intentando ruta 1: " + imageFile.getAbsolutePath());
            
            if (!imageFile.exists()) {
                // Ruta 2: resources/creanme.avif (alternativa)
                imageFile = new java.io.File(basePath + File.separator + "resources" + File.separator + "creanme.png");
                System.out.println("[DEBUG] Intentando ruta 2: " + imageFile.getAbsolutePath());
            }
            if (!imageFile.exists()) {
                // Ruta 3: bin/resources/creanme.avif (compilado)
                imageFile = new java.io.File(basePath + File.separator + "bin" + File.separator + "resources" + File.separator + "creanme.png");
            }
            
            // Si encuentra el archivo, convertir a URL
            if (imageFile.exists()) {
                imageUrl = imageFile.toURI().toURL();
            } else {
                System.out.println("[DEBUG] ¡IMAGEN NO ENCONTRADA!");
            }
            
            JPanel panel = new JPanel(new BorderLayout(10, 10));
            panel.setPreferredSize(new Dimension(400, 300)); // Tamaño mínimo del panel
            
            // Mensaje de texto
            JLabel messageLabel = new JLabel("<html><div style='text-align: center;'>" +
                    "✓ ¡SÍ es un cuadrado mágico creanme porfavorcito!" +
                    "</div></html>");
            
            if (imageUrl != null) {
                try {
                    // Si la imagen existe, agregarla al panel
                    ImageIcon imageIcon = new ImageIcon(imageUrl);
                    
                    // Verificar si la imagen se cargó correctamente
                    if (imageIcon.getImageLoadStatus() == java.awt.MediaTracker.COMPLETE) {
                        System.out.println("[DEBUG] Imagen cargada exitosamente");
                        System.out.println("[DEBUG] Dimensiones: " + imageIcon.getIconWidth() + "x" + imageIcon.getIconHeight());
                        
                        // Redimensionar la imagen si es demasiado grande
                        Image scaledImage = imageIcon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
                        ImageIcon scaledIcon = new ImageIcon(scaledImage);
                        JLabel imageLabel = new JLabel(scaledIcon);
                        panel.add(imageLabel, BorderLayout.CENTER);
                        panel.add(messageLabel, BorderLayout.SOUTH);
                    } else {
                        System.out.println("[DEBUG] Error: El formato AVIF podría no ser soportado por ImageIcon");
                        panel.add(messageLabel, BorderLayout.CENTER);
                    }
                } catch (Exception e) {
                    System.out.println("[DEBUG] Excepción al cargar imagen: " + e.getMessage());
                    e.printStackTrace();
                    panel.add(messageLabel, BorderLayout.CENTER);
                }
            } else {
                // Si no existe la imagen, mostrar solo el mensaje
                panel.add(messageLabel, BorderLayout.CENTER);
                System.out.println("[DEBUG] Mostrando solo el mensaje sin imagen");
            }
            
            JOptionPane.showMessageDialog(null,
                panel,
                "Verificación",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            // Si hay error al cargar la imagen, mostrar solo el mensaje
            System.err.println("[ERROR] Excepción en showMagicSquareMessageWithImage: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                "✓ ¡SÍ es un cuadrado mágico creanme porfavorcito!",
                "Verificación",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
