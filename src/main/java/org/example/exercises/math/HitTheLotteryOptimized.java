package org.example.exercises.math;

import java.util.Scanner;

public class HitTheLotteryOptimized {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();
        int cant = 0;

        cant += value / 100;
        value %= 100;

        cant += value / 20;
        value %= 20;

        cant += value / 10;
        value %= 10;

        cant += value / 5;
        value %= 5;

        cant += value;

        System.out.println(cant);
    }
}
