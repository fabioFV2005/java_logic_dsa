package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int value, cant=0;
        value = sc.nextInt();
        while (true){
            if( value >= 100  ){
                cant++;
                value -= 100;
            }else if (value >= 20){
                cant++;
                value -= 20;
            }else if(value >= 10){
                cant++;
                value -= 10;
            }else if(value >= 5){
                cant++;
                value -= 5;
            }else{
                cant += value;
                break;
            }
        }
        System.out.println(cant);


    }
}
