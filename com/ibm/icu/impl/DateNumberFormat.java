package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/DateNumberFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DateNumberFormat extends com.ibm.icu.text.NumberFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6315692826916346953;
    private char[] digits;
    private char zeroDigit;
    private char minusSign;
    private boolean positiveOnly;
    private static final int DECIMAL_BUF_SIZE = 20;
    private transient char[] decimalBuf;
    private static com.ibm.icu.impl.SimpleCache CACHE;
    private int maxIntDigits;
    private int minIntDigits;
    private static final long PARSE_THRESHOLD = 922337203685477579;

    // ========== МЕТОДЫ ==========

    public DateNumberFormat(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "DateNumberFormat does not supp..."
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, java.lang.String.length, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.DateNumberFormat.initialize
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.positiveOnly, com.ibm.icu.impl.DateNumberFormat.decimalBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateNumberFormat(com.ibm.icu.util.ULocale arg0, char arg1, java.lang.String arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, com.ibm.icu.impl.DateNumberFormat.initialize
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.positiveOnly, com.ibm.icu.impl.DateNumberFormat.decimalBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initialize(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 102
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "NumberElements/", "/symbols/minusSign" и еще 4
        // Вызовы методов: com.ibm.icu.impl.SimpleCache.get, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.CACHE, com.ibm.icu.impl.DateNumberFormat.digits, com.ibm.icu.impl.DateNumberFormat.zeroDigit, com.ibm.icu.impl.DateNumberFormat.minusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaximumIntegerDigits(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.maxIntDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaximumIntegerDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.maxIntDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMinimumIntegerDigits(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.minIntDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMinimumIntegerDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.minIntDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setParsePositiveOnly(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.positiveOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getZeroDigit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.zeroDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setZeroDigit(char arg0) {
        // Байткод инструкций: 34
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.zeroDigit, com.ibm.icu.impl.DateNumberFormat.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char[] getDigits() {
        // Байткод инструкций: 5
        // Вызовы методов: [C.clone
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(double arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "StringBuffer format(double, St..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 109
        // Вызовы методов: java.lang.StringBuffer.append, java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.getField, java.text.FieldPosition.setEndIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.minusSign, com.ibm.icu.impl.DateNumberFormat.decimalBuf, com.ibm.icu.impl.DateNumberFormat.maxIntDigits, com.ibm.icu.impl.DateNumberFormat.digits, com.ibm.icu.impl.DateNumberFormat.minIntDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.math.BigInteger arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "StringBuffer format(BigInteger..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "StringBuffer format(BigDecimal..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(com.ibm.icu.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "StringBuffer format(BigDecimal..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 127
        // Числовые константы: 922337203685477579, 10, -1
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.lang.UCharacter.digit, java.lang.Long.valueOf и другие...
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.minusSign, com.ibm.icu.impl.DateNumberFormat.positiveOnly, com.ibm.icu.impl.DateNumberFormat.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.NumberFormat.equals, java.util.Arrays.equals
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.maxIntDigits, com.ibm.icu.impl.DateNumberFormat.minIntDigits, com.ibm.icu.impl.DateNumberFormat.minusSign, com.ibm.icu.impl.DateNumberFormat.positiveOnly, com.ibm.icu.impl.DateNumberFormat.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.NumberFormat.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.impl.DateNumberFormat.setZeroDigit
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.digits, com.ibm.icu.impl.DateNumberFormat.zeroDigit, com.ibm.icu.impl.DateNumberFormat.decimalBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone, [C.clone
        // Доступ к полям: com.ibm.icu.impl.DateNumberFormat.digits, com.ibm.icu.impl.DateNumberFormat.decimalBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
