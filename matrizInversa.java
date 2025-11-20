import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class matrizInversa {
    
    public static BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
    public static String entrada; 
    
    

    public static void llenarMatriz(double[][] m1) throws IOException {
        double n;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                //
                System.out.print("Escriba el dato m1[" + i + "][" + j + "] de la matriz: ");
                entrada = bufer.readLine();
                n = Double.parseDouble(entrada);
                m1[i][j] = n;
            }
        }
    }

    public static void imprimirMatriz(double[][] matriz) {
        System.out.println("Contenido de la Matriz");
        for (double[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
        
    }

    

    public static double[][] obtenerSubmatriz(double[][] matriz, int filaEliminar, int colEliminar) {
        double[][] submatriz = new double[2][2];
        int sub_i = 0;
        
        for (int i = 0; i < 3; i++) {
            if (i == filaEliminar) continue;
            
            int sub_j = 0;
            for (int j = 0; j < 3; j++) {
                if (j == colEliminar) continue;
                
                submatriz[sub_i][sub_j] = matriz[i][j];
                sub_j++;
            }
            sub_i++;
        }
        return submatriz;
    }

    public static double[][] calcularMatrizAdjunta(double[][] matriz) {
        double[][] adjunta = new double[3][3];
        int[] signo = {1, -1, 1, -1, 1, -1, 1, -1, 1}; 
        int contador = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                
                double[][] submatriz = obtenerSubmatriz(matriz, i, j);
                
                double menor = (submatriz[0][0] * submatriz[1][1]) - 
                               (submatriz[0][1] * submatriz[1][0]);
                
                double cofactor = menor * signo[contador];
                
                adjunta[j][i] = cofactor; 
                
                contador++;
            }
        }
        return adjunta;
    }
    
    public static double[][] calcularMatrizInversa(double[][] adjunta, double determinante) {
        double[][] inversa = new double[3][3];
        double invDet = 1.0 / determinante;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inversa[i][j] = adjunta[i][j] * invDet;
            }
        }
        return inversa;
    }

  
    
    public static void main(String[] args) throws IOException { 
        
        double[][] matriz = new double[3][3];

      
        llenarMatriz(matriz); 

        double determinante = (
            matriz[0][0] * matriz[1][1] * matriz[2][2] + 
            matriz[0][1] * matriz[1][2] * matriz[2][0] +
            matriz[0][2] * matriz[1][0] * matriz[2][1]  
        ) - (
            matriz[0][2] * matriz[1][1] * matriz[2][0] + 
            matriz[0][0] * matriz[1][2] * matriz[2][1] + 
            matriz[0][1] * matriz[1][0] * matriz[2][2]  
        );

        System.out.println("determinante: " + determinante);

        if (determinante == 0.0) {
            System.out.println("Esta matriz no tiene inversa .");
            System.exit(0);
        }

        double[][] adjunta = calcularMatrizAdjunta(matriz); 
        System.out.println("Matriz Adjunta");
        imprimirMatriz(adjunta);

        double[][] inversa = calcularMatrizInversa(adjunta, determinante);

        System.out.println("matriz inversa");
        imprimirMatriz(inversa);
    }
}