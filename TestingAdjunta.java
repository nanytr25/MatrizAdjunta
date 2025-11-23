import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class TestingAdjunta {

    public static void printMatrix(int[][] matrix){
        for (int[] fila : matrix){
            for (int num : fila){
                System.out.print(num + "\t");
            }
            System.out.println();
        }
    }

    // Convierte el arreglo leído de Files (lineas) en una matriz int[][]
    public static int[][] convertToMatrix(String[] lines){
        int n = Integer.parseInt(lines[0]);     // tamaño de la matriz
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++){
            String[] parts = lines[i + 1].trim().split("\\s+");
            for (int j = 0; j < n; j++){
                matrix[i][j] = Integer.parseInt(parts[j]);
            }
        }
        return matrix;
    }

    public static void saveMatrix(String fileName, int[][] matrix){
        try {
            FileWriter fw = new FileWriter("C:\\archivos\\" + fileName);
            PrintWriter pw = new PrintWriter(fw);

            pw.println(matrix.length); // tamaño

            for (int[] fila : matrix){
                for (int num : fila){
                    pw.print(num + " ");
                }
                pw.println();
            }

            fw.close();

        } catch (Exception e){
            System.out.println("Error al guardar archivo: " + e.toString());
        }
    }

    public static void main(String[] args) {

        try {
            BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Nombre del archivo de entrada: ");
            String input = bufer.readLine();

            System.out.print("Nombre del archivo donde guardar adjunta: ");
            String output = bufer.readLine();

            Files files = new Files();

            String[] lines = files.fileToStringArray(input);

            int[][] matriz = convertToMatrix(lines);

            System.out.println("\nMatriz original:");
            printMatrix(matriz);

            int n = matriz.length;
            int[][] adj = new int[n][n];

            MatrizAdjunta.adjunta(matriz, adj);

            System.out.println("\nMatriz adjunta:");
            printMatrix(adj);

            saveMatrix(output, adj);

            System.out.println("\nArchivo guardado como: " + output);

        } catch (Exception e){
            System.out.println("Error: " + e.toString());
        }
    }
}
