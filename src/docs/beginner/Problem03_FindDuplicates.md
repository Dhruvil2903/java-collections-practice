# Problem 03: Find Duplicate Elements in a List Using HashSet

## 1. Problem Statement

Given a List of integers, identify all elements that appear more than once. The result should contain only unique duplicate elements while preserving the order in which duplicates are first detected.

### Input

```java
List<Integer> numbers = Arrays.asList(
    10, 20, 30, 20, 40, 10, 50, 20
);
```

### Expected Output

```text
[20, 10]
```

## 2. Collection Used

| Collection | Purpose |
|---|---|
| `List<Integer>` | Stores the original elements. |
| `HashSet<Integer>` | Tracks elements already encountered. |
| `LinkedHashSet<Integer>` | Stores unique duplicate elements while preserving detection order. |
| `Set<Integer>` | Interface used as the return type. |

## 3. Approach and Logic

We use two different Sets to solve this problem.

**HashSet (`seen`)**
- Tracks elements that have already been encountered.
- Helps identify whether an element is appearing for the first time or is a duplicate.
- Provides O(1) average insertion performance.

**LinkedHashSet (`duplicates`)**
- Stores elements that appear more than once.
- Prevents duplicate elements from appearing multiple times in the result.
- Preserves the order in which duplicates are first detected.

### Step-by-Step Logic

1. Create an empty HashSet called `seen`.
2. Create an empty LinkedHashSet called `duplicates`.
3. Iterate through every element in the original List.
4. Try to insert the current element into `seen`.
5. If insertion fails, the element already exists in `seen`.
6. Add that element to `duplicates`.
7. Return the duplicates Set.

### Important Java Concept: Set.add()

The `add()` method returns a boolean.

| Return value | Meaning |
|---|---|
| `true` | Element was successfully added. |
| `false` | Element already exists in the Set. |

```java
if (!seen.add(number)) {
    duplicates.add(number);
}
```

The `!` operator reverses the boolean result. Therefore, the condition becomes true when the element already exists.

## 4. Java Implementation

```java
package collectionPractice;

import java.util.*;

public class FindDuplicates {

    public static Set<Integer> findDuplicates(List<Integer> numbers) {

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (Integer number : numbers) {

            if (!seen.add(number)) {
                duplicates.add(number);
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 20, 30, 20, 40, 10, 50, 20
        );

        Set<Integer> result = findDuplicates(numbers);

        System.out.println(result);
    }
}
```

## 5. Dry Run

| Input Element | Already Exists in `seen`? | Action | Duplicates Set |
|:---:|:---:|---|---|
| 10 | No | Add to `seen` | `[]` |
| 20 | No | Add to `seen` | `[]` |
| 30 | No | Add to `seen` | `[]` |
| 20 | Yes | Add to `duplicates` | `[20]` |
| 40 | No | Add to `seen` | `[20]` |
| 10 | Yes | Add to `duplicates` | `[20, 10]` |
| 50 | No | Add to `seen` | `[20, 10]` |
| 20 | Yes | Already in `duplicates` | `[20, 10]` |

### Final Result

```text
seen       = [10, 20, 30, 40, 50]
duplicates = [20, 10]
```

## 6. Internal Working of HashSet and LinkedHashSet

Both collections use hash-based storage, but they differ in iteration order.

| Feature | HashSet | LinkedHashSet |
|---|---|---|
| Internal implementation | HashMap | LinkedHashMap |
| Duplicate elements | Not allowed | Not allowed |
| Insertion order | Not guaranteed | Preserved |
| Average lookup | O(1) | O(1) |
| Average insertion | O(1) | O(1) |

### How HashSet Works

1. Java calculates the element's `hashCode()`.
2. HashMap calculates the appropriate bucket index.
3. It checks whether an equivalent element already exists.
4. If the element is new, it is inserted.
5. If it already exists, insertion returns `false`.

### How LinkedHashSet Works

LinkedHashSet internally uses LinkedHashMap.

It maintains:
- A hash table for efficient lookup.
- A doubly linked list for maintaining insertion order.

When an existing duplicate is added, it is not inserted again.

## 7. Time and Space Complexity

Let `n` be the total number of elements in the original List and `k` be the number of unique elements.

| Operation | Time Complexity |
|---|:---:|
| Create HashSet | O(1) |
| Create LinkedHashSet | O(1) |
| Iterate through List | O(n) |
| HashSet insertion (`add`) | O(1) average |
| LinkedHashSet insertion (`add`) | O(1) average |
| **Total Time Complexity** | **O(n) average** |
| **Auxiliary Space** | **O(k)** |

Both Sets together store at most O(n) elements, so auxiliary space is O(n) in the worst case.

## 9. Key Learning Outcomes

| Concept | What I Learned |
|---|---|
| HashSet | Tracking previously encountered elements. |
| LinkedHashSet | Maintaining unique duplicate elements in detection order. |
| `Set.add()` | Using its boolean return value to detect duplicates. |
| Hashing | Understanding `hashCode()` and `equals()`. |
| Complexity | Achieving O(n) average time complexity. |
| Collection selection | Choosing collections based on requirements. |

## 10. Final Result

| Attribute | Details |
|---|---|
| Problem Status | Completed |
| Difficulty | Beginner |
| Primary Collections | HashSet and LinkedHashSet |
| Time Complexity | O(n) average |
| Space Complexity | O(k) |
| Main Concept | Duplicate detection using Set operations while preserving detection order |