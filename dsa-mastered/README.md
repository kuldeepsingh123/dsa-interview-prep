# dsa-mastered

Interview-ready Java 17 solutions, organised by **pattern**. Each class has a header with the
problem, an example, the pattern, the approach and its complexity. The optimal solution is the
main method; where it helps the explanation, a brute-force or alternative version sits next to it.
Every class has a JUnit 5 test covering normal and edge cases.

```bash
./mvnw clean test        # macOS / Linux / Git Bash
mvnw.cmd clean test      # Windows cmd / PowerShell
```

Root package: `com.kuldeep.dsa`. "LC" is the LeetCode problem number; `—` means a classic interview
question that has no direct LeetCode equivalent (its difficulty is an estimate).

## Problems

| Problem | Package | Pattern | LC Difficulty | Time | Space | Status |
|---|---|---|---|---|---|---|
| FindDuplicates | arrays | Hashing (seen-set) | Easy (LC 442 variant) | O(n) | O(n) | Mastered |
| FindMedian | arrays | Quickselect / Sorting | Easy (—) | O(n) avg | O(n) | Mastered |
| MissingNumber | arrays | XOR / Math | Easy (LC 268) | O(n) | O(1) | Mastered |
| RemoveDuplicatesSortedArray | arrays | Two pointers (read/write) | Easy (LC 26) | O(n) | O(1) | Mastered |
| ProductExceptSelf | arrays | Prefix / suffix products | Medium (LC 238) | O(n) | O(1) | Mastered |
| AnagramCheck | strings | Frequency counting | Easy (LC 242) | O(n) | O(k) | Mastered |
| DuplicateCharacters | strings | Frequency counting | Easy (—) | O(n) | O(k) | Mastered |
| EqualCharFrequency | strings | Frequency counting | Easy (LC 1941) | O(n) | O(1) | Mastered |
| FirstNonRepeatingCharacter | strings | Two-pass frequency count | Easy (LC 387) | O(n) | O(k) | Mastered |
| StringToInteger (atoi) | strings | Parsing + overflow guard | Medium (LC 8) | O(n) | O(1) | Mastered |
| PalindromeString | strings | Two pointers (converging) | Easy (LC 125) | O(n) | O(1) | Mastered |
| TwoSum | twopointers | Two pointers / Hashing | Easy (LC 1) / Medium (LC 167) | O(n) | O(1) sorted, O(n) unsorted | Mastered |
| MergeSortedArrays | twopointers | Two pointers (from the back) | Easy (LC 88) | O(m + n) | O(1) | Mastered |
| ReverseArray | twopointers | Two pointers (converging) | Easy (—) | O(n) | O(1) | Mastered |
| ReverseString | twopointers | Two pointers (converging) | Easy (LC 344) | O(n) | O(1) | Mastered |
| TrappingRainWater | twopointers | Two pointers + running max | Hard (LC 42) | O(n) | O(1) | Mastered |
| LongestSubstringWithoutRepeating | slidingwindow | Sliding window (variable) | Medium (LC 3) | O(n) | O(k) | Mastered |
| MaxSumSubarrayOfSizeK | slidingwindow | Sliding window (fixed size) | Easy (—) | O(n) | O(1) | Learning |
| PermutationInString | slidingwindow | Sliding window (fixed size) + letter counts | Medium (LC 567) | O(n) | O(1) | Learning |
| LongestRepeatingCharacterReplacement | slidingwindow | Sliding window (variable) + max frequency | Medium (LC 424) | O(n) | O(1) | Learning |
| MaxConsecutiveOnesIII | slidingwindow | Sliding window (variable, at most k zeros) | Medium (LC 1004) | O(n) | O(1) | Learning |
| SubarraySumEqualsK | prefixsum | Prefix sum + hash map (count) | Medium (LC 560) | O(n) | O(n) | Learning |
| ValidParentheses | stack | Stack of expected closers | Easy (LC 20) | O(n) | O(n) | Learning |
| DailyTemperatures | stack | Monotonic stack (indices) | Medium (LC 739) | O(n) | O(n) | Learning |
| MergeIntervals | intervals | Sort by start + sweep | Medium (LC 56) | O(n log n) | O(n) | Learning |
| BinarySearch | binarysearch | Binary search | Easy (LC 704) | O(log n) | O(1) | Mastered |
| MergeSortedLists | linkedlist | Dummy head + two pointers | Easy (LC 21) | O(m + n) | O(1) | Mastered |
| RemoveNthNodeFromEnd | linkedlist | Two pointers (fixed gap) | Medium (LC 19) | O(n) | O(1) | Mastered |
| ReverseLinkedList | linkedlist | Pointer reversal | Easy (LC 206) | O(n) | O(1) | Mastered |
| LinkedListCycle | linkedlist | Fast & slow pointers (Floyd) | Easy (LC 141) / Medium (LC 142) | O(n) | O(1) | Mastered |
| MiddleOfLinkedList | linkedlist | Fast & slow pointers | Easy (LC 876) | O(n) | O(1) | Mastered |
| Permutation | backtracking | Backtracking (used[]) | Medium (LC 46 / 47) | O(n · n!) | O(n) | Mastered |
| CombinationSumOrdered | backtracking | DP count + backtracking list, order matters | Medium (LC 377 Combination Sum IV) | O(T · n) count | O(T) count | Mastered |
| CombinationSum | backtracking | Backtracking (start index) | Medium (LC 39) | O(n^(T/m)) | O(T/m) | Mastered |
| ReverseStringRecursive | backtracking | Recursion | Easy (—) | O(n) | O(n) | Mastered |
| Knapsack (0/1) | dp | DP take / skip | Medium (—) | O(n · W) | O(W) | Mastered |
| MinCoinChange | dp | Unbounded DP (min) | Medium (LC 322) | O(A · c) | O(A) | Mastered |
| FibonacciSeries | dp | Bottom-up DP | Easy (LC 509) | O(n) | O(1) | Mastered |
| CoinChangeCombinations | dp | Unbounded DP (count, coins outer) | Medium (LC 518) | O(A · c) | O(A) | Mastered |
| CoinChangePermutations | dp | DP (count, amount outer) | Medium (LC 377) | O(A · c) | O(A) | Mastered |
| FoxJump | dp | Climbing stairs, generalised: countWays(distance, jumps); a log of length L is distance L + 1 | Easy (LC 70 variant) | O(D · k) | O(D) | Mastered |
| JumpGame | greedy | Greedy furthest reach | Medium (LC 55) | O(n) | O(1) | Mastered |
| LonelyInteger | bits | XOR | Easy (LC 136) | O(n) | O(1) | Mastered |
| SwapWithoutThirdVariable | bits | XOR / arithmetic | Easy (—) | O(1) | O(1) | Mastered |
| AddBinaryString | math | Digit-by-digit addition | Easy (LC 67) | O(max(m, n)) | O(max(m, n)) | Mastered |
| ArmstrongNumber | math | Digit extraction | Easy (LC 1134) | O(d²) | O(1) | Mastered |
| Factorial | math | Iteration / recursion | Easy (—) | O(n) | O(1) | Mastered |
| GCD | math | Euclidean algorithm | Easy (LC 1979) | O(log min(a, b)) | O(1) | Mastered |
| PalindromeNumber | math | Reverse half the number | Easy (LC 9) | O(log n) | O(1) | Mastered |
| PerfectNumber | math | Divisor pairs to √n | Easy (LC 507) | O(√n) | O(1) | Mastered |
| PrimeCheck | math | Trial division (6k ± 1) / Sieve | Easy (LC 204 for sieve: Medium) | O(√n) | O(1) | Mastered |
| ReverseNumber | math | Digit pop/push + overflow guard | Medium (LC 7) | O(log n) | O(1) | Mastered |
| BubbleSort | sorting | Adjacent swaps, early exit | Easy (—) | O(n²) | O(1) | Mastered |
| InsertionSort | sorting | Sorted prefix | Easy (—) | O(n²) | O(1) | Mastered |
| SelectionSort | sorting | Select minimum | Easy (—) | O(n²) | O(1) | Mastered |

Symbols: n = input size, k = distinct characters, d = digits, A = amount, c = number of coins,
W = capacity, D = distance (log length + 1 for FoxJump), T = target, m = smallest candidate.

Shared helpers live in `common/`: `ListNode`, `ListUtils` (build / read / print linked lists in
tests) and `Employee` (a value object for custom-object questions).

## Workflow

Every problem moves through four projects, which all use the **same package structure**
(`com.kuldeep.dsa.<pattern>`), so a class can be promoted by copying it to the same path in the
next project:

```
dsa-scratch  →  dsa-learning  →  dsa-revising  →  dsa-mastered
```

1. **dsa-scratch**: first attempts. Messy code, experiments, prints. Nothing has to compile cleanly.
2. **dsa-learning**: a working solution with tests, written while studying the pattern.
3. **dsa-revising**: re-solved from memory after a gap. Brute force and optimal side by side,
   with edge cases added to the tests.
4. **dsa-mastered** (this project): clean, interview-ready code with a header comment, an
   optimal solution, full tests, and an entry in the table above.

A problem is promoted only when it can be written from scratch, explained out loud and tested
without looking anything up.
