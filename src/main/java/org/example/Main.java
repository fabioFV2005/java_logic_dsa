package org.example;
import java.io.IOException;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String pangram = sc.next().toLowerCase();
        Set<Character> chars = new HashSet<>();

        for (char c : pangram.toCharArray()) {
            chars.add(c);
        }

        System.out.println(chars.size() == 26 ? "YES" : "NO");
        sc.close();
    }
}
