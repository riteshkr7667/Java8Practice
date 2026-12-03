import java.util.*;
public class NameUpperCase {
    public static void main(String[] args) {
List<String> names = Arrays.asList(
    "rahul",
    "amit",
    "sneha",
    "priya",
    "deepak"
);    
    names.stream().map(String :: toUpperCase).forEach(n->System.out.println(n));
    }
}
