import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class matrizInversa {
    public static BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
    public static String entrada;

    public static void llenarMatriz(int[][] m1){
        int n;
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1.length; j++) {
                System.out.println("escriba el dato " + m1[i][j] + " de la matriz: ");
                entrada = bufer.readLine();
                n = Integer.parseInt(entrada);
            }
        }
    }

    public static void main(String[] args) throws IOException{
        int[][] matriz = new int[3][3]

        llenarMatriz(matriz);
    }
}
