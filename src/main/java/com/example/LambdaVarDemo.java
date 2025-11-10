package main.java.com.example;

/* JEP 323 introduced the ability to use var in lambda parameters in Java 11. 
This is especially useful when you want to apply annotations to parameters or 
maintain consistent syntax with local variable type inference. 

Key points:
    - (var name) -> ... lets the compiler infer the type of the parameter.
    - You can combine var with annotations like @Nonnull, which was not possible before Java 11.
    - Works with single or multiple lambda parameters.
    - Improves readability and keeps type inference consistent with var used in local variables.

*/

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public class LambdaVarDemo {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // --- Using var in lambda parameters ---
        names.forEach((var name) -> System.out.println("Hello, " + name));

        // --- Using var with annotations ---
        names.forEach((var name) -> System.out.println("Hi, " + name));

        // --- Lambda with multiple parameters ---
        BiFunction<Integer, Integer, Integer> sum = (var a, var b) -> a + b;
        System.out.println("Sum: " + sum.apply(5, 7));

        // --- Lambda with multiple parameters + annotation ---
        BiFunction<Integer, Integer, Integer> multiply =
                (var x, var y) -> x * y;
        System.out.println("Multiply: " + multiply.apply(3, 4));
    }
}
