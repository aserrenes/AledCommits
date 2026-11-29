package ASC29NOV26;

import java.util.Arrays;

public class MergeSort {

    /**
     * Método público principal para ordenar un arreglo.
     *
     * @param array El arreglo a ordenar.
     * @param <T>   El tipo de elementos, debe implementar Comparable.
     */
    public static <T extends Comparable<T>> void sort(T[] array) {
        if (array == null || array.length <= 1) {
            return; // Ya está ordenado
        }
        mergeSort(array, 0, array.length - 1);
    }

    /**
     * Método recursivo que divide el arreglo en mitades.
     */
    private static <T extends Comparable<T>> void mergeSort(T[] array, int left, int right) {
        if (left < right) {
            // Evita desbordamiento de enteros (overflow) para arreglos muy grandes
            int mid = left + (right - left) / 2;

            // Ordenar primera y segunda mitad
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);

            // Mezclar las mitades ordenadas
            merge(array, left, mid, right);
        }
    }

    /**
     * Mezcla dos subarreglos ordenados en uno solo.
     */
    private static <T extends Comparable<T>> void merge(T[] array, int left, int mid, int right) {
        // Creamos copias de los subarreglos izquierdo y derecho
        T[] leftArray = Arrays.copyOfRange(array, left, mid + 1);
        T[] rightArray = Arrays.copyOfRange(array, mid + 1, right + 1);

        int i = 0; // Índice para leftArray
        int j = 0; // Índice para rightArray
        int k = left; // Índice para el arreglo original

        // Comparar elementos y colocar el menor en el arreglo original
        while (i < leftArray.length && j < rightArray.length) {
            if (leftArray[i].compareTo(rightArray[j]) <= 0) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }
        }

        // Copiar los elementos restantes de leftArray, si los hay
        while (i < leftArray.length) {
            array[k++] = leftArray[i++];
        }

        // Copiar los elementos restantes de rightArray, si los hay
        while (j < rightArray.length) {
            array[k++] = rightArray[j++];
        }
    }

    // Ejemplo de uso
    public static void main(String[] args) {
        Integer[] numeros = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original: " + Arrays.toString(numeros));

        MergeSort.sort(numeros);
        System.out.println("Ordenado: " + Arrays.toString(numeros));

        String[] palabras = {"Zorro", "Manzana", "Árbol", "Casa"};
        MergeSort.sort(palabras);
        System.out.println("Palabras ordenadas: " + Arrays.toString(palabras));
    }
}
