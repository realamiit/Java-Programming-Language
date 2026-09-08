# Space & Time Complexity

## Scenario
You gave ₹100 to a friend to hold, and now you want your pen back — but you don't remember who has it. How you go about finding it maps directly to the different complexity classes below.

## Space Complexity
The amount of memory an algorithm needs to run to completion — how much extra "room" (variables, data structures, call stack) it uses to solve the problem.

## Time Complexity
The amount of time (measured as number of operations, not wall-clock time) an algorithm needs to run to completion. It's an umbrella term covering:

| Type | Meaning |
|---|---|
| **Worst Case** | Max number of operations before completion |
| **Average Case** | Average number of operations across all inputs |
| **Amortized** | Average cost per operation over a long sequence of operations |
| **Best Case** | Minimum number of operations before completion |

> Read `O(n)` as **"Big Oh of n."**

## Complexity Classes — Pen Analogy → Code

### O(1) — Constant Time
*You remember who has the pen and go straight to them.*

```java
int getFirstElement(int[] arr) {
    return arr[0]; // no loop, no dependency on input size
}
```

### O(log n) — Logarithmic Time
*Split friends into two rooms, ask which room has the pen, then keep halving until one person remains.*

```java
int binarySearch(int[] arr, int target) {
    int low = 0, high = arr.length - 1;
    while (low <= high) {
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}
```

### O(n) — Linear Time
*Ask each friend one by one.*

```java
boolean containsValue(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) return true;
    }
    return false;
}
```

### O(n²) — Quadratic Time
*Ask one friend, then also ask them about all 99 others; repeat for the next friend.*

```java
void printAllPairs(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr.length; j++) {
            System.out.println(arr[i] + ", " + arr[j]);
        }
    }
}
```

## Key Notes
- Complexity is **not actual time/space measured in seconds or bytes** — it's a measure of how the number of operations (or memory used) *grows* as input size grows.
- Hardware, OS, and processor differences are **ignored** when analyzing complexity — only the algorithm's own behavior relative to input size (`n`) is considered.
- When multiple approaches solve the same problem, prefer the one with better time/space complexity.

## Summary
| Complexity | Growth as n increases |
|---|---|
| O(1) | Constant — unaffected by n |
| O(log n) | Grows very slowly |
| O(n) | Grows linearly |
| O(n²) | Grows quadratically (avoid for large n) |