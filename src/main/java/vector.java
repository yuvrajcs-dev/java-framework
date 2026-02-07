import java.util.Vector;

public class vector {
    public static void main(String[] args){
        Vector<Integer> vector=new Vector<>(100,4);
        //to check the vector capacity
        System.out.println(vector.capacity());
        // to add element in vector
        vector.add(1);
        vector.add(2,3);
        vector.addAll("collections");
        vector.addElement(3);
        vector.addFirst(1);
        vector.addLast(3);
        //

    }
}
