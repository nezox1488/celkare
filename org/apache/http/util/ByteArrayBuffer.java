package org.apache.http.util;

// Декомпилировано с демаппингом из: org/apache/http/util/ByteArrayBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ByteArrayBuffer implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4359112959524048036;
    private byte[] buffer;
    private int len;

    // ========== МЕТОДЫ ==========

    public ByteArrayBuffer(int arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Buffer capacity"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expand(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer, org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 75
        // Строковые константы: "off: ", " len: ", " b.length: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, org.apache.http.util.ByteArrayBuffer.expand и другие...
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len, org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.expand
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len, org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 89
        // Строковые константы: "off: ", " len: ", " b.length: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, org.apache.http.util.ByteArrayBuffer.expand и другие...
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len, org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.http.util.CharArrayBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.ByteArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] toByteArray() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len, org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int byteAt(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int length() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.expand
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer, org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] buffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLength(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "len: ", " < 0 or > buffer len: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.buffer, org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFull() {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len, org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(byte arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len, org.apache.http.util.ByteArrayBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(byte arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.indexOf
        // Доступ к полям: org.apache.http.util.ByteArrayBuffer.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
