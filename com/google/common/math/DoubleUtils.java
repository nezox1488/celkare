package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/DoubleUtils.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DoubleUtils {

    // ========== ПОЛЯ ==========
    static final long SIGNIFICAND_MASK = 4503599627370495;
    static final long EXPONENT_MASK = 9218868437227405312;
    static final long SIGN_MASK = -9223372036854775808;
    static final int SIGNIFICAND_BITS = 52;
    static final int EXPONENT_BIAS = 1023;
    static final long IMPLICIT_BIT = 4503599627370496;
    private static final long ONE_BITS;

    // ========== МЕТОДЫ ==========

    private DoubleUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static double nextDown(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Math.nextUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static long getSignificand(double arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "not a normal value"
        // Числовые константы: 4503599627370495, 4503599627370496
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.base.Preconditions.checkArgument, java.lang.Math.getExponent, java.lang.Double.doubleToRawLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean isFinite(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Math.getExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isNormal(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Math.getExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static double scaleNormalize(double arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 4503599627370495
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.lang.Double.longBitsToDouble
        // Доступ к полям: com.google.common.math.DoubleUtils.ONE_BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double bigToDouble(java.math.BigInteger arg0) {
        // Байткод инструкций: 100
        // Числовые константы: Infinity, 4503599627370495, -9223372036854775808
        // Вызовы методов: java.math.BigInteger.abs, java.math.BigInteger.bitLength, java.math.BigInteger.longValue, java.math.BigInteger.signum, java.math.BigInteger.shiftRight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double ensureNonNegative(double arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Double.isNaN, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
