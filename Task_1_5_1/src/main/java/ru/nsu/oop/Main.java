package ru.nsu.oop;

import ru.nsu.oop.markdown.text.Text;

public class Main {
    public static void main(String[] args) {
        Text a = new Text("team spirit");
        Text b = new Text("team spirit");
        Text c = new Text("furia");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        System.out.println("\n");

        System.out.println(a == b);
        System.out.println(a == c);

        System.out.println("\n");

        System.out.println(a.equals(b));
        System.out.println(a.equals(c));

        System.out.println("\n");

        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(a.hashCode() == c.hashCode());
    }
}