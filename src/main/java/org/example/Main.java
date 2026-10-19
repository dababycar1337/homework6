package org.example;

public class Main {
    public static void main(String[] args) {
        final String[] names = {"Alice", "Bob", "Charlie"};
        final int index = ArrayUtils.findFirst(names, "Bob");
        System.out.println(index);

        System.out.println(ArrayUtils.findFirst(null, "Bob"));
        System.out.println(ArrayUtils.findFirst(names, null));
        System.out.println(ArrayUtils.findFirst(new String[]{null, "A"}, null));
    }
}