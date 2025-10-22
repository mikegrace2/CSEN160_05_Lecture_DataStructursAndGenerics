package com.csen160.D2_Legacy;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.*;

public class LegacyCollections {
    public static void vectorDemo() {
        // Using Vector, which is considered obsolete in favor of ArrayList
        java.util.Vector<Integer> vector1 = new java.util.Vector<>();
        vector1.add(1);
        vector1.add(2);
        vector1.add(3);
        System.out.println("Vector contents: " + vector1);

        // Example usage of obsolete collections
        java.util.Vector<String> vector2 = new java.util.Vector<>();
        vector2.add("Hello");
        vector2.add("World");

        System.out.println("Vector contents: " + vector2);
    }

    public static void hashtableDemo() {
        // Using Hashtable, which is considered obsolete in favor of HashMap
        java.util.Hashtable<String, Integer> hashtable = new java.util.Hashtable<>();
        hashtable.put("One", 1);
        hashtable.put("Two", 2);
        System.out.println("Hashtable contents: " + hashtable);

        System.out.println("Hashtable contents: " + hashtable);
    }

    public static void stackDemo() {
        // Using Stack, which is considered obsolete in favor of Deque
        java.util.Stack<Double> stack = new java.util.Stack<>();
        stack.push(1.1);
        stack.push(2.2);
        System.out.println("Stack contents: " + stack);
        System.out.println("Stack contents: " + stack);
    }

    public static void dictionaryDemo() {
        // Hashtable implements Dictionary (legacy API)
        Dictionary<String, Integer> dict = new Hashtable<>();
        dict.put("One", 1);
        dict.put("Two", 2);
        dict.put("Three", 3);

        System.out.println("Size: " + dict.size());
        System.out.println("Value for 'Two': " + dict.get("Two"));

        // Iterate keys using Enumeration (legacy)
        System.out.println("Entries (via Enumeration):");
        Enumeration<String> keys = dict.keys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            System.out.println(" - " + key + " => " + dict.get(key));
        }

        // Remove an entry
        dict.remove("Two");
        System.out.println("After remove('Two'), contains 'Two': " + (dict.get("Two") != null));

        // Note: prefer java.util.Map / HashMap for new code.
    }

    public static void propertiesDemo() {
        // Demonstrate java.util.Properties: set, get, list, store and load
        Properties props = new Properties();
        props.setProperty("app.name", "LegacyDemo");
        props.setProperty("app.version", "1.0");
        props.setProperty("max.connections", "10");

        System.out.println("app.name: " + props.getProperty("app.name"));

        System.out.println("Properties (list):");
        props.list(System.out);

        // Store properties to a byte array (avoids file I/O for example)
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            props.store(baos, "Example properties");
            String stored = baos.toString("UTF-8");
            System.out.println("Stored properties content:\n" + stored);

            // Load properties back from the bytes into a new Properties instance
            Properties loaded = new Properties();
            try (ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray())) {
                loaded.load(bais);
            }
            System.out.println("Loaded prop app.version: " + loaded.getProperty("app.version"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void bitSetDemo() {
        BitSet bs = new BitSet();
        // set individual bits and a range
        bs.set(0);
        bs.set(2);
        bs.set(5, 10); // sets bits 5..9

        System.out.println("Initial BitSet: " + bs);
        System.out.println("get(2): " + bs.get(2));
        System.out.println("nextSetBit(3): " + bs.nextSetBit(3));
        System.out.println("cardinality(): " + bs.cardinality());

        BitSet other = new BitSet();
        other.set(2);
        other.set(8);
        System.out.println("Other BitSet: " + other);

        // intersection (and)
        BitSet intersection = (BitSet) bs.clone();
        intersection.and(other);
        System.out.println("Intersection: " + intersection);

        // union (or)
        BitSet union = (BitSet) bs.clone();
        union.or(other);
        System.out.println("Union: " + union);

        // clear and flip
        bs.clear(2);
        System.out.println("After clear(2): " + bs);
        bs.flip(1, 6);
        System.out.println("After flip(1,6): " + bs);
    }

    public static void main(String[] args) {
        LegacyCollections.vectorDemo();
        LegacyCollections.hashtableDemo();
        LegacyCollections.stackDemo();
        LegacyCollections.dictionaryDemo();
        LegacyCollections.propertiesDemo();
        LegacyCollections.bitSetDemo();
    }
}