package org.apache.commons.lang3.text;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/StrBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StrBuilder implements java.lang.CharSequence, java.lang.Appendable, java.io.Serializable, org.apache.commons.lang3.builder.Builder {

    // ========== ПОЛЯ ==========
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643;
    protected char[] buffer;
    protected int size;
    private java.lang.String newLine;
    private java.lang.String nullText;

    // ========== МЕТОДЫ ==========

    public StrBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrBuilder(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrBuilder(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.append
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getNewLineText() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.newLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder setNewLineText(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.newLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getNullText() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder setNullText(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.isEmpty
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int length() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.lang3.text.StrBuilder setLength(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.ensureCapacity
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.lang3.text.StrBuilder ensureCapacity(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder minimizeCapacity() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.text.StrBuilder clear() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, java.lang.StringIndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public org.apache.commons.lang3.text.StrBuilder setCharAt(int arg0, char arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, java.lang.StringIndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteCharAt(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.deleteImpl
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] toCharArray() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.ArrayUtils.EMPTY_CHAR_ARRAY, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] toCharArray(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateRange, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_CHAR_ARRAY, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] getChars(char[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getChars(int arg0, int arg1, char[] arg2, int arg3) {
        // Байткод инструкций: 40
        // Строковые константы: "end < start"
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.length, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readFrom(java.lang.Readable arg0) throws java.io.IOException {
        // Байткод инструкций: 123
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.io.Reader.read, java.nio.CharBuffer.remaining, java.nio.CharBuffer.get, java.nio.CharBuffer.wrap и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.lang3.text.StrBuilder appendNewLine() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.newLine, org.apache.commons.lang3.SystemUtils.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendNull() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, org.apache.commons.lang3.text.StrBuilder.append, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.CharSequence arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, org.apache.commons.lang3.text.StrBuilder.append, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.CharSequence.toString, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.String.getChars
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "startIndex must be valid", "length must be valid"
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.String.length, java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.format, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.nio.CharBuffer.hasArray, java.nio.CharBuffer.remaining, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.nio.CharBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "startIndex must be valid", "length must be valid"
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.nio.CharBuffer.hasArray, java.nio.CharBuffer.remaining, java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.length и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.StringBuffer.length, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.StringBuffer.getChars
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "startIndex must be valid", "length must be valid"
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.StringBuffer.length, java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.StringBuilder.length, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.StringBuilder.getChars
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "startIndex must be valid", "length must be valid"
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.StringBuilder.length, java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(org.apache.commons.lang3.text.StrBuilder arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(org.apache.commons.lang3.text.StrBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "startIndex must be valid", "length must be valid"
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, org.apache.commons.lang3.text.StrBuilder.length, java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, org.apache.commons.lang3.text.StrBuilder.getChars и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(char[] arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 75
        // Строковые константы: "Invalid startIndex: ", "Invalid length: "
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.StringIndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(boolean arg0) {
        // Байткод инструкций: 120
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.ensureCapacity и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(char arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder append(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(org.apache.commons.lang3.text.StrBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(org.apache.commons.lang3.text.StrBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(char[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendln(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.appendNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendAll(java.lang.Object[] arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendAll(java.util.Iterator arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendWithSeparators(java.lang.Object[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.ObjectUtils.toString, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendWithSeparators(java.lang.Iterable arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.ObjectUtils.toString, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendWithSeparators(java.util.Iterator arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.ObjectUtils.toString, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendSeparator(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.appendSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendSeparator(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.isEmpty, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendSeparator(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendSeparator(char arg0, char arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendSeparator(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendSeparator(char arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendPadding(int arg0, char arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.ensureCapacity
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendFixedWidthPadLeft(java.lang.Object arg0, int arg1, char arg2) {
        // Байткод инструкций: 83
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.ensureCapacity, org.apache.commons.lang3.text.StrBuilder.getNullText, java.lang.Object.toString, java.lang.String.length, java.lang.String.getChars и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendFixedWidthPadLeft(int arg0, int arg1, char arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.appendFixedWidthPadLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendFixedWidthPadRight(java.lang.Object arg0, int arg1, char arg2) {
        // Байткод инструкций: 80
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.ensureCapacity, org.apache.commons.lang3.text.StrBuilder.getNullText, java.lang.Object.toString, java.lang.String.length, java.lang.String.getChars и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder appendFixedWidthPadRight(int arg0, int arg1, char arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.appendFixedWidthPadRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.insert, java.lang.Object.toString
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateIndex, java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy, java.lang.String.getChars и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText, org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, char[] arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateIndex, org.apache.commons.lang3.text.StrBuilder.insert, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText, org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 92
        // Строковые константы: "Invalid offset: ", "Invalid length: "
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateIndex, org.apache.commons.lang3.text.StrBuilder.insert, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.nullText, org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, boolean arg1) {
        // Байткод инструкций: 114
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateIndex, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, char arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateIndex, org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder insert(int arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.lang3.text.StrBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void deleteImpl(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.text.StrBuilder delete(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateRange, org.apache.commons.lang3.text.StrBuilder.deleteImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteAll(char arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.deleteImpl
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteFirst(char arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.deleteImpl
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteAll(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.indexOf, org.apache.commons.lang3.text.StrBuilder.deleteImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteFirst(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.indexOf, org.apache.commons.lang3.text.StrBuilder.deleteImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteAll(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.replace
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder deleteFirst(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.replace
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void replaceImpl(int arg0, int arg1, int arg2, java.lang.String arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.ensureCapacity, java.lang.System.arraycopy, java.lang.String.getChars
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.text.StrBuilder replace(int arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateRange, java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.replaceImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replaceAll(char arg0, char arg1) {
        // Байткод инструкций: 27
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replaceFirst(char arg0, char arg1) {
        // Байткод инструкций: 28
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replaceAll(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.indexOf, org.apache.commons.lang3.text.StrBuilder.replaceImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replaceFirst(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.length, org.apache.commons.lang3.text.StrBuilder.indexOf, org.apache.commons.lang3.text.StrBuilder.replaceImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replaceAll(org.apache.commons.lang3.text.StrMatcher arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.replace
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replaceFirst(org.apache.commons.lang3.text.StrMatcher arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.replace
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder replace(org.apache.commons.lang3.text.StrMatcher arg0, java.lang.String arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateRange, org.apache.commons.lang3.text.StrBuilder.replaceImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.lang3.text.StrBuilder replaceImpl(org.apache.commons.lang3.text.StrMatcher arg0, java.lang.String arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.String.length, org.apache.commons.lang3.text.StrMatcher.isMatch, org.apache.commons.lang3.text.StrBuilder.replaceImpl и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder reverse() {
        // Байткод инструкций: 45
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrBuilder trim() {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.delete и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean startsWith(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean endsWith(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>, org.apache.commons.lang3.text.StrBuilder.substring
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String substring(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.substring
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String substring(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.validateRange, java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String leftString(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String rightString(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String midString(int arg0, int arg1) {
        // Байткод инструкций: 41
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 23
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(char arg0, int arg1) {
        // Байткод инструкций: 38
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 88
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.commons.lang3.text.StrBuilder.indexOf и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(org.apache.commons.lang3.text.StrMatcher arg0, int arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.isMatch
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.lastIndexOf
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(char arg0, int arg1) {
        // Байткод инструкций: 37
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.lastIndexOf
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.commons.lang3.text.StrBuilder.lastIndexOf и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.lastIndexOf
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(org.apache.commons.lang3.text.StrMatcher arg0, int arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.isMatch
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.lang3.text.StrTokenizer asTokenizer() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder$StrBuilderTokenizer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Reader asReader() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder$StrBuilderReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Writer asWriter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder$StrBuilderWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void appendTo(java.lang.Appendable arg0) throws java.io.IOException {
        // Байткод инструкций: 61
        // Вызовы методов: java.io.Writer.write, java.lang.StringBuilder.append, java.lang.StringBuffer.append, java.nio.CharBuffer.put, java.lang.Appendable.append и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equalsIgnoreCase(org.apache.commons.lang3.text.StrBuilder arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Character.toUpperCase и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(org.apache.commons.lang3.text.StrBuilder arg0) {
        // Байткод инструкций: 48
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 26
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer toStringBuffer() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder toStringBuilder() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrBuilder.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int validateRange(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "end < start"
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void validateIndex(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Appendable append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
