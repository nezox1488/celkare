package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/FormattedStringBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FormattedStringBuilder implements java.lang.CharSequence {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.impl.FormattedStringBuilder EMPTY;
    char[] chars;
    java.text.Format$Field[] fields;
    int zero;
    int length;
    private static final java.util.Map fieldToDebugChar;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public FormattedStringBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedStringBuilder(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FormattedStringBuilder(com.ibm.icu.impl.FormattedStringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.FormattedStringBuilder.copyFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void copyFrom(com.ibm.icu.impl.FormattedStringBuilder arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int codePointCount() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.length, java.lang.Character.codePointCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.$assertionsDisabled, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.text.Format$Field fieldAt(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.$assertionsDisabled, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFirstCodePoint() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Character.codePointAt
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLastCodePoint() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Character.codePointBefore
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int codePointAt(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Character.codePointAt
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int codePointBefore(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Character.codePointBefore
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.FormattedStringBuilder clear() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.getCapacity
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int appendChar16(char arg0, java.text.Format$Field arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insertChar16
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int insertChar16(int arg0, char arg1, java.text.Format$Field arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.prepareForInsert
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int appendCodePoint(int arg0, java.text.Format$Field arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insertCodePoint
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int insertCodePoint(int arg0, int arg1, java.text.Format$Field arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Character.charCount, com.ibm.icu.impl.FormattedStringBuilder.prepareForInsert, java.lang.Character.toChars
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int append(java.lang.CharSequence arg0, java.text.Format$Field arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insert
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int insert(int arg0, java.lang.CharSequence arg1, java.text.Format$Field arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.FormattedStringBuilder.insertCodePoint, com.ibm.icu.impl.FormattedStringBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int insert(int arg0, java.lang.CharSequence arg1, int arg2, int arg3, java.text.Format$Field arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.prepareForInsert, java.lang.CharSequence.charAt
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int splice(int arg0, int arg1, java.lang.CharSequence arg2, int arg3, int arg4, java.text.Format$Field arg5) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.prepareForInsert, com.ibm.icu.impl.FormattedStringBuilder.remove, java.lang.CharSequence.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int append(char[] arg0, java.text.Format$Field[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insert
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int insert(int arg0, char[] arg1, java.text.Format$Field[] arg2) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.FormattedStringBuilder.prepareForInsert и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.$assertionsDisabled, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int append(com.ibm.icu.impl.FormattedStringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insert
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int insert(int arg0, com.ibm.icu.impl.FormattedStringBuilder arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "Cannot call insert/append on m..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.FormattedStringBuilder.prepareForInsert, com.ibm.icu.impl.FormattedStringBuilder.charAt, com.ibm.icu.impl.FormattedStringBuilder.fieldAt и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int prepareForInsert(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.getCapacity, com.ibm.icu.impl.FormattedStringBuilder.prepareForInsertHelper и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int prepareForInsertHelper(int arg0, int arg1) {
        // Байткод инструкций: 171
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.getCapacity, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int remove(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCapacity() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.FormattedStringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.$assertionsDisabled, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String subString(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.lang.String.<init>
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toDebugString() {
        // Байткод инструкций: 72
        // Строковые константы: "<FormattedStringBuilder [", "] [", "]>"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.FormattedStringBuilder.toString, java.util.Map.containsKey, java.util.Map.get и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedStringBuilder.fieldToDebugChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] toCharArray() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.copyOfRange
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.Format$Field[] toFieldArray() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.copyOfRange
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contentEquals(char[] arg0, java.text.Format$Field[] arg1) {
        // Байткод инструкций: 56
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.chars, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contentEquals(com.ibm.icu.impl.FormattedStringBuilder arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.charAt, com.ibm.icu.impl.FormattedStringBuilder.fieldAt
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 5
        // Строковые константы: "Don't call #hashCode() or #equ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Don't call #hashCode() or #equ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
