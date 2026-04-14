import java.util.*;
import java.util.stream.*;

public class UseCase13TrainConsistMgmt {

    static class Bogie {
        String type;
        int capacity;

        Bogie(String type, int capacity) {
            this.type = type;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println(" UC13 - Performance Comparison (Loops vs Streams) ");
        System.out.println("==============================================");

        List<Bogie> bogies = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            bogies.add(new Bogie("Passenger", i % 100));
        }

        long startLoop = System.nanoTime();

        int totalLoop = 0;
        for (Bogie b : bogies) {
            totalLoop += b.capacity;
        }

        long endLoop = System.nanoTime();

        long startStream = System.nanoTime();

        int totalStream = bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        long endStream = System.nanoTime();

        System.out.println("Total (Loop): " + totalLoop);
        System.out.println("Loop Time (ns): " + (endLoop - startLoop));

        System.out.println("Total (Stream): " + totalStream);
        System.out.println("Stream Time (ns): " + (endStream - startStream));

        System.out.println("UC13 performance comparison completed...");
    }
}