public class MergeSortEstableObjetos {

    // TODO 4: Implementar MergeSort estable sobre Pedido[] ordenando por prioridad ascendente.
    // Mantener el orden relativo en empates usando <= al comparar getPrioridad().
    public void ordenarPorPrioridad(Pedido[] pedidos, int izq, int der) {
        if (pedidos == null || izq >= der) {
            return;
        }

        int medio = izq + (der - izq) / 2;

        ordenarPorPrioridad(pedidos, izq, medio);
        ordenarPorPrioridad(pedidos, medio + 1, der);
        mergePedidos(pedidos, izq, medio, der);
    }

    private void mergePedidos(Pedido[] pedidos, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        Pedido[] izqArr = new Pedido[n1];
        Pedido[] derArr = new Pedido[n2];

        for (int a = 0; a < n1; a++) {
            izqArr[a] = pedidos[izq + a];
        }
        for (int b = 0; b < n2; b++) {
            derArr[b] = pedidos[medio + 1 + b];
        }

        int i = 0;
        int j = 0;
        int k = izq;

        while (i < n1 && j < n2) {
            if (izqArr[i].getPrioridad() <= derArr[j].getPrioridad()) {
                pedidos[k] = izqArr[i];
                i++;
            } else {
                pedidos[k] = derArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            pedidos[k] = izqArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            pedidos[k] = derArr[j];
            j++;
            k++;
        }
    }
}
