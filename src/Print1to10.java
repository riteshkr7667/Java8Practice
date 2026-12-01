import java.util.stream.IntStream;

public class Print1to10 {
    public static void main(String[] args) {

        IntStream.rangeClosed(1,10).forEach(n->System.out.println(n));
    }
}
