package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/IntMath.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class IntMath {

    // ========== ПОЛЯ ==========
    static final int MAX_SIGNED_POWER_OF_TWO = 1073741824;
    static final int MAX_POWER_OF_SQRT2_UNSIGNED = -1257966797;
    static final byte[] maxLog10ForLeadingZeros;
    static final int[] powersOf10;
    static final int[] halfPowersOf10;
    static final int FLOOR_SQRT_MAX_INT = 46340;
    private static final int[] factorials;
    static int[] biggestBinomials;

    // ========== МЕТОДЫ ==========

    public static int ceilingPowerOfTwo(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "x", "ceilingPowerOfTwo(", ") not representable as an int"
        // Числовые константы: 1073741824
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int floorPowerOfTwo(int arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, java.lang.Integer.highestOneBit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isPowerOfTwo(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int lessThanBranchFree(int arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int log2(int arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "x"
        // Числовые константы: -1257966797
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, java.math.RoundingMode.ordinal, com.google.common.math.IntMath.isPowerOfTwo, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, java.lang.Integer.numberOfLeadingZeros
        // Доступ к полям: com.google.common.math.IntMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int log10(int arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, com.google.common.math.IntMath.log10Floor, java.math.RoundingMode.ordinal, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, com.google.common.math.IntMath.lessThanBranchFree
        // Доступ к полям: com.google.common.math.IntMath.powersOf10, com.google.common.math.IntMath$1.$SwitchMap$java$math$RoundingMode, com.google.common.math.IntMath.halfPowersOf10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int log10Floor(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Integer.numberOfLeadingZeros, com.google.common.math.IntMath.lessThanBranchFree
        // Доступ к полям: com.google.common.math.IntMath.maxLog10ForLeadingZeros, com.google.common.math.IntMath.powersOf10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pow(int arg0, int arg1) {
        // Байткод инструкций: 99
        // Строковые константы: "exponent"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int sqrt(int arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.IntMath.sqrtFloor, java.math.RoundingMode.ordinal, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, com.google.common.math.IntMath.lessThanBranchFree и другие...
        // Доступ к полям: com.google.common.math.IntMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int sqrtFloor(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int divide(int arg0, int arg1, java.math.RoundingMode arg2) {
        // Байткод инструкций: 145
        // Строковые константы: "/ by zero"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.ArithmeticException.<init>, java.math.RoundingMode.ordinal, com.google.common.math.MathPreconditions.checkRoundingUnnecessary, java.lang.Math.abs и другие...
        // Доступ к полям: com.google.common.math.IntMath$1.$SwitchMap$java$math$RoundingMode, java.math.RoundingMode.HALF_UP, java.math.RoundingMode.HALF_EVEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int mod(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "Modulus ", " must be > 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int gcd(int arg0, int arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "a", "b"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, java.lang.Integer.numberOfTrailingZeros, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int checkedAdd(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNoOverflow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int checkedSubtract(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNoOverflow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int checkedMultiply(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNoOverflow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int checkedPow(int arg0, int arg1) {
        // Байткод инструкций: 120
        // Строковые константы: "exponent"
        // Числовые константы: -46340, 46340
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.MathPreconditions.checkNoOverflow, com.google.common.math.IntMath.checkedMultiply и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int saturatedAdd(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Ints.saturatedCast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int saturatedSubtract(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Ints.saturatedCast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int saturatedMultiply(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Ints.saturatedCast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int saturatedPow(int arg0, int arg1) {
        // Байткод инструкций: 131
        // Строковые константы: "exponent"
        // Числовые константы: 2147483647, 2147483647, 2147483647, -46340, 46340
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.IntMath.saturatedMultiply и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int factorial(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "n"
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative
        // Доступ к полям: com.google.common.math.IntMath.factorials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int binomial(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Строковые константы: "n", "k", "k (%s) > n (%s)"
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.base.Preconditions.checkArgument и другие...
        // Доступ к полям: com.google.common.math.IntMath.biggestBinomials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int mean(int arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isPrime(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.LongMath.isPrime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private IntMath() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
