package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/LongMath.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LongMath {

    // ========== ПОЛЯ ==========
    static final long MAX_SIGNED_POWER_OF_TWO = 4611686018427387904;
    static final long MAX_POWER_OF_SQRT2_UNSIGNED = -5402926248376769404;
    static final byte[] maxLog10ForLeadingZeros;
    static final long[] powersOf10;
    static final long[] halfPowersOf10;
    static final long FLOOR_SQRT_MAX_LONG = 3037000499;
    static final long[] factorials;
    static final int[] biggestBinomials;
    static final int[] biggestSimpleBinomials;
    private static final int SIEVE_30 = -545925251;
    private static final long[][] millerRabinBaseSets;

    // ========== МЕТОДЫ ==========

    public static long ceilingPowerOfTwo(long arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "x", "ceilingPowerOfTwo(", ") is not representable as a lo..."
        // Числовые константы: 4611686018427387904
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long floorPowerOfTwo(long arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, java.lang.Long.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean isPowerOfTwo(long arg0) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int lessThanBranchFree(long arg0, long arg1) {
        // Байткод инструкций: 11
        // Числовые константы: -1, -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int log2(long arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "x", "impossible"
        // Числовые константы: -5402926248376769404
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, java.math.RoundingMode.ordinal, com.google.common.math.LongMath.isPowerOfTwo, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, java.lang.Long.numberOfLeadingZeros и другие...
        // Доступ к полям: com.google.common.math.LongMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int log10(long arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, com.google.common.math.LongMath.log10Floor, java.math.RoundingMode.ordinal, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, com.google.common.math.LongMath.lessThanBranchFree и другие...
        // Доступ к полям: com.google.common.math.LongMath.powersOf10, com.google.common.math.LongMath$1.$SwitchMap$java$math$RoundingMode, com.google.common.math.LongMath.halfPowersOf10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int log10Floor(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Long.numberOfLeadingZeros, com.google.common.math.LongMath.lessThanBranchFree
        // Доступ к полям: com.google.common.math.LongMath.maxLog10ForLeadingZeros, com.google.common.math.LongMath.powersOf10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long pow(long arg0, int arg1) {
        // Байткод инструкций: 113
        // Строковые константы: "exponent"
        // Числовые константы: -2, 2, -1
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, java.lang.AssertionError.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long sqrt(long arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.LongMath.fitsInInt, com.google.common.math.IntMath.sqrt, java.lang.Math.sqrt, java.math.RoundingMode.ordinal и другие...
        // Доступ к полям: com.google.common.math.LongMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long divide(long arg0, long arg1, java.math.RoundingMode arg2) {
        // Байткод инструкций: 148
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.math.RoundingMode.ordinal, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, java.lang.Math.abs, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.google.common.math.LongMath$1.$SwitchMap$java$math$RoundingMode, java.math.RoundingMode.HALF_UP, java.math.RoundingMode.HALF_EVEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int mod(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.LongMath.mod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long mod(long arg0, long arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Modulus must be positive"
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long gcd(long arg0, long arg1) {
        // Байткод инструкций: 74
        // Строковые константы: "a", "b"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, java.lang.Long.numberOfTrailingZeros, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long checkedAdd(long arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNoOverflow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long checkedSubtract(long arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNoOverflow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long checkedMultiply(long arg0, long arg1) {
        // Байткод инструкций: 76
        // Числовые константы: -1, -1, -9223372036854775808
        // Вызовы методов: java.lang.Long.numberOfLeadingZeros, com.google.common.math.MathPreconditions.checkNoOverflow и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long checkedPow(long arg0, int arg1) {
        // Байткод инструкций: 142
        // Строковые константы: "exponent"
        // Числовые константы: -2, 2, -1, -1, -3037000499 и еще 1
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.MathPreconditions.checkNoOverflow, java.lang.AssertionError.<init>, com.google.common.math.LongMath.checkedMultiply и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long saturatedAdd(long arg0, long arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long saturatedSubtract(long arg0, long arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long saturatedMultiply(long arg0, long arg1) {
        // Байткод инструкций: 84
        // Числовые константы: -1, -1, 9223372036854775807, -9223372036854775808
        // Вызовы методов: java.lang.Long.numberOfLeadingZeros и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long saturatedPow(long arg0, int arg1) {
        // Байткод инструкций: 161
        // Строковые константы: "exponent"
        // Числовые константы: -2, 2, -1, 9223372036854775807, 9223372036854775807 и еще 4
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, java.lang.AssertionError.<init>, com.google.common.math.LongMath.saturatedMultiply и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long factorial(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "n"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative
        // Доступ к полям: com.google.common.math.LongMath.factorials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binomial(int arg0, int arg1) {
        // Байткод инструкций: 173
        // Строковые константы: "n", "k", "k (%s) > n (%s)"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.base.Preconditions.checkArgument, com.google.common.math.LongMath.log2, com.google.common.math.LongMath.multiplyFraction и другие...
        // Доступ к полям: com.google.common.math.LongMath.factorials, com.google.common.math.LongMath.biggestBinomials, com.google.common.math.LongMath.biggestSimpleBinomials, java.math.RoundingMode.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long multiplyFraction(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.math.LongMath.gcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean fitsInInt(long arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long mean(long arg0, long arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean isPrime(long arg0) {
        // Байткод инструкций: 130
        // Строковые константы: "n"
        // Числовые константы: 2, 2, 3, 5, 7 и еще 8
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.LongMath$MillerRabinTester.test, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.google.common.math.LongMath.millerRabinBaseSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private LongMath() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
