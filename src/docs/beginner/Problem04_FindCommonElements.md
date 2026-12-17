### Problem 04 - Find Common Elements Between two lists.

**1. Problem Statement**

Given two Lists of integers, find all elements that are present in both Lists.

**The result must:**

- Contain only common elements.

- Not contain duplicate elements.

- Preserve the order of first occurrence in the second List.

- Not modify the original Lists.

**Input**
```
List<Integer> listOne = Arrays.asList(
1, 2, 4, 5, 6, 7, 8, 8, 9
);

List<Integer> listTwo = Arrays.asList(
13, 2, 4, 5, 6, 11, 12, 22, 19
);
```
**Expected Output**
```
[2, 4, 5, 6]
```

**2. Collections Used**

| Collection | Purpose                              |
| :----------- |:-------------------------------------|
| List<Integer> | Stores the original input elements.  |
 | HashSet<Integer> | Stores elements from the first List for efficient lookup. |
 | LinkedHashSet<Integer> | Stores unique common elements while preserving insertion order. |
| Set<Integer> | Interface used as the method's return type. |

**3. Approach and Logic**

We use two Sets to solve this problem efficiently.

**HashSet (seen)**

- Convert listOne into a HashSet.

- Removes duplicate elements automatically.

- Provides O(1) average-time complexity for lookup.

- Helps avoid repeatedly searching the original List.

**LinkedHashSet (commonElements)**

- Stores elements found in both Lists.

- Prevents duplicate common elements.

- Preserves the order in which matching elements are encountered in listTwo.

**Step-by-Step Logic**

1. Create a HashSet named seen using listOne.

2. Create an empty LinkedHashSet named commonElements.

3. Iterate through every element in listTwo.

4. Check whether the current element exists in seen using contains().

5. If the element exists, add it to commonElements.

6. Return the commonElements Set.

**Important Java Concepts**

| Method / Concept | Explanation |
| :----------- | :-------------|
| new HashSet<>(listOne) | Converts a Collection into a HashSet. |
| contains(element) | Checks whether an element exists in the Set. |
| add(element) | Adds an element if it does not already exist. |
| LinkedHashSet | Maintains insertion order and prevents duplicates. | 

**4. Java Implementation**
```
package collectionPractice.beginner;

import java.util.*;

public class Problem04_FindCommonElements {

    public static Set<Integer> findCommonElements(
            List<Integer> listOne,
            List<Integer> listTwo) {

        Set<Integer> seen = new HashSet<>(listOne);

        Set<Integer> commonElements = new LinkedHashSet<>();

        for (Integer element : listTwo) {
            if (seen.contains(element)) {
                commonElements.add(element);
            }
        }

        return commonElements;
    }

    public static void main(String[] args) {

        List<Integer> listOne = new ArrayList<>(
            Arrays.asList(1, 2, 4, 5, 6, 7, 8, 8, 9)
        );

        List<Integer> listTwo = new ArrayList<>(
            Arrays.asList(13, 2, 4, 5, 6, 11, 12, 22, 19)
        );

        Set<Integer> result = findCommonElements(listOne, listTwo);

        System.out.println(result);
    }
}
```
**5. Dry Run**

| Initial Data | 
```
listOne = [1, 2, 4, 5, 6, 7, 8, 8, 9]

listTwo = [13, 2, 4, 5, 6, 11, 12, 22, 19]
```
**After converting listOne into HashSet:**
```
seen = [1, 2, 4, 5, 6, 7, 8, 9]
```
**Iteration Through listTwo**

| Element | Exists in seen? | Action  | commonElements |
|:--------|:----------------|:--------| :--------|
 | 13      | No              | Ignore  | [] |
| 2       | Yes             | Add     |[2] |
 | 4       | Yes             | Add     |[2, 4]|
| 5       | Yes             | Add     |[2, 4, 5] |
| 6       | Yes             | Add     |[2, 4, 5, 6]|
| 11      | No |  Ignore |[2, 4, 5, 6]|
| 12      | No              | Ignore  |[2, 4, 5, 6] |
| 22 | No |Ignore |[2, 4, 5, 6] |
| 19 | No | Ignore |[2, 4, 5, 6] |

**Final Result**
```
seen            = [1, 2, 4, 5, 6, 7, 8, 9]

commonElements  = [2, 4, 5, 6]
```

**How HashSet Works**

1. Java calculates the element's hashCode().

2. The hash is used to determine the appropriate bucket.

3. If multiple elements map to the same bucket, Java handles the collision.

4. The collection uses equals() to check whether an equivalent element already exists.

5. If the element is not present, it is inserted.

**How LinkedHashSet Works**

LinkedHashSet internally uses LinkedHashMap.

**It maintains:**

1. A hash table for efficient lookup.

2. A doubly linked list to preserve insertion order.

When an existing element is added again, it is not inserted twice.

**7. Time and Space Complexity**

Let:

- n = number of elements in listOne.
- m = number of elements in listTwo.
- k = number of unique common elements.

Time Complexity

| Operation | Average Time Complexity |
|:------------| :------------ |
| Create HashSet from listOne | O(n) |
| Iterate through listTwo | O(m) |
| HashSet contains() |O(1) |
| LinkedHashSet add() | O(1) |
| Total Time Complexity | O(n + m) |


**Space Complexity**

| Collection | Space Complexity |
| :------------- | :------------ |
| HashSet (seen) | O(n) |
| LinkedHashSet (commonElements) | O(k) |
| Total Auxiliary Space | O(n + k) |

The overall worst-case auxiliary space is O(n + m).

**8. Why Is This Approach Optimized?**

An alternative approach is to iterate through listOne and use listTwo.contains() for every element.

However, List membership checking takes O(m) time on average for an ArrayList.

| Approach | Lookup Structure | Average Time Complexity |
| :-------------- | :--------------- | : ------------- |
| Basic approach | ArrayList contains() | O(n × m) |
| Optimized approach | HashSet contains() | O(n + m) |

The optimized approach reduces repeated linear searches by converting one List into a HashSet.


