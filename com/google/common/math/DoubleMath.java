package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/DoubleMath.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class DoubleMath {

    // ========== ПОЛЯ ==========
    private static final double MIN_INT_AS_DOUBLE = -2.147483648E9;
    private static final double MAX_INT_AS_DOUBLE = 2.147483647E9;
    private static final double MIN_LONG_AS_DOUBLE = -9.223372036854776E18;
    private static final double MAX_LONG_AS_DOUBLE_PLUS_ONE = 9.223372036854776E18;
    private static final double LN_2;
    static final int MAX_FACTORIAL = 170;
    static final double[] everySixteenthFactorial;

    // ========== МЕТОДЫ ==========

    static double roundIntermediate(double arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 126
        // Строковые константы: "input is infinite or NaN"
        // Числовые константы: 0.5, 0.5, 0.5
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, java.lang.ArithmeticException.<init>, java.math.RoundingMode.ordinal, com.google.common.math.DoubleMath.isMathematicalInteger, com.google.common.math.MathPreconditions.checkRoundingUnnecessary и другие...
        // Доступ к полям: com.google.common.math.DoubleMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static int roundToInt(double arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 27
        // Числовые константы: -2.147483649E9, 2.147483648E9
        // Вызовы методов: com.google.common.math.DoubleMath.roundIntermediate, com.google.common.math.MathPreconditions.checkInRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long roundToLong(double arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 29
        // Числовые константы: -9.223372036854776E18, 9.223372036854776E18
        // Вызовы методов: com.google.common.math.DoubleMath.roundIntermediate, com.google.common.math.MathPreconditions.checkInRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.math.BigInteger roundToBigInteger(double arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 55
        // Числовые константы: -9.223372036854776E18, 9.223372036854776E18
        // Вызовы методов: com.google.common.math.DoubleMath.roundIntermediate, java.math.BigInteger.valueOf, java.lang.Math.getExponent, com.google.common.math.DoubleUtils.getSignificand, java.math.BigInteger.shiftLeft и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isPowerOfTwo(double arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.math.DoubleUtils.getSignificand, com.google.common.math.LongMath.isPowerOfTwo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static double log2(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Math.log
        // Доступ к полям: com.google.common.math.DoubleMath.LN_2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static int log2(double arg0, java.math.RoundingMode arg1) {
        // Байткод инструкций: 124
        // Строковые константы: "x must be positive and finite"
        // Числовые константы: 4.503599627370496E15, 2.0
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.base.Preconditions.checkArgument, java.lang.Math.getExponent, com.google.common.math.DoubleUtils.isNormal, com.google.common.math.DoubleMath.log2 и другие...
        // Доступ к полям: com.google.common.math.DoubleMath$1.$SwitchMap$java$math$RoundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isMathematicalInteger(double arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.math.DoubleUtils.getSignificand, java.lang.Long.numberOfTrailingZeros, java.lang.Math.getExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static double factorial(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "n"
        // Числовые константы: Infinity
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative
        // Доступ к полям: com.google.common.math.DoubleMath.everySixteenthFactorial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static boolean fuzzyEquals(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "tolerance"
        // Вызовы методов: com.google.common.math.MathPreconditions.checkNonNegative, java.lang.Math.copySign, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int fuzzyCompare(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.math.DoubleMath.fuzzyEquals, java.lang.Double.isNaN, com.google.common.primitives.Booleans.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double mean(double[] arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Cannot take mean of 0 values"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.math.DoubleMath.checkFinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double mean(int[] arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Cannot take mean of 0 values"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double mean(long[] arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Cannot take mean of 0 values"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double mean(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.math.DoubleMath.mean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double mean(java.util.Iterator arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Cannot take mean of 0 values"
        // Вызовы методов: java.util.Iterator.hasNext, com.google.common.base.Preconditions.checkArgument, java.util.Iterator.next, java.lang.Number.doubleValue, com.google.common.math.DoubleMath.checkFinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double checkFinite(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private DoubleMath() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
