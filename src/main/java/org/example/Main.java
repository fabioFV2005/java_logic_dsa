package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> values = new ArrayList<>();
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        int n = sc.nextInt();
        int pos_max = 0;
        int pos_min = 0;
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            values.add(value);
            if (value > max) {
                max = value;
                pos_max = i;
            }
            if (value <= min) {
                min = value;
                pos_min = i;
            }
        }

        int total = (n - 1 - pos_min) + pos_max;
        if (pos_max > pos_min) {
            total--;
        }
//        System.out.println(pos_max + " " + pos_min);
        System.out.println(total);
    }
}
