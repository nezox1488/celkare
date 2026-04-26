package org.apache.commons.lang3.math;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/math/Fraction.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Fraction extends java.lang.Number implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 65382027393090;
    public static final org.apache.commons.lang3.math.Fraction ZERO;
    public static final org.apache.commons.lang3.math.Fraction ONE;
    public static final org.apache.commons.lang3.math.Fraction ONE_HALF;
    public static final org.apache.commons.lang3.math.Fraction ONE_THIRD;
    public static final org.apache.commons.lang3.math.Fraction TWO_THIRDS;
    public static final org.apache.commons.lang3.math.Fraction ONE_QUARTER;
    public static final org.apache.commons.lang3.math.Fraction TWO_QUARTERS;
    public static final org.apache.commons.lang3.math.Fraction THREE_QUARTERS;
    public static final org.apache.commons.lang3.math.Fraction ONE_FIFTH;
    public static final org.apache.commons.lang3.math.Fraction TWO_FIFTHS;
    public static final org.apache.commons.lang3.math.Fraction THREE_FIFTHS;
    public static final org.apache.commons.lang3.math.Fraction FOUR_FIFTHS;
    private final int numerator;
    private final int denominator;
    private transient int hashCode;
    private transient java.lang.String toString;
    private transient java.lang.String toProperString;

    // ========== МЕТОДЫ ==========

    private Fraction(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Number.<init>
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.hashCode, org.apache.commons.lang3.math.Fraction.toString, org.apache.commons.lang3.math.Fraction.toProperString, org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.math.Fraction getFraction(int arg0, int arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The denominator must not be ze...", "overflow: can't negate"
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.math.Fraction getFraction(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 69
        // Строковые константы: "The denominator must not be ze...", "The denominator must not be ne...", "The numerator must not be nega..." и еще 1
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.math.Fraction getReducedFraction(int arg0, int arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "The denominator must not be ze...", "overflow: can't negate"
        // Числовые константы: -2147483648, -2147483648, -2147483648
        // Вызовы методов: java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.greatestCommonDivisor, org.apache.commons.lang3.math.Fraction.<init> и другие...
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.math.Fraction getFraction(double arg0) {
        // Байткод инструкций: 154
        // Строковые константы: "The value must not be greater ...", "Unable to convert double to fr..."
        // Числовые константы: 2.147483647E9, 1.7976931348623157E308
        // Вызовы методов: java.lang.Math.abs, java.lang.Double.isNaN, java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.getReducedFraction и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.math.Fraction getFraction(java.lang.String arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "The string must not be null", "The fraction could not be pars..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.indexOf, java.lang.Double.parseDouble, org.apache.commons.lang3.math.Fraction.getFraction, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumerator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDenominator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getProperNumerator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Math.abs
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getProperWhole() {
        // Байткод инструкций: 6
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int intValue() {
        // Байткод инструкций: 6
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float floatValue() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public org.apache.commons.lang3.math.Fraction reduce() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.equals, java.lang.Math.abs, org.apache.commons.lang3.math.Fraction.greatestCommonDivisor, org.apache.commons.lang3.math.Fraction.getFraction
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.ZERO, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction invert() {
        // Байткод инструкций: 41
        // Строковые константы: "Unable to invert zero.", "overflow: can't negate numerat..."
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.<init>
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction negate() {
        // Байткод инструкций: 19
        // Строковые константы: "overflow: too large to negate"
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.<init>
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction abs() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.negate
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction pow(int arg0) {
        // Байткод инструкций: 57
        // Числовые константы: -2147483648
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.invert, org.apache.commons.lang3.math.Fraction.pow, org.apache.commons.lang3.math.Fraction.multiplyBy и другие...
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int greatestCommonDivisor(int arg0, int arg1) {
        // Байткод инструкций: 133
        // Строковые константы: "overflow: gcd is 2^31", "overflow: gcd is 2^31"
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: java.lang.ArithmeticException.<init>, java.lang.Math.abs и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int mulAndCheck(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "overflow: mul"
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int mulPosAndCheck(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "overflow: mulPos"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int addAndCheck(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "overflow: add"
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int subAndCheck(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "overflow: add"
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.lang3.math.Fraction add(org.apache.commons.lang3.math.Fraction arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.addSub
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction subtract(org.apache.commons.lang3.math.Fraction arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.addSub
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.lang3.math.Fraction addSub(org.apache.commons.lang3.math.Fraction arg0, boolean arg1) {
        // Байткод инструкций: 153
        // Строковые константы: "The fraction must not be null", "overflow: numerator too large ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.math.Fraction.negate, org.apache.commons.lang3.math.Fraction.greatestCommonDivisor, org.apache.commons.lang3.math.Fraction.mulAndCheck, org.apache.commons.lang3.math.Fraction.addAndCheck и другие...
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction multiplyBy(org.apache.commons.lang3.math.Fraction arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "The fraction must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.math.Fraction.greatestCommonDivisor, org.apache.commons.lang3.math.Fraction.mulAndCheck, org.apache.commons.lang3.math.Fraction.mulPosAndCheck, org.apache.commons.lang3.math.Fraction.getReducedFraction
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.ZERO, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.math.Fraction divideBy(org.apache.commons.lang3.math.Fraction arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "The fraction must not be null", "The fraction to divide by must..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.ArithmeticException.<init>, org.apache.commons.lang3.math.Fraction.invert, org.apache.commons.lang3.math.Fraction.multiplyBy
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.getNumerator, org.apache.commons.lang3.math.Fraction.getDenominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.getNumerator, org.apache.commons.lang3.math.Fraction.getDenominator
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(org.apache.commons.lang3.math.Fraction arg0) {
        // Байткод инструкций: 51
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "/"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.lang3.math.Fraction.getNumerator, java.lang.StringBuilder.append, org.apache.commons.lang3.math.Fraction.getDenominator, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toProperString() {
        // Байткод инструкций: 99
        // Строковые константы: "0", "1", "-1" и еще 3
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.getProperNumerator, org.apache.commons.lang3.math.Fraction.getProperWhole, java.lang.Integer.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.math.Fraction.toProperString, org.apache.commons.lang3.math.Fraction.numerator, org.apache.commons.lang3.math.Fraction.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.math.Fraction.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
