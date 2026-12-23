public class MergeSortEnteros {
    private final MezcladorOrdenado mezclador;

    public MergeSortEnteros(MezcladorOrdenado mezclador) {
        this.mezclador = mezclador;
    }

    // TODO 3: Implementar el caso base (izq >= der), calcular medio seguro,
    // invocar recursivamente sobre [izq..medio] y [medio+1..der],
    // y fusionar ambos rangos con mezclador.merge(arr, izq, medio, der).
    public void mergeSort(int[] arr, int izq, int der) {
        if (izq >= der) {
            return;
        }

        int medio = izq + (der - izq) / 2;

        mergeSort(arr, izq, medio);
        mergeSort(arr, medio + 1, der);
        mezclador.merge(arr, izq, medio, der);
    }
}

