package com.csen160;

import java.io.IOException;

public class Example {
    public static void main(String[] args) {
        try {
            int[] hugeArray = new int[Integer.MAX_VALUE];
        } catch (OutOfMemoryError e) {
            System.out.println("Memory exhausted! OutOfMemoryError caught.");
            System.gc();
        }
    }

    public void ThisExampleMethod() throws IOException {
        System.out.println("This is an example method.");
        if (null == null) {
            throw new IOException("This is an example method.");
        }
    }
}
