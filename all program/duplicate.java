import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class duplicate {
    public static void main(String[] args) {
        int[] arr = {4,5,7,3,4,7,};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();
        for (int num: arr){
            if (!seen.add(num)){
                duplicate.add(num);

            }
        }
        System.out.println("duplicate: "duplicate);

    }

}
