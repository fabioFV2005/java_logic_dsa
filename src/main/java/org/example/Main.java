package org.example;
import java.io.IOException;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n;
        Set<Integer> uniqueLevels = new HashSet<>();

        n = sc.nextInt();
        int p = sc.nextInt();
        for(int i = 0 ; i < p; i++){
            uniqueLevels.add(sc.nextInt());
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++){
            uniqueLevels.add(sc.nextInt());
        }

        System.out.println(
                uniqueLevels.size() == n
                        ? "I become the guy."
                        : "Oh, my keyboard!"
        );
        sc.close();

    }
}
