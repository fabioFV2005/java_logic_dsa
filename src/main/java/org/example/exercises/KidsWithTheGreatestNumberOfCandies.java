package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KidsWithTheGreatestNumberOfCandies {
    public static void main(String[] args) throws IOException {
        int[] candies = {12,1,12};
        List<Boolean> res = new ArrayList<>();
        int max = Arrays.stream(candies).max().getAsInt(), extraCandies = 10;
        for (int i = 0; i < candies.length ; i++) {
            if (candies[i] + extraCandies >= max )
                res.add(true);
            else
                res.add(false);
        }
        System.out.println(res);

    }
}

