import java.util.*;
public class SortName {
    public static void main(String[] args) {
      List<String> names = Arrays.asList(
    "Rohit",
    "Amit",
    "Sneha",
    "Priya",
    "Rahul",
    "Kiran",
    "Deepak",
    "Anjali"
);

        names.stream().sorted((a,b)->a.compareTo(b)).forEach(System.out:: println);
    }
}
