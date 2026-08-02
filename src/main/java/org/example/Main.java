package org.example;

import java.io.IOException;
import java.sql.Array;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        char[] chars = {'a',  'b', 'b', 'b', 'c', 'c', 'c'};
        StringBuilder builder = new StringBuilder();
        int counter = 0;
        for (int i = 0; i < chars.length - 1; i++) {
            counter++;

            if (chars[i] != chars[i + 1]) {
                builder.append(chars[i]);
                if(counter > 1){
                    builder.append(counter);

                }
                counter = 0;
            }


        }
        counter++;
        builder.append(chars[chars.length - 1]);
        if(counter > 1){
            builder.append(counter);
        }
        for (int i = 0; i < builder.length(); i++) {
            chars[i] = builder.charAt(i);
        }
        System.out.println(builder.toString());
    }
}
