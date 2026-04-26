package com.ibm.icu.math;

// Декомпилировано с демаппингом из: com/ibm/icu/math/BigDecimal.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BigDecimal extends java.lang.Number implements java.io.Serializable, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.math.BigDecimal ZERO;
    public static final com.ibm.icu.math.BigDecimal ONE;
    public static final com.ibm.icu.math.BigDecimal TEN;
    public static final int ROUND_CEILING = 2;
    public static final int ROUND_DOWN = 1;
    public static final int ROUND_FLOOR = 3;
    public static final int ROUND_HALF_DOWN = 5;
    public static final int ROUND_HALF_EVEN = 6;
    public static final int ROUND_HALF_UP = 4;
    public static final int ROUND_UNNECESSARY = 7;
    public static final int ROUND_UP = 0;
    private static final byte ispos = 1;
    private static final byte iszero = 0;
    private static final byte isneg = -1;
    private static final int MinExp = -999999999;
    private static final int MaxExp = 999999999;
    private static final int MinArg = -999999999;
    private static final int MaxArg = 999999999;
    private static final com.ibm.icu.math.MathContext plainMC;
    private static final long serialVersionUID = 8245355804974198832;
    private static byte[] bytecar;
    private static byte[] bytedig;
    private byte ind;
    private byte form;
    private byte[] mant;
    private int exp;

    // ========== МЕТОДЫ ==========

    public BigDecimal(java.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.math.BigDecimal.toString, com.ibm.icu.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(java.math.BigInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.math.BigInteger.toString, com.ibm.icu.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(java.math.BigInteger arg0, int arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Negative scale: "
        // Вызовы методов: java.math.BigInteger.toString, com.ibm.icu.math.BigDecimal.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(char[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 491
        // Числовые константы: -999999999, 999999999
        // Вызовы методов: java.lang.Number.<init>, com.ibm.icu.math.BigDecimal.bad, com.ibm.icu.lang.UCharacter.isDigit, com.ibm.icu.lang.UCharacter.digit и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.math.BigDecimal.<init>, java.math.BigDecimal.toString, com.ibm.icu.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(int arg0) {
        // Байткод инструкций: 143
        // Вызовы методов: java.lang.Number.<init> и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.ZERO, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(long arg0) {
        // Байткод инструкций: 88
        // Числовые константы: 10, 10, 10
        // Вызовы методов: java.lang.Number.<init> и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BigDecimal(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.toCharArray, java.lang.String.length, com.ibm.icu.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private BigDecimal() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Number.<init>
        // Доступ к полям: com.ibm.icu.math.BigDecimal.form
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.math.BigDecimal abs() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.abs
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal abs(com.ibm.icu.math.MathContext arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.math.BigDecimal.negate, com.ibm.icu.math.BigDecimal.plus
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal add(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.add
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal add(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 473
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.plus, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.round, com.ibm.icu.math.BigDecimal.<init> и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.MathContext.form, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.compareTo
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 151
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.add и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.math.BigDecimal divide(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.dodivide
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal divide(com.ibm.icu.math.BigDecimal arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.math.MathContext.<init>, com.ibm.icu.math.BigDecimal.dodivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal divide(com.ibm.icu.math.BigDecimal arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "Negative scale: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>, com.ibm.icu.math.MathContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal divide(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.dodivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal divideInteger(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.dodivide
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal divideInteger(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.dodivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal max(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.max
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal max(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.math.BigDecimal.compareTo, com.ibm.icu.math.BigDecimal.plus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal min(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.min
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal min(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.math.BigDecimal.compareTo, com.ibm.icu.math.BigDecimal.plus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal multiply(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.multiply
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal multiply(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 191
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.round, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.byteaddsub и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.ind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal negate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.negate
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal negate(com.ibm.icu.math.MathContext arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.finish
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.ind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal plus() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.plus
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal plus(com.ibm.icu.math.MathContext arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.finish
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.MathContext.form, com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal pow(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.pow
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal pow(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 170
        // Строковые константы: "Negative power: ", "Too many digits: "
        // Числовые константы: -999999999, 999999999
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.intcheck, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal remainder(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.dodivide
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal remainder(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.dodivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal subtract(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.subtract
        // Доступ к полям: com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal subtract(com.ibm.icu.math.BigDecimal arg0, com.ibm.icu.math.MathContext arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.add
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.ind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte byteValueExact() {
        // Байткод инструкций: 38
        // Строковые константы: "Conversion overflow: "
        // Вызовы методов: com.ibm.icu.math.BigDecimal.intValueExact, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double doubleValue() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.toString, java.lang.Double.valueOf, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 128
        // Вызовы методов: com.ibm.icu.math.BigDecimal.layout и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.form
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float floatValue() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.toString, java.lang.Float.valueOf, java.lang.Float.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String format(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.math.BigDecimal.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 557
        // Строковые константы: "format", "format", "format" и еще 6
        // Числовые константы: -999999999
        // Вызовы методов: java.lang.String.valueOf, com.ibm.icu.math.BigDecimal.badarg, com.ibm.icu.math.MathContext.<init>, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.extend и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.toString, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int intValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.toBigInteger, java.math.BigInteger.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int intValueExact() {
        // Байткод инструкций: 165
        // Строковые константы: "Decimal part non-zero: ", "Conversion overflow: ", "Conversion overflow: "
        // Числовые константы: 1000000000, -2147483648
        // Вызовы методов: com.ibm.icu.math.BigDecimal.allzero, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.toBigInteger, java.math.BigInteger.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long longValueExact() {
        // Байткод инструкций: 182
        // Строковые константы: "Decimal part non-zero: ", "Conversion overflow: ", "Conversion overflow: "
        // Числовые константы: 10, 1000000000000000000, -9223372036854775808
        // Вызовы методов: com.ibm.icu.math.BigDecimal.allzero, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.ibm.icu.math.BigDecimal movePointLeft(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.finish
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal movePointRight(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.finish
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.plainMC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int scale() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.math.BigDecimal setScale(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.setScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.math.BigDecimal setScale(int arg0, int arg1) {
        // Байткод инструкций: 107
        // Строковые константы: "Negative scale: "
        // Вызовы методов: com.ibm.icu.math.BigDecimal.scale, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.extend, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short shortValueExact() {
        // Байткод инструкций: 38
        // Строковые константы: "Conversion overflow: "
        // Вызовы методов: com.ibm.icu.math.BigDecimal.intValueExact, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int signum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.math.BigDecimal toBigDecimal() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.math.BigDecimal.unscaledValue, com.ibm.icu.math.BigDecimal.scale, java.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger toBigInteger() {
        // Байткод инструкций: 89
        // Вызовы методов: com.ibm.icu.math.BigDecimal.clone, java.lang.System.arraycopy, com.ibm.icu.math.BigDecimal.layout, java.lang.String.<init>, java.math.BigInteger.<init> и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger toBigIntegerExact() {
        // Байткод инструкций: 30
        // Строковые константы: "Decimal part non-zero: "
        // Вызовы методов: com.ibm.icu.math.BigDecimal.allzero, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] toCharArray() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.math.BigDecimal.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.math.BigDecimal.layout, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger unscaledValue() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.toBigInteger
        // Доступ к полям: com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal valueOf(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Double.<init>, java.lang.Double.toString, com.ibm.icu.math.BigDecimal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal valueOf(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.math.BigDecimal.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal valueOf(long arg0, int arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "Negative scale: "
        // Числовые константы: 10
        // Вызовы методов: com.ibm.icu.math.BigDecimal.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.NumberFormatException.<init> и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ZERO, com.ibm.icu.math.BigDecimal.ONE, com.ibm.icu.math.BigDecimal.TEN, com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char[] layout() {
        // Байткод инструкций: 400
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.getChars, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.exp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int intcheck(int arg0, int arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Conversion overflow: "
        // Вызовы методов: com.ibm.icu.math.BigDecimal.intValueExact, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.math.BigDecimal dodivide(char arg0, com.ibm.icu.math.BigDecimal arg1, com.ibm.icu.math.MathContext arg2, int arg3) {
        // Байткод инструкций: 732
        // Строковые константы: "Divide by 0", "Integer overflow"
        // Вызовы методов: com.ibm.icu.math.BigDecimal.checkdigits, java.lang.ArithmeticException.<init>, com.ibm.icu.math.BigDecimal.setScale, com.ibm.icu.math.BigDecimal.clone, com.ibm.icu.math.BigDecimal.round и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.MathContext.form, com.ibm.icu.math.BigDecimal.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void bad(char[] arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Not a number: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString, java.lang.NumberFormatException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void badarg(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 20
        // Строковые константы: "Bad argument ", " to ", ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final byte[] extend(byte[] arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final byte[] byteaddsub(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 220
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.bytedig, com.ibm.icu.math.BigDecimal.bytecar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final byte[] diginit() {
        // Байткод инструкций: 61
        // Доступ к полям: com.ibm.icu.math.BigDecimal.bytecar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.math.BigDecimal clone(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.math.BigDecimal.<init>
        // Доступ к полям: com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.form, com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkdigits(com.ibm.icu.math.BigDecimal arg0, int arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Too many digits: ", "Too many digits: "
        // Вызовы методов: com.ibm.icu.math.BigDecimal.allzero, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.math.BigDecimal.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.mant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.math.BigDecimal round(com.ibm.icu.math.MathContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.BigDecimal.round
        // Доступ к полям: com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.MathContext.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.math.BigDecimal round(int arg0, int arg1) {
        // Байткод инструкций: 292
        // Строковые константы: "Rounding necessary", "Bad round value: ", "Exponent Overflow: "
        // Числовые константы: 999999999
        // Вызовы методов: java.lang.System.arraycopy, com.ibm.icu.math.BigDecimal.allzero, java.lang.ArithmeticException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.ind, com.ibm.icu.math.BigDecimal.ZERO, com.ibm.icu.math.BigDecimal.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final boolean allzero(byte[] arg0, int arg1) {
        // Байткод инструкций: 30
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.ibm.icu.math.BigDecimal finish(com.ibm.icu.math.MathContext arg0, boolean arg1) {
        // Байткод инструкций: 266
        // Строковые константы: "Exponent Overflow: ", "Exponent Overflow: "
        // Числовые константы: 999999999, -999999999, 999999999, -999999999, 999999999 и еще 1
        // Вызовы методов: com.ibm.icu.math.BigDecimal.round, java.lang.System.arraycopy, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.BigDecimal.mant, com.ibm.icu.math.MathContext.form, com.ibm.icu.math.BigDecimal.exp, com.ibm.icu.math.BigDecimal.form
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.math.BigDecimal.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
