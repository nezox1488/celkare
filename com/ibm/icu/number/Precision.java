package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/Precision.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Precision implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    java.math.MathContext mathContext;
    static final com.ibm.icu.number.Precision$InfiniteRounderImpl NONE;
    static final com.ibm.icu.number.Precision$FractionRounderImpl FIXED_FRAC_0;
    static final com.ibm.icu.number.Precision$FractionRounderImpl FIXED_FRAC_2;
    static final com.ibm.icu.number.Precision$FractionRounderImpl DEFAULT_MAX_FRAC_6;
    static final com.ibm.icu.number.Precision$SignificantRounderImpl FIXED_SIG_2;
    static final com.ibm.icu.number.Precision$SignificantRounderImpl FIXED_SIG_3;
    static final com.ibm.icu.number.Precision$SignificantRounderImpl RANGE_SIG_2_3;
    static final com.ibm.icu.number.Precision$FracSigRounderImpl COMPACT_STRATEGY;
    static final com.ibm.icu.number.Precision$IncrementFiveRounderImpl NICKEL;
    static final com.ibm.icu.number.Precision$CurrencyRounderImpl MONETARY_STANDARD;
    static final com.ibm.icu.number.Precision$CurrencyRounderImpl MONETARY_CASH;
    static final com.ibm.icu.number.Precision$PassThroughRounderImpl PASS_THROUGH;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Precision() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.RoundingUtils.DEFAULT_MATH_CONTEXT_UNLIMITED, com.ibm.icu.number.Precision.mathContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.number.Precision unlimited() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.number.Precision.constructInfinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.FractionPrecision integer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.Precision.constructFraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.FractionPrecision fixedFraction(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Fraction length must be betwee..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructFraction, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.FractionPrecision minFraction(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Fraction length must be betwee..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructFraction, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.FractionPrecision maxFraction(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Fraction length must be betwee..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructFraction, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.FractionPrecision minMaxFraction(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Fraction length must be betwee..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructFraction, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Precision fixedSignificantDigits(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Significant digits must be bet..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructSignificant, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Precision minSignificantDigits(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Significant digits must be bet..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructSignificant, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Precision maxSignificantDigits(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Significant digits must be bet..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructSignificant, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Precision minMaxSignificantDigits(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Significant digits must be bet..."
        // Вызовы методов: com.ibm.icu.number.Precision.constructSignificant, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.Precision increment(java.math.BigDecimal arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Rounding increment must be pos..."
        // Вызовы методов: java.math.BigDecimal.compareTo, com.ibm.icu.number.Precision.constructIncrement, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: java.math.BigDecimal.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.CurrencyPrecision currency(com.ibm.icu.util.Currency$CurrencyUsage arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "CurrencyUsage must be non-null"
        // Вызовы методов: com.ibm.icu.number.Precision.constructCurrency, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.Precision withMode(java.math.MathContext arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.math.MathContext.equals, com.ibm.icu.number.Precision.clone
        // Доступ к полям: com.ibm.icu.number.Precision.mathContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void apply(com.ibm.icu.impl.number.DecimalQuantity arg0);

    static com.ibm.icu.number.Precision constructInfinite() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.number.Precision.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.FractionPrecision constructFraction(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.number.Precision$FractionRounderImpl.<init>
        // Доступ к полям: com.ibm.icu.number.Precision.FIXED_FRAC_0, com.ibm.icu.number.Precision.FIXED_FRAC_2, com.ibm.icu.number.Precision.DEFAULT_MAX_FRAC_6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.Precision constructSignificant(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.number.Precision$SignificantRounderImpl.<init>
        // Доступ к полям: com.ibm.icu.number.Precision.FIXED_SIG_2, com.ibm.icu.number.Precision.FIXED_SIG_3, com.ibm.icu.number.Precision.RANGE_SIG_2_3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.Precision constructFractionSignificant(com.ibm.icu.number.FractionPrecision arg0, int arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.number.Precision$FracSigRounderImpl.<init>, com.ibm.icu.number.Precision.withMode
        // Доступ к полям: com.ibm.icu.number.Precision.$assertionsDisabled, com.ibm.icu.number.Precision$FractionRounderImpl.minFrac, com.ibm.icu.number.Precision$FractionRounderImpl.maxFrac, com.ibm.icu.number.Precision.COMPACT_STRATEGY, com.ibm.icu.number.Precision$FractionRounderImpl.mathContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.Precision constructIncrement(java.math.BigDecimal arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.math.BigDecimal.equals, java.math.BigDecimal.stripTrailingZeros, java.math.BigDecimal.precision, java.math.BigDecimal.scale, java.math.BigDecimal.unscaledValue и другие...
        // Доступ к полям: com.ibm.icu.number.Precision.NICKEL, com.ibm.icu.number.Precision$IncrementFiveRounderImpl.increment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.CurrencyPrecision constructCurrency(com.ibm.icu.util.Currency$CurrencyUsage arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyUsage.STANDARD, com.ibm.icu.number.Precision.MONETARY_STANDARD, com.ibm.icu.util.Currency$CurrencyUsage.CASH, com.ibm.icu.number.Precision.MONETARY_CASH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.Precision constructFromCurrency(com.ibm.icu.number.CurrencyPrecision arg0, com.ibm.icu.util.Currency arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.Currency.getRoundingIncrement, java.math.BigDecimal.valueOf, com.ibm.icu.number.Precision.constructIncrement, com.ibm.icu.util.Currency.getDefaultFractionDigits
        // Доступ к полям: com.ibm.icu.number.Precision.$assertionsDisabled, com.ibm.icu.number.Precision$CurrencyRounderImpl.usage, com.ibm.icu.number.Precision$CurrencyRounderImpl.mathContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.number.Precision constructPassThrough() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.number.Precision.PASS_THROUGH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.number.Precision withLocaleData(com.ibm.icu.util.Currency arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.number.CurrencyPrecision.withCurrency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int chooseMultiplierAndApply(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.number.MultiplierProducer arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.isZeroish, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity.getMagnitude, com.ibm.icu.impl.number.MultiplierProducer.getMultiplier, com.ibm.icu.impl.number.DecimalQuantity.adjustMagnitude и другие...
        // Доступ к полям: com.ibm.icu.number.Precision.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getRoundingMagnitudeFraction(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -2147483648
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getRoundingMagnitudeSignificant(com.ibm.icu.impl.number.DecimalQuantity arg0, int arg1) {
        // Байткод инструкций: 22
        // Числовые константы: -2147483648
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.isZeroish, com.ibm.icu.impl.number.DecimalQuantity.getMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getDisplayMagnitudeFraction(int arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 2147483647
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getDisplayMagnitudeSignificant(com.ibm.icu.impl.number.DecimalQuantity arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.isZeroish, com.ibm.icu.impl.number.DecimalQuantity.getMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.number.Precision.getRoundingMagnitudeFraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.number.Precision.getDisplayMagnitudeFraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(com.ibm.icu.impl.number.DecimalQuantity arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.Precision.getRoundingMagnitudeSignificant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.ibm.icu.impl.number.DecimalQuantity arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.Precision.getDisplayMagnitudeSignificant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
