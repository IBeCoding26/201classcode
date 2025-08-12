import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class UniqueSort {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<String> words = new ArrayList<>();
        String fname = "data/kjv10.txt";
        Scanner scan = new Scanner(new File(fname));
        while (scan.hasNext()) {
            String s = scan.next().toLowerCase();
            words.add(s);
        }
        Collections.sort(words);
        int unique = 1;
        for(int k=1; k < words.size(); k++){
            if (! words.get(k).equals(words.get(k-1))) {
                unique += 1;
            }
        }

        System.out.printf("read %d words, %d are different\n",words.size(),unique);
        scan.close();
    }
}
