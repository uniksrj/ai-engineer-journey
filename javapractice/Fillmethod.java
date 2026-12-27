package javapractice;
import java.util.Arrays;

public class Fillmethod {
    public static void main(String[] args){
        int[] emptyArray = new int[5];

        Arrays.fill(emptyArray, 10);
        System.out.println(Arrays.toString(emptyArray));
    }
}
