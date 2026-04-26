package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/Scale.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Scale {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.number.Scale DEFAULT;
    private static final com.ibm.icu.number.Scale HUNDRED;
    private static final com.ibm.icu.number.Scale THOUSAND;
    private static final java.math.BigDecimal BIG_DECIMAL_100;
    private static final java.math.BigDecimal BIG_DECIMAL_1000;
    final int magnitude;
    final java.math.BigDecimal arbitrary;
    final java.math.BigDecimal reciprocal;
    final java.math.MathContext field3;

    // ========== МЕТОДЫ ==========

    private Scale(int arg0, java.math.BigDecimal arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.Scale.<init>
        // Доступ к полям: com.ibm.icu.impl.number.RoundingUtils.DEFAULT_MATH_CONTEXT_34_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Scale(int arg0, java.math.BigDecimal arg1, java.math.MathContext arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.<init>, java.math.BigDecimal.compareTo, java.math.BigDecimal.stripTrailingZeros, java.math.BigDecimal.precision, java.math.BigDecimal.unscaledValue и другие...
        // Доступ к полям: java.math.BigDecimal.ZERO, java.math.BigInteger.ONE, com.ibm.icu.number.Scale.magnitude, com.ibm.icu.number.Scale.arbitrary, com.ibm.icu.number.Scale.mc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.number.Scale none() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.number.Scale.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Scale powerOfTen(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.number.Scale.<init>
        // Доступ к полям: com.ibm.icu.number.Scale.DEFAULT, com.ibm.icu.number.Scale.HUNDRED, com.ibm.icu.number.Scale.THOUSAND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Scale byBigDecimal(java.math.BigDecimal arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.math.BigDecimal.compareTo, com.ibm.icu.number.Scale.<init>
        // Доступ к полям: java.math.BigDecimal.ONE, com.ibm.icu.number.Scale.DEFAULT, com.ibm.icu.number.Scale.BIG_DECIMAL_100, com.ibm.icu.number.Scale.HUNDRED, com.ibm.icu.number.Scale.BIG_DECIMAL_1000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Scale byDouble(double arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 100.0, 1000.0
        // Вызовы методов: java.math.BigDecimal.valueOf, com.ibm.icu.number.Scale.<init>
        // Доступ к полям: com.ibm.icu.number.Scale.DEFAULT, com.ibm.icu.number.Scale.HUNDRED, com.ibm.icu.number.Scale.THOUSAND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Scale byDoubleAndPowerOfTen(double arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.math.BigDecimal.valueOf, com.ibm.icu.number.Scale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isValid() {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.number.Scale.magnitude, com.ibm.icu.number.Scale.arbitrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.number.Scale withMathContext(java.math.MathContext arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.math.MathContext.equals, com.ibm.icu.number.Scale.<init>
        // Доступ к полям: com.ibm.icu.number.Scale.mc, com.ibm.icu.number.Scale.magnitude, com.ibm.icu.number.Scale.arbitrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void applyTo(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.adjustMagnitude, com.ibm.icu.impl.number.DecimalQuantity.multiplyBy
        // Доступ к полям: com.ibm.icu.number.Scale.magnitude, com.ibm.icu.number.Scale.arbitrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyReciprocalTo(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.adjustMagnitude, com.ibm.icu.impl.number.DecimalQuantity.multiplyBy, com.ibm.icu.impl.number.DecimalQuantity.getMagnitude, java.math.MathContext.getPrecision, com.ibm.icu.impl.number.DecimalQuantity.roundToMagnitude
        // Доступ к полям: com.ibm.icu.number.Scale.magnitude, com.ibm.icu.number.Scale.reciprocal, com.ibm.icu.number.Scale.mc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
