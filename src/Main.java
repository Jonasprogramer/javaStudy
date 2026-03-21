import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> num = new ArrayList<>();

        num.add(4);
        num.add(1);
        num.add(2);
        num.add(1);
        num.add(2);

        int frequency = 0;
        int achei = 0;

        for (int i = 0; i < num.size(); i++){
            frequency = Collections.frequency(num, num.get(i));
            if (frequency == 1) {
               achei =  num.get(i);
            } else {
               continue;
            }
        }

        System.out.println(achei);

    }
}