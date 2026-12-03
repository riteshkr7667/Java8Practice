import java.util.*;
public class Squares {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(
    2, 3, 4, 5, 6, 7, 8
);
      numbers.stream().map(n->n*n).forEach(n-> System.out.println(n));  
        
    }
}
