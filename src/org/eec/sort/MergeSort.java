package org.eec.sort;

public class MergeSort {

    public static void mergeSort(String[] arr, int left, int right){
        if(arr == null || arr.length <= 1){
            return;
        }
        int middle = left + (right - left) / 2;
        // El array o 'sub-arr' que se está procesando CONTIENE por lo menos 2 Elementos
        // por lo que es POSIBLE 'partirlo a la MITAD' --> para Generar un <- LEFT-Subarray
        // y un -> RIGHT-Subarray con al menos 1 elemento cada uno.
        if(left < right){
            // recursive call 1: Delimit the LEFT-Subarray (Phase 1: 'Divide')
            mergeSort(arr, left, middle);
            // recursive call 2: Delimit the RIGHT-Subarray (Phase 1: 'Divide')
            mergeSort(arr, middle + 1, right);
            // finalmente : al llegar a la Delimitación de un -> RIGHT-Subarray de tamaño (1) : (Caso-Base)
            // COMENZAR con la 2a Fase: 'Conquer' con el <merge> REAL:
            merge(arr, left, middle, right);
        }
    } //--fin: mergeSort()

    private static void merge(String[] arr, int left, int middle, int right){
        int n1 = middle - left + 1;
        int n2 = right - middle;

        String[] leftArr = new String[n1];
        String[] rightArr = new String[n2];

        int i = 0, j = 0;
        int k = left;

        // Copiar valores del 'arr'-Original hacia los Sub-arrays LEFT y RIGHT
        for(int temp = 0; temp < n1; temp++){
            leftArr[temp] = arr[left + temp];
        }

        for(int temp = 0; temp < n2; temp++){
            rightArr[temp] = arr[middle + 1 + temp];
        }

        // WHILE-Principal: Tomar el menor valor posible de LEFT-subarr vs RIGHT-subarr
        // e ir escribiendo hacia el 'merged-arr' (A.K.A: 'Original-arr')
        // AL FINAL del WHILE-Principal se Garantiza que 1 de los 2 Sub-arrays SE HA AGOTADO (todos
        // sus elementos han sido procesados)
        while(i < n1 && j < n2){
            if(leftArr[i].length() <= rightArr[j].length()){
                arr[k] = leftArr[i];
                i++;
            }else{
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // DESPUÉS del WHILE-Principal: Agregar 2 While adicionales para Garantizar el
        // Procesamiento de los Elementos Remanentes en el OTRO Sub-arr (que NO fue Agotado
        // durante el WHILE-Principal)
        while(i < n1){
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while(j < n2){
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    } //--fin: merge()

}
