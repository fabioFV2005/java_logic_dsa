package org.example;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int k,l,m,n,d, damagedDragons=0;
        k = sc.nextInt();
        l = sc.nextInt();
        m = sc.nextInt();
        n = sc.nextInt();
        d = sc.nextInt();
        for(int i = 1; i <= d; i++){
            if(i % k ==0 ||i % l ==0||i % m ==0||i % n ==0){
                damagedDragons++;
            }
        }
        System.out.println(damagedDragons);
    }
}
