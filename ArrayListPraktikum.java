package com.Tugas9;

import java.util.ArrayList;

public class ArrayListPraktikum {
    public static void main(String[] args){

        ArrayList arr = new ArrayList();
        arr.add("Emily");
        arr.add("Bob");
        arr.add("Cindy");
        arr.add(20);
        arr.add(null);
        arr.set(2, "Melisa");
        Object removeValue = arr.remove(2);
        System.out.println("Value yang dihapus: " + removeValue);
        System.out.println(arr);

        ArrayList arr1 = new ArrayList();
        arr1.add("Emily");
        arr1.add("Bob");
        arr1.add("Cindy");
        System.out.println(arr1);
        
        System.out.println("Elemen yang terambil: " + arr1.get(0));
        // for(int i = 0; i < arr1.size(); i++){
        //     System.out.print(arr1.get(i) + " ");
        // }

        arr.addAll(arr1);
        // System.out.println(arr);

        ArrayList<Integer> nilaiMahasiswa = new ArrayList();
        nilaiMahasiswa.add(80);
        nilaiMahasiswa.add(90);
        nilaiMahasiswa.add(75);
        nilaiMahasiswa.add(98);
        System.out.println(nilaiMahasiswa);
        nilaiMahasiswa.sort(null);
        System.out.println("Setelah diurutkan: " + nilaiMahasiswa);

    }
}
