package org.eec.main;

import org.eec.sort.MergeSort;

import java.util.Arrays;

public class Main {

    public static void main(String[] args){
        System.out.println("##--Test de MergeSort By String.length()--##");
        String[] fruits = {"apple", "banana", "kiwi", "grapefruit", "pear", "orange"};

        System.out.println("Original arr: " + Arrays.toString(fruits));
        MergeSort.mergeSort(fruits, 0, fruits.length - 1);
        System.out.println("-->> AFTER String.length() ASC-Order:: ");
        System.out.println("ASC-Sorted Arr: " + Arrays.toString(fruits));
    }

}
