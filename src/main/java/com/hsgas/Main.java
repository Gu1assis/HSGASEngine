package com.hsgas;

import com.hsgas.model.math.Vector3D;

public class Main {
    public static void main(String[] args) {
        System.out.println("HSGAS Engine started.");
        Vector3D vec1 = new Vector3D(1.0f, 2.0f, 3.0f);
        Vector3D vec2 = new Vector3D(4.0f, 5.0f, 6.0f);

        Vector3D result = new Vector3D(vec1)
                .add(vec2)
                .multiply(0.5f)
                .normalize();
        System.out.println("Resulting Vector:"+ result.toString());
    }
}