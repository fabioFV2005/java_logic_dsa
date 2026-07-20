package org.example;

import java.io.IOException;
import java.sql.Array;
import java.util.*;

public class Main {

    private static boolean isSubSequence(int value1, int value2, int value3){
        return value1 < value2 && value2 < value3;
    }
    public static void main(String[] args) throws IOException {
        int[] nums = {2,1,5,0,4,6};
        boolean control;
        for (int i = 0; i < nums.length; i++){
            if( i+2 < nums.length) {
                if (isSubSequence(nums[i], nums[i + 1], nums[i + 2])) {
                    System.out.println("true");
                }
            }
        }
    }
}
