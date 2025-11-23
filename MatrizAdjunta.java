public class MatrizAdjunta {

    // Función para obtener el cofactor de mat[p][q]
    static void obtenerCofactor(int[][] mat, int[][] temp, int p, int q, int n) {
        int i = 0, j = 0;

        // Recorremos la matriz
        for (int fila = 0; fila < n; fila++) {
            for (int col = 0; col < n; col++) {

                // Guardamos elementos que no estén en la fila p o columna q
                if (fila != p && col != q) {
                    temp[i][j++] = mat[fila][col];

                    // Cuando la fila temporal se llena
                    if (j == n - 1) {
                        j = 0;
                        i++;
                    }
                }
            }
        }
    }

}
