package collectionPractice.beginner;

import java.util.*;

public class Problems03_FindDuplicates {

    public static Set<Integer> findDuplicates(List<Integer> numbers){

        Set<Integer> seen = new HashSet<>();

        Set<Integer> duplicates = new LinkedHashSet<>();
        for (Integer element : numbers){
            if(!seen.add(element)){
                duplicates.add(element);
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
       List<Integer> numbers = Arrays.asList(5, 2, 5, 3, 2, 5);

       Set<Integer> result = findDuplicates(numbers);

        System.out.println(result);
    }
}
