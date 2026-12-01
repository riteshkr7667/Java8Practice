import java.util.*;
public class MaxNumber {
    public static void main(String[] args) {
List<Integer> numbers = Arrays.asList(
    12, 45, 7, 89, 23, 56, 91, 34, 67
);
        int max=numbers.stream().mapToInt(Integer :: intValue).max().orElse(0);
        int min=numbers.stream().mapToInt(Integer :: intValue).min().orElse(0);

        System.out.println(max);
        System.out.println(min);
    }
}
