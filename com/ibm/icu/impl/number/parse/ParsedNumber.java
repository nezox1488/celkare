package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/ParsedNumber.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ParsedNumber {

    // ========== ПОЛЯ ==========
    public com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD quantity;
    public int charEnd;
    public int flags;
    public java.lang.String prefix;
    public java.lang.String suffix;
    public java.lang.String currencyCode;
    public static final int FLAG_NEGATIVE = 1;
    public static final int FLAG_PERCENT = 2;
    public static final int FLAG_PERMILLE = 4;
    public static final int FLAG_HAS_EXPONENT = 8;
    public static final int FLAG_HAS_DECIMAL_SEPARATOR = 32;
    public static final int FLAG_NAN = 64;
    public static final int FLAG_INFINITY = 128;
    public static final int FLAG_FAIL = 256;
    public static final java.util.Comparator COMPARATOR;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ParsedNumber() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.parse.ParsedNumber.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 19
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.quantity, com.ibm.icu.impl.number.parse.ParsedNumber.charEnd, com.ibm.icu.impl.number.parse.ParsedNumber.flags, com.ibm.icu.impl.number.parse.ParsedNumber.prefix, com.ibm.icu.impl.number.parse.ParsedNumber.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void copyFrom(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.createCopy
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.quantity, com.ibm.icu.impl.number.parse.ParsedNumber.charEnd, com.ibm.icu.impl.number.parse.ParsedNumber.flags, com.ibm.icu.impl.number.parse.ParsedNumber.prefix, com.ibm.icu.impl.number.parse.ParsedNumber.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCharsConsumed(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getOffset
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.charEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void postProcess() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.negate
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.quantity, com.ibm.icu.impl.number.parse.ParsedNumber.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean success() {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.charEnd, com.ibm.icu.impl.number.parse.ParsedNumber.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean seenNumber() {
        // Байткод инструкций: 22
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.quantity, com.ibm.icu.impl.number.parse.ParsedNumber.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Number getNumber() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.getNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number getNumber(int arg0) {
        // Байткод инструкций: 109
        // Числовые константы: NaN, -Infinity, Infinity, -0.0
        // Вызовы методов: java.lang.Double.valueOf, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.isZeroish, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.isNegative, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.fitsInLong и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.flags, com.ibm.icu.impl.number.parse.ParsedNumber.$assertionsDisabled, com.ibm.icu.impl.number.parse.ParsedNumber.quantity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isBetterThan(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
