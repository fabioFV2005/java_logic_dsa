package org.example.exercises.arrays;

import java.io.IOException;
import java.util.Arrays;

public class ProductArrayExceptSelf {
    public static void main(String[] args) throws IOException {
        Integer[] nums = {1, 2, 3, 4};
        int N = nums.length;
        int[] leftProducts = new int[N];
        leftProducts[0] = 1;
        int[] rightProducts = new int[N];
        rightProducts[N - 1] = 1;
        int[]result = new int[N];
        for (int i = 1; i < N; i++) {
            leftProducts[i] = nums[i - 1] * leftProducts[i - 1];
            rightProducts[N - i - 1] = nums[N - i] * rightProducts[N - i];
        }
        for(int i = 0; i < N; i++){
            result[i] = leftProducts[i] * rightProducts[i];
        }
        System.out.println(Arrays.toString(result));
    }
}
