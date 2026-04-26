package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/DecimalQuantity_DualStorageBCD.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DecimalQuantity_DualStorageBCD extends com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD {

    // ========== ПОЛЯ ==========
    private byte[] bcdBytes;
    private long bcdLong;
    private boolean usingBytes;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public int maxRepresentableDigits() {
        // Байткод инструкций: 2
        // Числовые константы: 2147483647
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public DecimalQuantity_DualStorageBCD() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setBcdToZero
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToLong
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToInt
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToDouble
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(java.math.BigInteger arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToBigInteger
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(java.math.BigDecimal arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToBigDecimal
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.copyFrom
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalQuantity_DualStorageBCD(java.lang.Number arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "Number is of an unsupported ty..."
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.<init>, java.lang.Number.longValue, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToLong, java.lang.Number.intValue, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setToInt и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.DecimalQuantity createCopy() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte getDigitPos(int arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 15
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void setDigitPos(int arg0, byte arg1) {
        // Байткод инструкций: 62
        // Числовые константы: 15, -1
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.switchStorage и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void shiftLeft(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.switchStorage, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void shiftRight(int arg0) {
        // Байткод инструкций: 61
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void popFromLeft(int arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setBcdToZero() {
        // Байткод инструкций: 29
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void readIntToBcd(int arg0) {
        // Байткод инструкций: 60
        // Числовые константы: 10
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void readLongToBcd(long arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 10000000000000000, 10, 10, 10, 10
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void readBigIntegerToBcd(java.math.BigInteger arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.math.BigInteger.signum, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity, java.math.BigInteger.divideAndRemainder, java.math.BigInteger.byteValue
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.$assertionsDisabled, java.math.BigInteger.TEN, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.math.BigDecimal bcdToBigDecimal() {
        // Байткод инструкций: 74
        // Числовые константы: 10, -2147483648
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.toNumberString, java.math.BigDecimal.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.isNegative, java.math.BigDecimal.negate, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.getDigitPos и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale, java.math.BigDecimal.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void compact() {
        // Байткод инструкций: 99
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setBcdToZero, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.shiftRight, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.switchStorage, java.lang.Long.numberOfTrailingZeros, java.lang.Long.numberOfLeadingZeros и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void switchStorage() {
        // Байткод инструкций: 80
        // Числовые константы: 15
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void copyBcdFrom(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.setBcdToZero, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String checkHealth() {
        // Байткод инструкций: 196
        // Строковые константы: "Value in bcdLong but we are in...", "Zero precision but we are in b...", "Precision exceeds length of by..." и еще 13
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.getDigitPos и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isUsingBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 44
        // Строковые константы: "<DecimalQuantity %d:%d %s %s%s...", "bytes", "long" и еще 2
        // Вызовы методов: java.lang.Integer.valueOf, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.isNegative, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.toNumberString, java.lang.String.format
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.lReqPos, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.rReqPos, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String toNumberString() {
        // Байткод инструкций: 54
        // Строковые константы: "E"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Long.toHexString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.usingBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdBytes, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.bcdLong, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
