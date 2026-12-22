public class MezcladorOrdenado {
    private int comparaciones = 0;

    public void reiniciarContador() {
        comparaciones = 0;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    // TODO 2: Implementar la fusion ordenada merge(arr, izq, medio, der) usando
    // subarreglos auxiliares, punteros i, j, k, condicion <= para estabilidad
    // e incrementando comparaciones en cada comparacion entre mitades.
    public void merge(int[] arr, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        int[] izqArr = new int[n1];
        int[] derArr = new int[n2];

        for (int a = 0; a < n1; a++) {
            izqArr[a] = arr[izq + a];
        }
        for (int b = 0; b < n2; b++) {
            derArr[b] = arr[medio + 1 + b];
        }

        int i = 0;
        int j = 0;
        int k = izq;

        while (i < n1 && j < n2) {
            comparaciones++;
            if (izqArr[i] <= derArr[j]) {
                arr[k] = izqArr[i];
                i++;
            } else {
                arr[k] = derArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = izqArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = derArr[j];
            j++;
            k++;
        }
    }
}

