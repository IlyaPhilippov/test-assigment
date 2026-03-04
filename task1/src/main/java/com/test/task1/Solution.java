package com.test.task1;

import java.util.Arrays;

/*
Задача №1
    Сформировать и заполнить массив случайными числами, вывести максимальное, минимальное и среднее значение.

    Для генерации случайного числа использовать метод Math.random(), который возвращает значение в промежутке [0,1]
*/
public class Solution {

    public double[] generateArray(int size){

        if(size <= 0){
            throw new IllegalArgumentException("Size must be greater than 0!");
        }

        double[] array = new double[size];

        for(int i = 0; i < size; i++){
            array[i] = Math.random();
        }

        return array;
    }

    public double findMax(double[] array){

        checkEmpty(array);

        double max = array[0];
        for(int i = 1; i < array.length; i++){
            if(array[i] > max){
                max = array[i];
            }
        }

        return max;
    }

    public double findMin(double[] array){

        checkEmpty(array);

        double min = array[0];
        for(int i = 1; i < array.length; i++){
            if(array[i] < min){
                min = array[i];
            }
        }

        return min;
    }

    public double findAverage(double[] array){

       checkEmpty(array);

       double sum = 0;
        for (double v : array) {
            sum += v;
        }

       return sum / array.length;

    }

    private void checkEmpty(double[] array){
        if(array == null || array.length == 0){
            throw new IllegalArgumentException("Array must not be empty!");
        }
    }


    public static void main(String[] args) {
        int size = 10;
        Solution solution = new Solution();
        double[] array = solution.generateArray(size);

        System.out.println("Array: " + Arrays.toString(array));
        System.out.println("Max: " + solution.findMax(array));
        System.out.println("Min: " + solution.findMin(array));
        System.out.println("Average: " + solution.findAverage(array));
    }
}
