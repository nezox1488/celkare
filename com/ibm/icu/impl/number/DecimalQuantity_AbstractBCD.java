package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/DecimalQuantity_AbstractBCD.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class DecimalQuantity_AbstractBCD implements com.ibm.icu.impl.number.DecimalQuantity {

    // ========== ПОЛЯ ==========
    protected int scale;
    protected int precision;
    protected byte flags;
    protected static final int NEGATIVE_FLAG = 1;
    protected static final int INFINITY_FLAG = 2;
    protected static final int NAN_FLAG = 4;
    protected double origDouble;
    protected int origDelta;
    protected boolean isApproximate;
    protected int lReqPos;
    protected int rReqPos;
    private static final double[] DOUBLE_MULTIPLIERS;
    public boolean explicitExactDouble;
    static final byte[] INT64_BCD;
    private static final int SECTION_LOWER_EDGE = -1;
    private static final int SECTION_UPPER_EDGE = -2;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DecimalQuantity_AbstractBCD() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.explicitExactDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void copyFrom(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.copyBcdFrom
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD clear() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMinInteger(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMinFraction(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyMaxInteger(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getMagnitude, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.popFromLeft, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.compact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getPositionFingerprint() {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void roundToIncrement(java.math.BigDecimal arg0, java.math.MathContext arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.math.BigDecimal.stripTrailingZeros, java.math.BigDecimal.precision, java.math.BigDecimal.unscaledValue, java.math.BigInteger.intValue, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void multiplyBy(java.math.BigDecimal arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isZeroish, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.toBigDecimal, java.math.BigDecimal.multiply, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setToBigDecimal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void negate() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMagnitude() throws java.lang.ArithmeticException {
        // Байткод инструкций: 17
        // Строковые константы: "Magnitude is not well-defined ..."
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void adjustMagnitude(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.Utility.addExact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.StandardPlural getStandardPlural(com.ibm.icu.text.PluralRules arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.PluralRules.select, com.ibm.icu.impl.StandardPlural.orOtherFromString
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getPluralOperand(com.ibm.icu.text.PluralRules$Operand arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.PluralRules$Operand.ordinal, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNegative, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.toLong, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.toFractionLong и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD$1.$SwitchMap$com$ibm$icu$text$PluralRules$Operand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void populateUFieldPosition(java.text.FieldPosition arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getPluralOperand, com.ibm.icu.text.UFieldPosition.setFractionDigits
        // Доступ к полям: com.ibm.icu.text.PluralRules$Operand.v, com.ibm.icu.text.PluralRules$Operand.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getUpperDisplayMagnitude() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLowerDisplayMagnitude() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getDigit(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigitPos
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int fractionCount() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getLowerDisplayMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int fractionCountWithoutTrailingZeros() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isNegative() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int signum() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNegative, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isZeroish, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isInfinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isInfinite() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNaN() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isZeroish() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setToInt(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToInt, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.compact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _setToInt(int arg0) {
        // Байткод инструкций: 15
        // Числовые константы: -2147483648
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readLongToBcd, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readIntToBcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToLong(long arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToLong, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.compact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _setToLong(long arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -9223372036854775808, 2147483647
        // Вызовы методов: java.math.BigInteger.valueOf, java.math.BigInteger.negate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readBigIntegerToBcd, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readIntToBcd, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readLongToBcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToBigInteger(java.math.BigInteger arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, java.math.BigInteger.signum, java.math.BigInteger.negate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToBigInteger, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.compact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _setToBigInteger(java.math.BigInteger arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.math.BigInteger.bitLength, java.math.BigInteger.intValue, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readIntToBcd, java.math.BigInteger.longValue, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.readLongToBcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToDouble(double arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, java.lang.Double.doubleToRawLongBits, java.lang.Double.isNaN, java.lang.Double.isInfinite, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToDoubleFast и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _setToDoubleFast(double arg0) {
        // Байткод инструкций: 106
        // Числовые константы: 9218868437227405312, 3.32192809489, 1.0E22, 1.0E22
        // Вызовы методов: java.lang.Double.doubleToLongBits, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToLong, java.lang.Math.round и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDouble, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDelta, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.DOUBLE_MULTIPLIERS, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void convertToAccurateDouble() {
        // Байткод инструкций: 206
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, java.lang.Double.toString, java.lang.String.indexOf, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDouble, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDelta, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.explicitExactDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToBigDecimal(java.math.BigDecimal arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setBcdToZero, java.math.BigDecimal.signum, java.math.BigDecimal.negate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToBigDecimal, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.compact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _setToBigDecimal(java.math.BigDecimal arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.math.BigDecimal.scale, java.math.BigDecimal.scaleByPowerOfTen, java.math.BigDecimal.toBigInteger, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD._setToBigInteger
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long toLong(boolean arg0) {
        // Байткод инструкций: 58
        // Числовые константы: 10
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.fitsInLong, java.lang.AssertionError.<init>, java.lang.Math.min, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigitPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNegative и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long toFractionLong(boolean arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 1.0E17, 10, 10, 10
        // Вызовы методов: java.lang.Math.min, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigitPos и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean fitsInLong() {
        // Байткод инструкций: 72
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isInfinite, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNaN, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isZeroish, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getMagnitude, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigit и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.INT64_BCD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double toDouble() {
        // Байткод инструкций: 41
        // Числовые константы: NaN, -Infinity, Infinity
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNaN, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isInfinite, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNegative, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.math.BigDecimal toBigDecimal() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.convertToAccurateDouble, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.bcdToBigDecimal
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int safeSubtract(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Числовые константы: 2147483647, -2147483648
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void truncate() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.shiftRight, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.compact
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roundToNickel(int arg0, java.math.MathContext arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.roundToMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roundToMagnitude(int arg0, java.math.MathContext arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.roundToMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void roundToMagnitude(int arg0, java.math.MathContext arg1, boolean arg2) {
        // Байткод инструкций: 508
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.safeSubtract, java.math.MathContext.getPrecision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigitPos, java.lang.Math.max, java.math.MathContext.getRoundingMode и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDouble, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.origDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roundToInfinity() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.convertToAccurateDouble
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendDigit(byte arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.shiftLeft, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.setDigitPos и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toPlainString() {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNegative, java.lang.StringBuilder.append, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getMagnitude, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getUpperDisplayMagnitude и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toScientificString() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.toScientificString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toScientificString(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 138
        // Строковые константы: "0E+0", "-2147483648"
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isNegative, java.lang.StringBuilder.append, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigitPos, java.lang.StringBuilder.length и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.$assertionsDisabled, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.isApproximate, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getUpperDisplayMagnitude, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getLowerDisplayMagnitude, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.getDigit и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.scale, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.precision, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.flags, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.lReqPos, com.ibm.icu.impl.number.DecimalQuantity_AbstractBCD.rReqPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract byte getDigitPos(int arg0);

    protected abstract void setDigitPos(int arg0, byte arg1);

    protected abstract void shiftLeft(int arg0);

    protected abstract void shiftRight(int arg0);

    protected abstract void popFromLeft(int arg0);

    protected abstract void setBcdToZero();

    protected abstract void readIntToBcd(int arg0);

    protected abstract void readLongToBcd(long arg0);

    protected abstract void readBigIntegerToBcd(java.math.BigInteger arg0);

    protected abstract java.math.BigDecimal bcdToBigDecimal();

    protected abstract void copyBcdFrom(com.ibm.icu.impl.number.DecimalQuantity arg0);

    protected abstract void compact();

}
