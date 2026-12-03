import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class DuplicateNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(
    10, 20, 30, 20, 40, 50, 10, 60, 30
);
Set<Integer> set=new HashSet<>();
        List<Integer> list =new ArrayList<>();

        list=numbers.stream().filter(n->!set.add(n)).collect(Collectors.toList());
        System.out.println(list);

 List<Integer> duplicates=numbers.stream().distinct().filter(n->Collections.frequency(numbers,n)>1).collect(Collectors.toList());
        System.out.println(duplicates);


        

        
        
    }
}
