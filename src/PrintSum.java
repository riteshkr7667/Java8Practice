import java.util.*;
public class PrintSum {
    public static void main(String[] args) {
               List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45, 50);

      int sum=  numbers.stream().mapToInt(Integer :: intValue).sum();
        System.out.println(sum);
        
    }
}
