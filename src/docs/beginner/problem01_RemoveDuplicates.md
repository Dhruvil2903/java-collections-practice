### Problem 01: Remove Duplicates from a List While Preserving Insertion Order

**Problem Statement**

Given a List of integers containing duplicate elements, remove all duplicates while preserving the original insertion order.

**Input**
```
List<Integer> userIds = Arrays.asList(
101, 102, 103, 101, 104, 102, 105, 103
);
```

**Expected Output**

```
[101, 102, 103, 104, 105]

```

**Collection Used**

- `List<Integer>`-stores the original elements
- `LinkedHashSet<Integer>`- Remove duplicates while maintaining insertion order.
- `ArrayList<Integer>` – Converts the unique elements back into a List.

**Approach and Logic**

1. Create a LinkedHashSet.

2. Pass the original List to its constructor.

3. LinkedHashSet automatically removes duplicate elements.

4. It preserves the insertion order of the first occurrence of each element.

5. Convert the LinkedHashSet back into an ArrayList.

6. Return the resulting List.

**Why LinkedHashSet?**

1. LinkedHashSet is suitable because:

2. It does not allow duplicate elements.

3. It maintains insertion order.

4. It provides average O(1) lookup, insertion and removal.

**Java Implementation**
```
package collectionPractice;

import java.util.*;

public class RemoveDuplicatesFromList {

    public static List<Integer> removeDuplicates(List<Integer> userIds) {

        Set<Integer> uniqueElements = new LinkedHashSet<>(userIds);

        return new ArrayList<>(uniqueElements);
    }

    public static void main(String[] args) {

        List<Integer> userIds = new ArrayList<>(
            Arrays.asList(101, 102, 103, 101, 104, 102, 105, 103)
        );

        List<Integer> result = removeDuplicates(userIds);

        System.out.println(result);
    }
}

```
## Dry Run

| Input Element | LinkedHashSet After Processing |
|:-------------:|:------------------------------:|
| 101 | `[101]` |
| 102 | `[101, 102]` |
| 103 | `[101, 102, 103]` |
| 101 | `[101, 102, 103]` |
| 104 | `[101, 102, 103, 104]` |
| 102 | `[101, 102, 103, 104]` |
| 105 | `[101, 102, 103, 104, 105]` |
| 103 | `[101, 102, 103, 104, 105]` |

**Internal Working of LinkedHashSet**

LinkedHashSet internally uses LinkedHashMap.

It maintains:

- A hash table for efficient element lookup.

- A doubly linked list to maintain insertion order.

When a new element is inserted:

1. Java calculates the element's hash code.

2. It determines the appropriate hash table bucket.

3. It checks whether the element already exists using hash and equality checks.

4. If new, the element is inserted and linked into insertion order.

5. If already present, the duplicate is not inserted.

**Time and Space Complexity**

Let n be the number of elements in the original List.

| Operation          | Complexity |
|:-------------------| :------------: |
| Create LinkedHashSet | O(n) average |
| Convert Set to ArrayList | O(k) |
| Total time | O(n) average |
 | Auxiliary space | O(k) |

Here, k represents the number of unique elements, where k is less than or equal to n.

