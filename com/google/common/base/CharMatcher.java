package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CharMatcher implements com.google.common.base.Predicate {

    // ========== ПОЛЯ ==========
    public static final com.google.common.base.CharMatcher WHITESPACE;
    public static final com.google.common.base.CharMatcher BREAKING_WHITESPACE;
    public static final com.google.common.base.CharMatcher ASCII;
    public static final com.google.common.base.CharMatcher DIGIT;
    public static final com.google.common.base.CharMatcher JAVA_DIGIT;
    public static final com.google.common.base.CharMatcher JAVA_LETTER;
    public static final com.google.common.base.CharMatcher JAVA_LETTER_OR_DIGIT;
    public static final com.google.common.base.CharMatcher JAVA_UPPER_CASE;
    public static final com.google.common.base.CharMatcher JAVA_LOWER_CASE;
    public static final com.google.common.base.CharMatcher JAVA_ISO_CONTROL;
    public static final com.google.common.base.CharMatcher INVISIBLE;
    public static final com.google.common.base.CharMatcher SINGLE_WIDTH;
    public static final com.google.common.base.CharMatcher ANY;
    public static final com.google.common.base.CharMatcher NONE;
    private static final int DISTINCT_CHARS = 65536;

    // ========== МЕТОДЫ ==========

    public static com.google.common.base.CharMatcher any() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$Any.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher none() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$None.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher whitespace() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$Whitespace.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher breakingWhitespace() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$BreakingWhitespace.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher ascii() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$Ascii.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher digit() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$Digit.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher javaDigit() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$JavaDigit.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher javaLetter() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$JavaLetter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher javaLetterOrDigit() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$JavaLetterOrDigit.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher javaUpperCase() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$JavaUpperCase.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher javaLowerCase() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$JavaLowerCase.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher javaIsoControl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$JavaIsoControl.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher invisible() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$Invisible.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher singleWidth() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.CharMatcher$SingleWidth.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher method1(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher$Is.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher isNot(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher$IsNot.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher anyOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.CharSequence.length, com.google.common.base.CharMatcher.none, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.is, com.google.common.base.CharMatcher.isEither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher noneOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.CharMatcher.anyOf, com.google.common.base.CharMatcher.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher inRange(char arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CharMatcher$InRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CharMatcher forPredicate(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.CharMatcher$ForPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected CharMatcher() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean matches(char arg0);

    public com.google.common.base.CharMatcher negate() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher$Negated.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CharMatcher$And.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher method4(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CharMatcher$Or.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher precomputed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Platform.precomputeCharMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.CharMatcher precomputedInternal() {
        // Байткод инструкций: 69
        // Строковые константы: ".negate()"
        // Числовые константы: 65536, 65536, 65536
        // Вызовы методов: java.util.BitSet.<init>, com.google.common.base.CharMatcher.setBits, java.util.BitSet.cardinality, com.google.common.base.CharMatcher.toString, com.google.common.base.CharMatcher.precomputedPositive и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.CharMatcher precomputedPositive(int arg0, java.util.BitSet arg1, java.lang.String arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.base.CharMatcher.none, java.util.BitSet.nextSetBit, com.google.common.base.CharMatcher.is, com.google.common.base.CharMatcher.isEither, java.util.BitSet.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isSmall(int arg0, int arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 65535
        // Вызовы методов: com.google.common.base.CharMatcher.matches, java.util.BitSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matchesAnyOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.CharMatcher.matchesNoneOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matchesAllOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matchesNoneOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.CharMatcher.indexIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher.indexIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexIn(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.CharSequence.length, com.google.common.base.Preconditions.checkPositionIndex, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int countIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String removeFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.CharSequence.toString, com.google.common.base.CharMatcher.indexIn, java.lang.String.toCharArray, com.google.common.base.CharMatcher.matches, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String retainFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher.negate, com.google.common.base.CharMatcher.removeFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replaceFrom(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.CharSequence.toString, com.google.common.base.CharMatcher.indexIn, java.lang.String.toCharArray, com.google.common.base.CharMatcher.matches, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replaceFrom(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.CharSequence.length, com.google.common.base.CharMatcher.removeFrom, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.replaceFrom, java.lang.CharSequence.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String trimFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches, java.lang.CharSequence.subSequence, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String trimLeadingFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 27
        // Строковые константы: ""
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches, java.lang.CharSequence.subSequence, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String trimTrailingFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 30
        // Строковые константы: ""
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches, java.lang.CharSequence.subSequence, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String collapseFrom(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String trimAndCollapseFrom(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches, com.google.common.base.CharMatcher.collapseFrom, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String finishCollapseFrom(java.lang.CharSequence arg0, int arg1, int arg2, char arg3, java.lang.StringBuilder arg4, boolean arg5) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean apply(java.lang.Character arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Character.charValue, com.google.common.base.CharMatcher.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String showCharacter(char arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "0123456789ABCDEF"
        // Вызовы методов: java.lang.String.charAt, java.lang.String.copyValueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.CharMatcher$IsEither isEither(char arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CharMatcher$IsEither.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.function.Predicate negate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher.showCharacter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
