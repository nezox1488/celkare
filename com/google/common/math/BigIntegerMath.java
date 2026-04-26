package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/BigIntegerMath.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BigIntegerMath {

    // ========== ПОЛЯ ==========
    static final int SQRT2_PRECOMPUTE_THRESHOLD = 256;
    static final java.math.BigInteger SQRT2_PRECOMPUTED_BITS;
    private static final double LN_10;
    private static final double LN_2;

    // ========== МЕТОДЫ ==========

    public static java.math.BigInteger ceilingPowerOfTwo(java.math.BigInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.BigIntegerMath.log2, java.math.BigInteger.setBit
        // Доступ к полям: java.math.BigInteger.ZERO, java.math.RoundingMode.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigInteger floorPowerOfTwo(java.math.BigInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.BigIntegerMath.log2, java.math.BigInteger.setBit
        // Доступ к полям: java.math.BigInteger.ZERO, java.math.RoundingMode.FLOOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isPowerOfTwo(java.math.BigInteger arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.math.BigInteger.signum, java.math.BigInteger.getLowestSetBit, java.math.BigInteger.bitLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int log2(java.math.BigInteger arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 86
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.math.MathPreconditions.checkPositive, java.math.BigInteger.bitLength, java.math.RoundingMode.ordinal, com.google.common.math.BigIntegerMath.isPowerOfTwo и другие...
        // Доступ к полям: com.google.common.math.BigIntegerMath$1.$SwitchMap$java$math$RoundingMode, com.google.common.math.BigIntegerMath.SQRT2_PRECOMPUTED_BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int log10(java.math.BigInteger arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 137
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkPositive, com.google.common.math.BigIntegerMath.fitsInLong, java.math.BigInteger.longValue, com.google.common.math.LongMath.log10, com.google.common.math.BigIntegerMath.log2 и другие...
        // Доступ к полям: java.math.RoundingMode.FLOOR, com.google.common.math.BigIntegerMath.LN_2, com.google.common.math.BigIntegerMath.LN_10, java.math.BigInteger.TEN, com.google.common.math.BigIntegerMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.math.BigInteger sqrt(java.math.BigInteger arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 88
        // Строковые константы: "x"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.math.BigIntegerMath.fitsInLong, java.math.BigInteger.longValue, com.google.common.math.LongMath.sqrt, java.math.BigInteger.valueOf и другие...
        // Доступ к полям: com.google.common.math.BigIntegerMath$1.$SwitchMap$java$math$RoundingMode, java.math.BigInteger.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.math.BigInteger sqrtFloor(java.math.BigInteger arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.google.common.math.BigIntegerMath.log2, com.google.common.math.BigIntegerMath.sqrtApproxWithDoubles, java.math.BigInteger.shiftRight, java.math.BigInteger.shiftLeft, java.math.BigInteger.divide и другие...
        // Доступ к полям: java.math.RoundingMode.FLOOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.math.BigInteger sqrtApproxWithDoubles(java.math.BigInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.DoubleUtils.bigToDouble, java.lang.Math.sqrt, com.google.common.math.DoubleMath.roundToBigInteger
        // Доступ к полям: java.math.RoundingMode.HALF_EVEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigInteger divide(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.RoundingMode arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.math.BigDecimal.<init>, java.math.BigDecimal.divide, java.math.BigDecimal.toBigIntegerExact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigInteger factorial(int arg0) {
        // Байткод инструкций: 146
        // Строковые константы: "n"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, java.math.BigInteger.valueOf, com.google.common.math.IntMath.log2, com.google.common.math.IntMath.divide, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.google.common.math.LongMath.factorials, java.math.RoundingMode.CEILING, java.math.RoundingMode.FLOOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.math.BigInteger listProduct(java.util.List arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.size, com.google.common.math.BigIntegerMath.listProduct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.math.BigInteger listProduct(java.util.List arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.List.get, java.math.BigInteger.multiply, com.google.common.math.BigIntegerMath.listProduct и другие...
        // Доступ к полям: java.math.BigInteger.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigInteger binomial(int arg0, int arg1) {
        // Байткод инструкций: 122
        // Строковые константы: "n", "k", "k (%s) > n (%s)"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, com.google.common.base.Preconditions.checkArgument, com.google.common.math.LongMath.binomial, java.math.BigInteger.valueOf, com.google.common.math.LongMath.log2 и другие...
        // Доступ к полям: com.google.common.math.LongMath.biggestBinomials, java.math.BigInteger.ONE, java.math.RoundingMode.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean fitsInLong(java.math.BigInteger arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.math.BigInteger.bitLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private BigIntegerMath() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
