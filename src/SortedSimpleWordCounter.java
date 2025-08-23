import java.util.*;
import java.io.*;

public class SortedSimpleWordCounter {

    public static void sort(ArrayList<String> words, ArrayList<Integer> counts){
        Integer[] index = new Integer[words.size()];
        for(int k=0; k < index.length; k++){
            index[k] = k;
        }
        Arrays.sort(index, (a,b)->Integer.compare(counts.get(b),counts.get(a)));
        String[] scopy = new String[words.size()];
        int[] icopy = new int[counts.size()];
        for(int k=0; k < words.size(); k++){
            scopy[k] = words.get(index[k]);
            icopy[k] = counts.get(index[k]);
        }
        for(int k=0; k < words.size(); k++){
            words.set(k,scopy[k]);
            counts.set(k,icopy[k]);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<String> words = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();
        String fname = "data/twain.txt";
        Scanner scan = new Scanner(new File(fname));
        int maxCount = 0;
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
        /** 
        for(int k=0; k < words.size(); k++) {
            int value = counts.get(k);
            if (value > maxCount*.3) {
                System.out.printf("%-10s %5d\n", words.get(k),value);
            }
        }
            **/

        for(int k=0; k < 10; k++){
            System.out.printf("%s\t%d\n",words.get(k),counts.get(k));
        }
        sort(words,counts);
        System.out.println("------");
         for(int k=0; k < 10; k++){
            System.out.printf("%s\t%d\n",words.get(k),counts.get(k));
        }
        scan.close();
    }
}
