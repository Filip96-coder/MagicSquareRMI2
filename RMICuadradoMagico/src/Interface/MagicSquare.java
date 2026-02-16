package Interface;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface MagicSquare extends Remote {
    void fillMagicSquare(int n) throws RemoteException;
    int[][] getSquare() throws RemoteException;
    int getSumRow(int row) throws RemoteException;
    int getSumColumn(int col) throws RemoteException;
    int getSumMainDiagonal() throws RemoteException;
    int getSumSecondaryDiagonal() throws RemoteException;
    boolean isMagicSquare() throws RemoteException;
    int getMagicConstant() throws RemoteException;
    int getSize() throws RemoteException;
}
