### Problem 02: Count Frequency of Each Element Using HashMap

**1. Problem Statement**

Given a List of integers, count how many times each element appears and store the result as key-value pairs in a Map.

**Input**
```
List<Integer> userIds = Arrays.asList(
101, 102, 101, 103, 102, 101, 104, 103, 102
);
```

**Expected Output**

```
{101=3, 102=3, 103=2, 104=1}
```
Note: HashMap does not guarantee insertion order. The output above illustrates the key-value counts, not a guaranteed display order.

**2. Collection Used**

- List<Integer> – Stores the original user IDs.

- HashMap<Integer, Integer> – Stores each unique user ID as a key and its frequency as a value.

- Map<Integer, Integer> – Interface used as the return type.

**3. Approach and Logic**

1. Create an empty HashMap.

2. Iterate through every element in the original List.

3. For each element, check its current frequency using getOrDefault().

4. If the element is not present, its default frequency is 0.

5. If the element already exists, retrieve its current frequency.

6. Increase the frequency by 1.

7. Update the Map using put().

8. Return the Map after processing all elements.

**Important Java Method: getOrDefault()**
```
frequency.getOrDefault(element, 0)
```

This method returns:

- The existing value if the key is present.

- The specified default value (0) if the key is absent.

**Frequency Update**
```
frequency.put(
element,
frequency.getOrDefault(element, 0) + 1
);
```
This statement handles both new and previously encountered elements.

**4. Java Implementation**
```
package collectionPractice;

import java.util.*;

public class CountFrequency {

    public static Map<Integer, Integer> countFrequency(List<Integer> userIds) {

        Map<Integer, Integer> frequency = new HashMap<>();

        for (Integer element : userIds) {
            frequency.put(
                element,
                frequency.getOrDefault(element, 0) + 1
            );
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
```
**5. Dry Run**

| Input Element | Frequency Map After Processing | 
| :------------- | :----------------------- |
| 101 | {101=1} |
| 102 | {101=1, 102=1} |
 | 101 | {101=2, 102=1} |
 | 103 | {101=2, 102=1, 103=1} |
 | 102 | {101=2, 102=2, 103=1} |
| 101 | {101=3, 102=2, 103=1} |
| 104 | {101=3, 102=2, 103=1, 104=1} |
| 103 | {101=3, 102=2, 103=2, 104=1} |
| 102 | {101=3, 102=3, 103=2, 104=1} |

**Final Frequency Map**
```
{101=3, 102=3, 103=2, 104=1}
```
**6. Internal Working of HashMap**

HashMap internally uses a hash table to store key-value pairs.

When inserting or updating an element:

1. Java calculates the key's hashCode().

2. HashMap applies a hash-spreading operation.

3. It calculates the appropriate bucket index.

4. It checks whether the key already exists in that bucket.

5. Key equality is checked using equals() when necessary.

6. If the key exists, its value is updated.

7. If the key does not exist, a new key-value entry is inserted.

**Example**

When processing user ID 101 for the second time:

1. HashMap calculates the hash for key 101.

2. It locates the existing entry.

3. It retrieves the current frequency (1).

4. It updates the value to 2.

The key remains 101; only its frequency value changes.

**7. Time and Space Complexity**

Let n be the total number of elements in the original List and k be the number of unique elements.

| Operation | Time Complexity |
| :----------- | :--------------- | 
 | Create HashMap | O(1) |
 | Iterate through List | O(n) |
 | HashMap lookup (getOrDefault) | O(1) average |
| HashMap insertion/update (put) | O(1) average |
| Total Time Complexity | O(n) average |
 | Auxiliary Space | O(k) |

Note: HashMap operations are O(1) on average, not guaranteed for every case.