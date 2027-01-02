package org.example.exercises.math;

import java.io.IOException;
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        boolean control;
        int testCases = sc.nextInt();
        for (int i = 0; i < testCases; i++) {
            control = false;
            a = sc.nextInt();
            b = sc.nextInt();
            c = sc.nextInt();
            if(a == b + c) control = true;
            if(b == a + c) control = true;
            if(c == b + a) control = true;
            System.out.println(control ? "YES":"NO");
        }
        sc.close();
    }
}
