import java.util.*;
import java.io.*;

public class StaticUniqueWords {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(new File("data/twain5.txt"));
        ArrayList<String> list = new ArrayList<>();
        double start = System.nanoTime();
        int count = 0;
        while (s.hasNext()) {
            String word = s.next().toLowerCase();
            count += 1;
            if (! list.contains(word)) {
                list.add(word);
            }         
        }
        double end = System.nanoTime();
        double time = (end-start)/1e9;
        System.out.printf("unique #: %d\n",list.size());
        System.out.printf("total # %d\n",count);
        System.out.printf("time: %2.3g\n", time);
        s.close();
    }
}