import java.util.*;
public class CountLetterA {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
    "Amit",
    "Rahul",
    "Anjali",
    "Sneha",
    "Arun",
    "Sriya",
    "Akash",
    "Deepak"
);

        long countA=names.stream().filter(n->n.startsWith("A")).count();
        System.out.println("Count Letter A :"+ countA);

        names.stream().filter(n->n.length()>5).forEach(n->System.out.println(n));
        names.stream().filter(n->n.startsWith("S")).forEach(n->System.out.println(n));
        String firstName=names.stream().filter(n->n.startsWith("S")).findFirst().orElse("not found"); 
        System.out.println("FirstStartWith S :"+firstName);
    }
}
