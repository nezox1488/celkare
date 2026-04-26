package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/StringSegment.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StringSegment implements java.lang.CharSequence {

    // ========== ПОЛЯ ==========
    private final java.lang.String str;
    private int start;
    private int end;
    private boolean foldCase;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public StringSegment(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.start, com.ibm.icu.impl.StringSegment.end, com.ibm.icu.impl.StringSegment.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffset(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.StringSegment.$assertionsDisabled, com.ibm.icu.impl.StringSegment.end, com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void adjustOffset(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.StringSegment.$assertionsDisabled, com.ibm.icu.impl.StringSegment.start, com.ibm.icu.impl.StringSegment.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void adjustOffsetByCodePoint() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getCodePoint, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLength(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.StringSegment.$assertionsDisabled, com.ibm.icu.impl.StringSegment.start, com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetLength() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.impl.StringSegment.end, com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.subSequence
        // Доступ к полям: com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCodePoint() {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.String.charAt, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate, java.lang.Character.toCodePoint
        // Доступ к полям: com.ibm.icu.impl.StringSegment.$assertionsDisabled, com.ibm.icu.impl.StringSegment.start, com.ibm.icu.impl.StringSegment.end, com.ibm.icu.impl.StringSegment.str
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int codePointAt(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.codePointAt
        // Доступ к полям: com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean startsWith(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getCodePoint, com.ibm.icu.impl.StringSegment.codePointsEqual
        // Доступ к полям: com.ibm.icu.impl.StringSegment.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean startsWith(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getCodePoint, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean startsWith(java.lang.CharSequence arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.StringSegment.length, java.lang.Character.codePointAt, com.ibm.icu.impl.StringSegment.codePointsEqual
        // Доступ к полям: com.ibm.icu.impl.StringSegment.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getCommonPrefixLength(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getPrefixLengthInternal
        // Доступ к полям: com.ibm.icu.impl.StringSegment.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCaseSensitivePrefixLength(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getPrefixLengthInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getPrefixLengthInternal(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.CharSequence.length, java.lang.AssertionError.<init>, com.ibm.icu.impl.StringSegment.length, java.lang.Math.min, java.lang.Character.codePointAt
        // Доступ к полям: com.ibm.icu.impl.StringSegment.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final boolean codePointsEqual(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.lang.UCharacter.foldCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.Utility.charSequenceEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Utility.charSequenceHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 30
        // Строковые константы: "[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.substring, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.StringSegment.str, com.ibm.icu.impl.StringSegment.start, com.ibm.icu.impl.StringSegment.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
