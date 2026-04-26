package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/BytesTrie$Entry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BytesTrie$Entry {

    // ========== ПОЛЯ ==========
    public int value;
    private byte[] bytes;
    private int length;

    // ========== МЕТОДЫ ==========

    private BytesTrie$Entry(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int bytesLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte byteAt(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void copyBytesTo(byte[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.bytes, com.ibm.icu.util.BytesTrie$Entry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer bytesAsByteBuffer() {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.asReadOnlyBuffer
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.bytes, com.ibm.icu.util.BytesTrie$Entry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Math.min, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.bytes, com.ibm.icu.util.BytesTrie$Entry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void append(byte arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.ensureCapacity
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.length, com.ibm.icu.util.BytesTrie$Entry.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void append(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.length, com.ibm.icu.util.BytesTrie$Entry.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void truncateString(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BytesTrie$Entry(int arg0, com.ibm.icu.util.BytesTrie$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$600(com.ibm.icu.util.BytesTrie$Entry arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$700(com.ibm.icu.util.BytesTrie$Entry arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.truncateString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$800(com.ibm.icu.util.BytesTrie$Entry arg0, byte arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$1000(com.ibm.icu.util.BytesTrie$Entry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Entry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
