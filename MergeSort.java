public class MergeSort {

    private static int comparacoes = 0;

    public static int getComparacoes() {
        return comparacoes;
    }

    public static void mergeSort(int[] array, int inicio, int fim) {
        if (inicio < fim) {

            int meio = (inicio + fim) / 2;

            mergeSort(array, inicio, meio);
            mergeSort(array, meio + 1, fim);

            merge(array, inicio, meio, fim);
        }
    }

    private static void merge(int[] array, int inicio, int meio, int fim) {

        int tamanhoEsq = meio - inicio + 1;
        int tamanhoDir = fim - meio;

        int[] esquerda = new int[tamanhoEsq];
        int[] direita = new int[tamanhoDir];

        for (int i = 0; i < tamanhoEsq; i++)
            esquerda[i] = array[inicio + i];

        for (int j = 0; j < tamanhoDir; j++)
            direita[j] = array[meio + 1 + j];

        int i = 0, j = 0;
        int k = inicio;

        while (i < tamanhoEsq && j < tamanhoDir) {
            comparacoes++;
            if (esquerda[i] <= direita[j]) {
                array[k] = esquerda[i];
                i++;
            } else {
                array[k] = direita[j];
                j++;
            }
            k++;
        }

        while (i < tamanhoEsq) {
            array[k] = esquerda[i];
            i++;
            k++;
        }

        while (j < tamanhoDir) {
            array[k] = direita[j];
            j++;
            k++;
        }
    }

    public static void imprimeVetor(int[] array) {
        for (int num : array)
            System.out.print(num + " ");
        System.out.println();
    }
}
