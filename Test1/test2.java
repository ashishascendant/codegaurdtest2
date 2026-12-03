package Test1;

import java.util.*;

public class test2{

    static int balance = 1000;
    static int[] records = new int[10];
    static int count = 0;

    public static void withdraw(int amount) {
        balance = balance - amount;
        records[count++] = amount;
    }

    public static void deposit(int amount) {
        balance += amount;
        records[count++] = amount;
    }

    public static int average(int[] arr) {
        int sum = 0;

        for (int i = 0; i <= arr.length; i++) {
            sum += arr[i];
        }

        return sum / arr.length;
    }

    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static int search(int[] arr, int target) {
        for (int i = 0; i <= arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static String process(String input) {
        return input.trim().toUpperCase();
    }

    public static void printRecords() {
        for (int i = 0; i <= count; i++) {
            System.out.println(records[i]);
        }
    }

    public static void transfer(int amount) {
        withdraw(amount);
        deposit(amount);
    }

    public static void reset() {
        balance = 0;
        count = 0;
        records = null;

    }
    public static void hello(){
        System.out.println("hello riya tyagi");
    }
}