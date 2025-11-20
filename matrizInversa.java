import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class matrizInversa {
    public static BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
    public static String entrada;

    public static void llenarMatriz(int[][] m1)throws IOException{
        int n;
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1.length; j++) {
                System.out.print("escriba el dato  m1["+i+"]["+j+"] +  de la matriz: ");
                entrada = bufer.readLine();
                n = Integer.parseInt(entrada);
                m1[i][j] = n;
            }
        }
    }

    public static int[][] sacarTraspuesta(int[][] m1) {
    
    int[][] mTras = new int[3][3];

   
    for (int i = 0; i < N; i++) {     
        for (int j = 0; j < N; j++) {   
            mTras[j][i] = m1l[i][j];
        }
    }

    return mTras;
}

    public static void main(String[] args) throws IOException{
        int[][] matriz = new int[3][3];
        double determinante;
        int[][] matrizTras = new int[3][3]
        llenarMatriz(matriz);

        determinante = (
            
            matriz[0][0] * matriz[1][1] * matriz[2][2] + 
            matriz[0][1] * matriz[1][2] * matriz[2][0] +
            matriz[0][2] * matriz[1][0] * matriz[2][1]   
        ) - (
            
            matriz[0][2] * matriz[1][1] * matriz[2][0] + 
            matriz[0][0] * matriz[1][2] * matriz[2][1] + 
            matriz[0][1] * matriz[1][0] * matriz[2][2]   
        );

        System.out.println("determinante es: "+ determinante);

        if (determinante == 0) {
            System.out.println("esta matriz no tiene inversa");
            System.exit(0);
        }

        matrizTras = sacarTraspuesta(matriz)

    }
}
