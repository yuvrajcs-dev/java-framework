import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


class Comperator {

    static int compare(Integer o1, Integer o2) {
        return o2 - o1; // descending order
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(3);

        Collections.sort(list, Comperator::compare);

        System.out.println(list); // [3, 2, 1]
    }
}

