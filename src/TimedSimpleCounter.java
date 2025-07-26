import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class TimedSimpleCounter {
     public static void main(String[] args) throws FileNotFoundException {
        ArrayList<String> words = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();
        String fname = "data/twain10.txt";
        Scanner scan = new Scanner(new File(fname));
        int maxCount = 0;
        double start = System.nanoTime();
        while (scan.hasNext()) {
            String s = scan.next().toLowerCase();
            int index = words.indexOf(s);
            if (index == -1){
                words.add(s);
                counts.add(1);
            }
            else {
                // already found, increment count
                counts.set(index, 
                           counts.get(index) + 1); 
                if (counts.get(index) > maxCount) {
                    maxCount = counts.get(index);
                }
            }
        }
        double end = System.nanoTime();
        for(int k=0; k < words.size(); k++) {
            int value = counts.get(k);
            if (value > maxCount*.3) {
                System.out.printf("%-10s %5d\n", words.get(k),value);
            }
        }
        scan.close();
        double time = (end-start)/1e9;
        System.out.printf("total time = %2.3f\n",time);
    }
}
