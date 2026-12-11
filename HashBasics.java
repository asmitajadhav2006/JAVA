
import java.util.HashSet;
import java.util.Arrays;

public class HashBasics {

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);

        System.out.println("HashSet: " + set);

        // Convert HashSet into Object Array
        Object[] arr = set.toArray();

        // Correct way to print Object Array
        System.out.println("Object Array: "
                + java.util.Arrays.toString(arr));

        // Convert HashSet into Integer Array
        Integer[] arr2 = set.toArray(new Integer[0]);

        // Correct way to print Integer Array
        System.out.println("Integer Array: "
                + java.util.Arrays.toString(arr2));

    }
}
