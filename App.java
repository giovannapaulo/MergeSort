public class App {
    public static void main(String[] args) {

        int[] vetor = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Vetor original:");
        MergeSort.imprimeVetor(vetor);

        MergeSort.mergeSort(vetor, 0, vetor.length - 1);

        System.out.println("\nVetor ordenado:");
        MergeSort.imprimeVetor(vetor);

        System.out.println("\nTotal de comparações realizadas: " + MergeSort.getComparacoes());
    }
}
