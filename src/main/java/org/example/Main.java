package org.example;

import java.io.IOException;
import java.sql.Array;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        Integer[] nums = {-1,1,0,-3,3};
        List<Integer> result = new LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if(i != j)
                    product *= nums[j];
            }
            result.add(product);
        }
        System.out.println(result);
    }
}
