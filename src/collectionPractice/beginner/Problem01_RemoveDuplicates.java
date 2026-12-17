package collectionPractice.beginner;

import java.util.*;

public class Problem01_RemoveDuplicates {
    public static List<Integer> removeDuplicates(List<Integer> numbers){

        Set<Integer> uniqueElements = new LinkedHashSet<>(numbers);

        return new ArrayList<>(uniqueElements);

    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1,2,2,3,4,4,5,6,7));

        List<Integer> result = removeDuplicates(numbers);

        System.out.println(result);
    }
}
