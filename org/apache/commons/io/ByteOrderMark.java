package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/ByteOrderMark.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ByteOrderMark implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    public static final org.apache.commons.io.ByteOrderMark UTF_8;
    public static final org.apache.commons.io.ByteOrderMark UTF_16BE;
    public static final org.apache.commons.io.ByteOrderMark UTF_16LE;
    public static final org.apache.commons.io.ByteOrderMark UTF_32BE;
    public static final org.apache.commons.io.ByteOrderMark UTF_32LE;
    public static final char UTF_BOM = 65279;
    private final java.lang.String charsetName;
    private final int[] bytes;

    // ========== МЕТОДЫ ==========

    public ByteOrderMark(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "No charsetName specified", "No bytes specified"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.charsetName, org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCharsetName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int length() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] getBytes() {
        // Байткод инструкций: 26
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.commons.io.ByteOrderMark.length, org.apache.commons.io.ByteOrderMark.get
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.hashCode
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 63
        // Строковые константы: ": ", ",", "0x"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.Integer.toHexString и другие...
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.charsetName, org.apache.commons.io.ByteOrderMark.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
