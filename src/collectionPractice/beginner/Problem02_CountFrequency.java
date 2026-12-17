package collectionPractice.beginner;


import java.util.*;

public class Problem02_CountFrequency {

    public static Map<Integer, Integer> countFrequency(List<Integer> userIds){

        Map<Integer, Integer> frequency = new HashMap<>();

        for(Integer element : userIds){
                frequency.put(element, frequency.getOrDefault(element, 0) + 1);

        }

        return frequency;
    }

    public static void main(String[] args) {
        List<Integer> userIds = Arrays.asList(
                101, 102, 101, 103, 102, 101, 104, 103, 102
        );

        Map<Integer, Integer> result = countFrequency(userIds);

        System.out.println(result);
    }

}
