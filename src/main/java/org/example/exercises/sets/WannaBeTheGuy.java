package org.example.exercises.sets;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class WannaBeTheGuy {
    public static void main(String[] args){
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
