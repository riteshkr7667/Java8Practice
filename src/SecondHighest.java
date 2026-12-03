import java.util.*;
public class SecondHighest {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
    10, 50, 20, 80, 40, 90, 70
);
        int secondhigh=numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);

        System.out.println(secondhigh);
    }
}
