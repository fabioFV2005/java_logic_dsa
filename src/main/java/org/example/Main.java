package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Main {


    private static boolean isVowel(char c){
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i'
                || c == 'o' || c == 'u';
    }

    public static void main(String[] args) throws IOException {
        String s = "leetcode";
        char aux = ' ';
        char[] chars = s.toCharArray();

        int left = 0, right = s.length() - 1;
        while(left < right){
            if(!isVowel(chars[left])){
                left++;
                continue;
            }else if(!isVowel(chars[right])){
                right--;
                continue;
            }
            aux = chars[left];
            chars[left] = chars[right];
            chars[right] = aux;
            left++;
            right--;

        }
    System.out.println(Arrays.toString(chars));

    }
}
