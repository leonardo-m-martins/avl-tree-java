import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] valores = {60, 70, 90, 100, 85};
        Node raiz = new Node(50);
        Arrays.stream(valores).forEach(raiz::add);
        raiz.print();
    }
}