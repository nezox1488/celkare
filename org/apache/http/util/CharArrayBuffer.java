package org.apache.http.util;

// Декомпилировано с демаппингом из: org/apache/http/util/CharArrayBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class CharArrayBuffer implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6208952725094867135;
    private char[] buffer;
    private int len;

    // ========== МЕТОДЫ ==========

    public CharArrayBuffer(int arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Buffer capacity"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expand(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 75
        // Строковые константы: "off: ", " len: ", " b.length: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, org.apache.http.util.CharArrayBuffer.expand и другие...
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "null"
        // Вызовы методов: java.lang.String.length, org.apache.http.util.CharArrayBuffer.expand, java.lang.String.getChars
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.http.util.CharArrayBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.append
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.http.util.CharArrayBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.append
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(char arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.expand
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 91
        // Строковые константы: "off: ", " len: ", " b.length: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, org.apache.http.util.CharArrayBuffer.expand и другие...
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.http.util.ByteArrayBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, org.apache.http.util.CharArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char[] toCharArray() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char[] buffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int length() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.expand
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLength(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "len: ", " < 0 or > buffer len: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFull() {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.indexOf
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String substring(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String substringTrimmed(int arg0, int arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "Negative beginIndex: ", "endIndex: ", " > length: " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, org.apache.http.protocol.HTTP.isWhitespace и другие...
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.len, org.apache.http.util.CharArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
