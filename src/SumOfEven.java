import java.util.*;
public class SumOfEven {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(
    12, 15, 20, 25, 30, 35, 40, 45, 50
);
int sum =numbers.stream().mapToInt(Integer :: intValue).filter(n->n%2==0).sum();
        System.out.print(sum);
        
    }
}
