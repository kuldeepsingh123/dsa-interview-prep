package com.kuldeep.dsa.math;

import java.util.List;

/**
 * Armstrong Number (LeetCode 1134, Easy)
 *
 * A number with k digits is an Armstrong number if the sum of its digits, each raised to the
 * power k, equals the number itself. Implement:
 *   - isArmstrong(number);
 *   - armstrongNumbersInRange(from, to): all Armstrong numbers in [from, to], ascending.
 *
 * Example 1:
 *   Input:  isArmstrong(153)
 *   Output: true   (1^3 + 5^3 + 3^3 = 153)
 * Example 2:
 *   Input:  isArmstrong(9474)
 *   Output: true   (9^4 + 4^4 + 7^4 + 4^4)
 * Example 3:
 *   Input:  armstrongNumbersInRange(100, 999)
 *   Output: [153, 370, 371, 407]
 *
 * Constraints:
 *   - Negative numbers are never Armstrong numbers; 0 to 9 all are.
 *   - Must work for Integer.MAX_VALUE without overflow.
 *   - armstrongNumbersInRange: from > to returns an empty list.
 */
public final class ArmstrongNumber {

    private ArmstrongNumber() {
    }

    /** True if number is an Armstrong number. */
    public static boolean isArmstrong(int number) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** All Armstrong numbers in [from, to], ascending. */
    public static List<Integer> armstrongNumbersInRange(int from, int to) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
