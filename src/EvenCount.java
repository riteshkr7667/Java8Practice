import java.util.*;
public class EvenCount {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(
    10, 15, 20, 25, 30, 35, 40, 45, 50
);
 long count=numbers.stream().mapToInt(Integer :: intValue).filter(n->n%2==0).count();
        System.out.print(count);
    }
}
