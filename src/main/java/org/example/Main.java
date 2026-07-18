package org.example;

import java.io.IOException;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Main {
    private static boolean isWhiteSpace(char c) {
        return c == ' ';
    }

    public static void main(String[] args) throws IOException {
        String s = "The sky is blue", aux = "";

        int left = 0, right = s.length() - 1;
        StringBuilder sb = new StringBuilder("");
        StringBuilder newString = new StringBuilder("");

        while (right >= 0) {

            if (isWhiteSpace(s.charAt(right))) {
                newString.append(sb);
                newString.append(" ");

                left -=sb.length();

                sb.setLength(0);
                right--;
                continue;
            }else{
                sb.insert(0, s.charAt(right));
                left++;

            }
            right--;

        }
        if (sb.length() > 0) {
            newString.append(sb);
        }
        System.out.print(newString);
    }
}
