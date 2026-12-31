package org.example.exercises.sets;

import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class AntonAndLetters {
    public static boolean IsChar(char c){
        return c == '{' || c == ',' || c == '}' || c == ' ';
    }
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        Set<Character> UniqueChars = new HashSet<>();
        for(char c : text.toCharArray()){
            if(!IsChar(c)){
                UniqueChars.add(c);
            }
        }
        System.out.println(UniqueChars.size());
    }
}
