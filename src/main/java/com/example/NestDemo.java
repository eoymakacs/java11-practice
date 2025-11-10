package main.java.com.example;

/**
 * JEP 181 (Nest-Based Access Control) allows nested classes to access each other’s private members without 
 * compiler-generated bridge methods. This feature is mostly under-the-hood, but you can demonstrate it by 
 * showing that a nested class can access private fields of the outer class and vice versa.
 * 
 * Explanation:
 * NestDemo is the outer class. Inner is the nested class. Both classes have private fields.
 * 
 * In Java 11, due to Nest-Based Access Control:
 *      - Inner can access outerSecret (Outer’s private field) without needing synthetic methods.
 *      - Outer can access innerSecret (Inner’s private field) directly.
 * 
 * Key point: 
 * Before Java 11, the compiler would generate synthetic methods to allow this access. 
 * Java 11 allows “nestmates” to access private members directly in the JVM.
 * 
 */
// File: NestDemo.java
public class NestDemo {

    private String outerSecret = "Top Secret from Outer";

    public class Inner {
        private String innerSecret = "Top Secret from Inner";

        public void revealSecrets() {
            // Inner class accessing Outer class's private field
            System.out.println("Inner sees outer: " + outerSecret);

            // Inner class accessing its own private field
            System.out.println("Inner sees itself: " + innerSecret);
        }
    }

    public void outerAccessInner() {
        Inner inner = new Inner();
        // Outer class accessing Inner class's private field
        System.out.println("Outer sees inner: " + inner.innerSecret);
    }

    public static void main(String[] args) {
        NestDemo outer = new NestDemo();

        // Accessing outer and inner secrets
        outer.outerAccessInner();

        NestDemo.Inner inner = outer.new Inner();
        inner.revealSecrets();
    }
}
