package org.example;

import java.io.IOException;
import java.sql.Array;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        int[] numbers = {1, 2, 3, 4, 5};
        int m1 = Integer.MAX_VALUE, m2 = Integer.MAX_VALUE;
        for (int n : numbers) {
            if (n <= m1)
                m1 = n;
            else if (n <= m2)
                m2 = n;
            else System.out.println("TRUE");
        }

    }
}
