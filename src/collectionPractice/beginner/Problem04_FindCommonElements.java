package collectionPractice.beginner;

import java.util.*;

public class Problem04_FindCommonElements {

    public static Set<Integer> findCommonElements(List<Integer> listOne , List<Integer> listTwo){

        Set<Integer> seen  = new HashSet<>(listOne);

        Set<Integer> commonElements = new LinkedHashSet<>();

        for (Integer element : listTwo){
            if(seen.contains(element)){
                commonElements.add(element);
            }
        }

        return commonElements;

    }

    public static void main(String[] args) {
        List<Integer> listOne = new ArrayList<>(Arrays.asList(1,2,4,5,6,7,8,8,9));

        List<Integer> listTwo = new ArrayList<>(Arrays.asList(13,2,4,5,6,11,12,22,19));

        Set<Integer> result = findCommonElements(listOne,listTwo);

        System.out.println(result);


    }
}
