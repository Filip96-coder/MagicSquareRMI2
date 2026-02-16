package Implement;

import Interface.MagicSquare;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MagicSquareImpl extends UnicastRemoteObject implements MagicSquare {
    
    private int[][] square;
    private int n;
    private static int contadorCuadrados = 0;
    
    public MagicSquareImpl() throws RemoteException {
        super();
        this.n = 0;
        this.square = null;
    }
    
    @Override
    public void fillMagicSquare(int n) throws RemoteException {
        if (n <= 0 || n % 2 == 0) {
            throw new RemoteException("El tamaño debe ser un número impar positivo.");
        }
        
        this.n = n;
        this.square = new int[n][n];
        
        int row = 0;
        int col = n / 2;
        
        for (int num = 1; num <= n * n; num++) {
            square[row][col] = num;
            
            int nextRow = (row - 1 + n) % n;
            int nextCol = (col + 1) % n;
            
            if (square[nextRow][nextCol] != 0) {
                row = (row + 1) % n;
            } else {
                row = nextRow;
                col = nextCol;
            }
        }
        
        // Registrar la creación del cuadrado en el servidor
        registrarCuadrado(n);
        displaySquare();
    }

    private void displaySquare() {
        if (square == null) {
            System.out.println("El cuadrado no ha sido generado.");
            return;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d ", square[i][j]);
            }
            System.out.println();
        }
    }   
    
    private synchronized void registrarCuadrado(int size) {
        contadorCuadrados++;
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        int constante = size * (size * size + 1) / 2;
        System.out.printf("  [%d] Cuadrado generado: %dx%d | Constante: %d | %s%n",
                contadorCuadrados,
                size,
                size,
                constante,
                ahora.format(formato));
    }
    
    @Override
    public int[][] getSquare() throws RemoteException {
        if (square == null) {
            throw new RemoteException("El cuadrado no ha sido inicializado.");
        }
        return square;
    }
    
    @Override
    public int getSumRow(int row) throws RemoteException {
        if (row < 0 || row >= n) {
            throw new RemoteException("Fila inválida.");
        }
        int sum = 0;
        for (int j = 0; j < n; j++) {
            sum += square[row][j];
        }
        return sum;
    }
    
    @Override
    public int getSumColumn(int col) throws RemoteException {
        if (col < 0 || col >= n) {
            throw new RemoteException("Columna inválida.");
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += square[i][col];
        }
        return sum;
    }
    
    @Override
    public int getSumMainDiagonal() throws RemoteException {
        if (square == null) {
            throw new RemoteException("El cuadrado no ha sido inicializado.");
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += square[i][i];
        }
        return sum;
    }
    
    @Override
    public int getSumSecondaryDiagonal() throws RemoteException {
        if (square == null) {
            throw new RemoteException("El cuadrado no ha sido inicializado.");
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += square[i][n - 1 - i];
        }
        return sum;
    }
    
    @Override
    public boolean isMagicSquare() throws RemoteException {
        if (square == null) {
            return false;
        }
        
        int magicConstant = getMagicConstant();
        
        for (int i = 0; i < n; i++) {
            if (getSumRow(i) != magicConstant) {
                return false;
            }
        }
        
        for (int j = 0; j < n; j++) {
            if (getSumColumn(j) != magicConstant) {
                return false;
            }
        }
        
        if (getSumMainDiagonal() != magicConstant || 
            getSumSecondaryDiagonal() != magicConstant) {
            return false;
        }
        
        return true;
    }
    
    @Override
    public int getMagicConstant() throws RemoteException {
        if (square == null) {
            throw new RemoteException("El cuadrado no ha sido inicializado.");
        }
        return n * (n * n + 1) / 2;
    }
    
    @Override
    public int getSize() throws RemoteException {
        return n;
    }
}
