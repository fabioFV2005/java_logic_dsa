package org.example.strings;

import java.io.IOException;
import java.util.Scanner;

public class AntonAndPolyhedrons {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        String polyhedron;
        int n = sc.nextInt();
        int faces=0;
        for (int i = 0; i < n; i++) {
            polyhedron = sc.next();
            if(polyhedron.equals("Tetrahedron")) faces+=4;
            if(polyhedron.equals("Cube")) faces+=6;
            if(polyhedron.equals("Octahedron")) faces+=8;
            if(polyhedron.equals("Dodecahedron")) faces+=12;
            if(polyhedron.equals("Icosahedron")) faces+=20;
        }
        System.out.println(faces);
        sc.close();


    }
}
