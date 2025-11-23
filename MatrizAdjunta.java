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
    // Determinante recursivo
    static int determinante(int[][] mat, int n) {
        int det = 0;

        // Caso base
        if (n == 1)
            return mat[0][0];

        int[][] temp = new int[n - 1][n - 1];
        int signo = 1;

        // Expandimos por la primera fila
        for (int f = 0; f < n; f++) {
            obtenerCofactor(mat, temp, 0, f, n);
            det += signo * mat[0][f] * determinante(temp, n - 1);
            signo = -signo; // alternar signo
        }

        return det;
    }

    static void adjunta(int[][] mat, int[][] adj) {
        int n = mat.length;

        // Caso especial
        if (n == 1) {
            adj[0][0] = 1;
            return;
        }

        int signo;
        int[][] temp = new int[n - 1][n - 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                obtenerCofactor(mat, temp, i, j, n);

                // signo = (-1)^(i+j)
                signo = ((i + j) % 2 == 0) ? 1 : -1;

                // adjunta es la transpuesta de la matriz de cofactores
                adj[j][i] = signo * determinante(temp, n - 1);
            }
        }
    }

    static void imprimir(int[][] mat) {
        for (int[] fila : mat) {
            for (int valor : fila)
                System.out.print(valor + " ");
            System.out.println();
        }
    }
}
