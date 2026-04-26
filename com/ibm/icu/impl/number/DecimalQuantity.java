package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/DecimalQuantity.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface DecimalQuantity implements com.ibm.icu.text.PluralRules$IFixedDecimal {

    // ========== МЕТОДЫ ==========

    public abstract void setMinInteger(int arg0);

    public abstract void setMinFraction(int arg0);

    public abstract void applyMaxInteger(int arg0);

    public abstract void roundToIncrement(java.math.BigDecimal arg0, java.math.MathContext arg1);

    public abstract void roundToNickel(int arg0, java.math.MathContext arg1);

    public abstract void roundToMagnitude(int arg0, java.math.MathContext arg1);

    public abstract void roundToInfinity();

    public abstract void multiplyBy(java.math.BigDecimal arg0);

    public abstract void negate();

    public abstract void adjustMagnitude(int arg0);

    public abstract int getMagnitude() throws java.lang.ArithmeticException;

    public abstract boolean isZeroish();

    public abstract boolean isNegative();

    public abstract int signum();

    public abstract boolean isInfinite();

    public abstract boolean isNaN();

    public abstract double toDouble();

    public abstract java.math.BigDecimal toBigDecimal();

    public abstract void setToBigDecimal(java.math.BigDecimal arg0);

    public abstract int maxRepresentableDigits();

    public abstract com.ibm.icu.impl.StandardPlural getStandardPlural(com.ibm.icu.text.PluralRules arg0);

    public abstract byte getDigit(int arg0);

    public abstract int getUpperDisplayMagnitude();

    public abstract int getLowerDisplayMagnitude();

    public abstract java.lang.String toPlainString();

    public abstract com.ibm.icu.impl.number.DecimalQuantity createCopy();

    public abstract void copyFrom(com.ibm.icu.impl.number.DecimalQuantity arg0);

    public abstract long getPositionFingerprint();

    public abstract void populateUFieldPosition(java.text.FieldPosition arg0);

}
