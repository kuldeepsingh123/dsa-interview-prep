# dsa-learning

Coding-test practice for **every problem in [`../dsa-mastered`](../dsa-mastered)**.
Same packages, same class names and same method signatures. Each class has a problem
statement only (description, examples, constraints, LeetCode number) and a method body that
throws `UnsupportedOperationException("TODO: implement")`. The tests are copied from
dsa-mastered, so a green test here means your solution meets the same bar.

Support code in `common/` (`ListNode`, `ListUtils`, `Employee`) is fully implemented.

```bash
./mvnw test -Dtest=TwoSumTest     # one problem (Windows cmd / PowerShell: mvnw.cmd ...)
./mvnw test                       # everything; unsolved problems fail with "TODO: implement"
```

## How to practise

1. Pick a problem, start a **20-minute timer**, and implement it without looking at dsa-mastered.
2. Run its test class (`./mvnw test -Dtest=<Problem>Test`). Green = done.
   Red = debug from the failure message; each test's display name says what was expected.
3. Compare with dsa-mastered's solution (`../dsa-mastered/src/main/java/...`, same path).
4. To reset a problem for another attempt:
   `git checkout -- dsa-learning/src/main/java/com/kuldeep/dsa/<package>/<Problem>.java`

## Checklist

| # | Problem | Package | LC # | Attempt 1 | Attempt 2 | Time taken | Notes |
|---|---|---|---|---|---|---|---|
| 1 | FindDuplicates | arrays | 442 (variant) | | | | |
| 2 | FindMedian | arrays | — | | | | |
| 3 | MissingNumber | arrays | 268 | | | | |
| 4 | ProductExceptSelf | arrays | 238 | | | | |
| 5 | RemoveDuplicatesSortedArray | arrays | 26 | | | | |
| 6 | AnagramCheck | strings | 242 | | | | |
| 7 | DuplicateCharacters | strings | — | | | | |
| 8 | EqualCharFrequency | strings | 1941 | | | | |
| 9 | FirstNonRepeatingCharacter | strings | 387 | | | | |
| 10 | PalindromeString | strings | 125 | | | | |
| 11 | StringToInteger | strings | 8 | | | | |
| 12 | MergeSortedArrays | twopointers | 88 | | | | |
| 13 | ReverseArray | twopointers | — | | | | |
| 14 | ReverseString | twopointers | 344 | | | | |
| 15 | TrappingRainWater | twopointers | 42 | | | | |
| 16 | TwoSum | twopointers | 1, 167 | | | | |
| 17 | LongestSubstringWithoutRepeating | slidingwindow | 3 | | | | |
| 18 | BinarySearch | binarysearch | 704 | | | | |
| 19 | LinkedListCycle | linkedlist | 141, 142 | | | | |
| 20 | MergeSortedLists | linkedlist | 21 | | | | |
| 21 | MiddleOfLinkedList | linkedlist | 876 | | | | |
| 22 | RemoveNthNodeFromEnd | linkedlist | 19 | | | | |
| 23 | ReverseLinkedList | linkedlist | 206 | | | | |
| 24 | CombinationSum | backtracking | 39 | | | | |
| 25 | CombinationSumOrdered | backtracking | 377 | | | | |
| 26 | Permutation | backtracking | 46, 47 | | | | |
| 27 | ReverseStringRecursive | backtracking | — | | | | |
| 28 | CoinChangeCombinations | dp | 518 | | | | |
| 29 | CoinChangePermutations | dp | 377 | | | | |
| 30 | FibonacciSeries | dp | 509 | | | | |
| 31 | FoxJump | dp | — | | | | |
| 32 | Knapsack (0/1) | dp | — | | | | |
| 33 | MinCoinChange | dp | 322 | | | | |
| 34 | JumpGame | greedy | 55 | | | | |
| 35 | LonelyInteger | bits | 136 | | | | |
| 36 | SwapWithoutThirdVariable | bits | — | | | | |
| 37 | AddBinaryString | math | 67 | | | | |
| 38 | ArmstrongNumber | math | 1134 | | | | |
| 39 | Factorial | math | — | | | | |
| 40 | GCD | math | — | | | | |
| 41 | PalindromeNumber | math | 9 | | | | |
| 42 | PerfectNumber | math | 507 | | | | |
| 43 | PrimeCheck | math | — | | | | |
| 44 | ReverseNumber | math | 7 | | | | |
| 45 | BubbleSort | sorting | — | | | | |
| 46 | InsertionSort | sorting | — | | | | |
| 47 | SelectionSort | sorting | — | | | | |

Only the methods you must implement are included. Brute-force and alternative versions from
dsa-mastered (`...BruteForce`, `...Recursive`, `...TwoPass`, `...BySorting`, etc.) and
convenience helpers are left out, along with their tests.

## Workflow

```
dsa-scratch  →  dsa-learning  →  dsa-revising  →  dsa-mastered
```

All projects share the package structure `com.kuldeep.dsa.<pattern>`, so a class keeps the
same path as it moves between them.
