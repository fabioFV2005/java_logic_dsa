package org.example.exercises.sets;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.*;

public class Pangram {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       String pangram = sc.next().toLowerCase();
       Set<Character> chars = new HashSet<>();

       for(char c: pangram.toCharArray()) {
           chars.add(c);
       }
       System.out.println(chars.size() == 26 ? "YES" : "NO");
       sc.close();
   }
}
