package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/ByteArrayWrapper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ByteArrayWrapper implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public byte[] bytes;
    public int size;

    // ========== МЕТОДЫ ==========

    public ByteArrayWrapper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayWrapper(byte[] arg0, int arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "illegal size: "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.bytes, com.ibm.icu.util.ByteArrayWrapper.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayWrapper(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.get
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size, com.ibm.icu.util.ByteArrayWrapper.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ByteArrayWrapper ensureCapacity(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.ByteArrayWrapper.copyBytes
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.bytes, com.ibm.icu.util.ByteArrayWrapper.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.ByteArrayWrapper set(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ByteArrayWrapper.append
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.ByteArrayWrapper append(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.ByteArrayWrapper.ensureCapacity, com.ibm.icu.util.ByteArrayWrapper.copyBytes
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size, com.ibm.icu.util.ByteArrayWrapper.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final byte[] releaseBytes() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.bytes, com.ibm.icu.util.ByteArrayWrapper.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size, com.ibm.icu.util.ByteArrayWrapper.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size, com.ibm.icu.util.ByteArrayWrapper.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 24
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size, com.ibm.icu.util.ByteArrayWrapper.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(com.ibm.icu.util.ByteArrayWrapper arg0) {
        // Байткод инструкций: 58
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.size, com.ibm.icu.util.ByteArrayWrapper.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final void copyBytes(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ByteArrayWrapper.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
