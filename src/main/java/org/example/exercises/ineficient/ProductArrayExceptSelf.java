package org.example.exercises.ineficient;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class ProductArrayExceptSelf {
    public static void main(String[] args) throws IOException {
        Integer[] nums = {1,2,3,4};
        List<Integer> result = new LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i != j){
                    product *= nums[j];
                }
            }

            result.add(product);
        }
        System.out.println(result);
    }
}
