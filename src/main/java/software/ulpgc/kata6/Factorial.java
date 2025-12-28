package software.ulpgc.kata6;

import java.util.stream.IntStream;

public record Factorial(int number, int result) {
    public static Factorial of(Integer n) {
        return new Factorial(n, calculate(n));
    }

    private static int calculate(int n) {
        return IntStream.range(2, n+1)
                .reduce(1, (a,b) ->a*b);
    }
}
