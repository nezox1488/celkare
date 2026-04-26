package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/RoundingUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RoundingUtils {

    // ========== ПОЛЯ ==========
    public static final int SECTION_LOWER = 1;
    public static final int SECTION_MIDPOINT = 2;
    public static final int SECTION_UPPER = 3;
    public static final java.math.RoundingMode DEFAULT_ROUNDING_MODE;
    public static final int MAX_INT_FRAC_SIG = 999;
    private static final java.math.MathContext[] MATH_CONTEXT_BY_ROUNDING_MODE_UNLIMITED;
    private static final java.math.MathContext[] MATH_CONTEXT_BY_ROUNDING_MODE_34_DIGITS;
    public static final java.math.MathContext DEFAULT_MATH_CONTEXT_UNLIMITED;
    public static final java.math.MathContext DEFAULT_MATH_CONTEXT_34_DIGITS;

    // ========== МЕТОДЫ ==========

    public RoundingUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean getRoundingDirection(boolean arg0, boolean arg1, int arg2, int arg3, java.lang.Object arg4) {
        // Байткод инструкций: 74
        // Строковые константы: "Rounding is required on "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean roundsAtMidpoint(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.math.MathContext getMathContextOrUnlimited(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMathContext, com.ibm.icu.impl.number.DecimalFormatProperties.getRoundingMode, java.math.RoundingMode.ordinal
        // Доступ к полям: java.math.RoundingMode.HALF_EVEN, com.ibm.icu.impl.number.RoundingUtils.MATH_CONTEXT_BY_ROUNDING_MODE_UNLIMITED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.MathContext getMathContextOr34Digits(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMathContext, com.ibm.icu.impl.number.DecimalFormatProperties.getRoundingMode, java.math.RoundingMode.ordinal
        // Доступ к полям: java.math.RoundingMode.HALF_EVEN, com.ibm.icu.impl.number.RoundingUtils.MATH_CONTEXT_BY_ROUNDING_MODE_34_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.MathContext mathContextUnlimited(java.math.RoundingMode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.math.RoundingMode.ordinal
        // Доступ к полям: com.ibm.icu.impl.number.RoundingUtils.MATH_CONTEXT_BY_ROUNDING_MODE_UNLIMITED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Scale scaleFromProperties(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.impl.number.RoundingUtils.getMathContextOr34Digits, com.ibm.icu.impl.number.DecimalFormatProperties.getMagnitudeMultiplier, com.ibm.icu.number.Scale.powerOfTen, com.ibm.icu.number.Scale.withMathContext, com.ibm.icu.impl.number.DecimalFormatProperties.getMultiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.StandardPlural getPluralSafe(com.ibm.icu.number.Precision arg0, com.ibm.icu.text.PluralRules arg1, com.ibm.icu.impl.number.DecimalQuantity arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.createCopy, com.ibm.icu.number.Precision.apply, com.ibm.icu.impl.number.DecimalQuantity.getStandardPlural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
