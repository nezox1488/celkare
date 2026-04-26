package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules$FixedDecimal.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluralRules$FixedDecimal extends java.lang.Number implements java.lang.Comparable, com.ibm.icu.text.PluralRules$IFixedDecimal {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4756200506571685661;
    final double source;
    final int visibleDecimalDigitCount;
    final int visibleDecimalDigitCountWithoutTrailingZeros;
    final long decimalDigits;
    final long decimalDigitsWithoutTrailingZeros;
    final long integerValue;
    final boolean hasIntegerValue;
    final boolean isNegative;
    private final int baseFactor;
    static final long MAX = 1000000000000000000;
    private static final long MAX_INTEGER_PART = 1000000000;

    // ========== МЕТОДЫ ==========

    public double getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getVisibleDecimalDigitCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getVisibleDecimalDigitCountWithoutTrailingZeros() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCountWithoutTrailingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getDecimalDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getDecimalDigitsWithoutTrailingZeros() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigitsWithoutTrailingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getIntegerValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.integerValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isHasIntegerValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.hasIntegerValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNegative() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.isNegative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getBaseFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.baseFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public PluralRules$FixedDecimal(double arg0, int arg1, long arg2) {
        // Байткод инструкций: 101
        // Числовые константы: 1.0E18, 1000000000000000000, 10, 10, 10.0
        // Вызовы методов: java.lang.Number.<init>, java.lang.Math.pow и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.isNegative, com.ibm.icu.text.PluralRules$FixedDecimal.source, com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCount, com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits, com.ibm.icu.text.PluralRules$FixedDecimal.integerValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralRules$FixedDecimal(double arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.getFractionalDigits, com.ibm.icu.text.PluralRules$FixedDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getFractionalDigits(double arg0, int arg1) {
        // Байткод инструкций: 31
        // Числовые константы: 10.0
        // Вызовы методов: java.lang.Math.pow, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public PluralRules$FixedDecimal(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.decimals, com.ibm.icu.text.PluralRules$FixedDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralRules$FixedDecimal(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int decimals(double arg0) {
        // Байткод инструкций: 128
        // Строковые константы: "%1.15e"
        // Числовые константы: 1.0E9, 1000000.0, 1000000
        // Вызовы методов: java.lang.Double.isInfinite, java.lang.Double.isNaN, java.lang.Math.floor, java.lang.Double.valueOf, java.lang.String.format и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public PluralRules$FixedDecimal(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Double.parseDouble, com.ibm.icu.text.PluralRules$FixedDecimal.getVisibleFractionCount, com.ibm.icu.text.PluralRules$FixedDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getVisibleFractionCount(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.trim, java.lang.String.indexOf, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getPluralOperand(com.ibm.icu.text.PluralRules$Operand arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.PluralRules$Operand.ordinal
        // Доступ к полям: com.ibm.icu.text.PluralRules$2.$SwitchMap$com$ibm$icu$text$PluralRules$Operand, com.ibm.icu.text.PluralRules$FixedDecimal.source, com.ibm.icu.text.PluralRules$FixedDecimal.integerValue, com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits, com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigitsWithoutTrailingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static com.ibm.icu.text.PluralRules$Operand getOperand(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRules$Operand.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.text.PluralRules$FixedDecimal arg0) {
        // Байткод инструкций: 78
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.integerValue, com.ibm.icu.text.PluralRules$FixedDecimal.source, com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCount, com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 43
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.source, com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCount, com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Числовые константы: 37.0
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits, com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCount, com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "%.", "f"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Double.valueOf, java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT, com.ibm.icu.text.PluralRules$FixedDecimal.visibleDecimalDigitCount, com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasIntegerValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.hasIntegerValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int intValue() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.integerValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.integerValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float floatValue() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.isNegative, com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long getShiftedValue() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.integerValue, com.ibm.icu.text.PluralRules$FixedDecimal.baseFactor, com.ibm.icu.text.PluralRules$FixedDecimal.decimalDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.NotSerializableException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.NotSerializableException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isNaN() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Double.isNaN
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfinite() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Double.isInfinite
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(com.ibm.icu.text.PluralRules$FixedDecimal arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.baseFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
