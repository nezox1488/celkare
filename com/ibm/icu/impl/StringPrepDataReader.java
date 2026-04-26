package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/StringPrepDataReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StringPrepDataReader implements com.ibm.icu.impl.ICUBinary$Authenticate {

    // ========== ПОЛЯ ==========
    private static final boolean debug;
    private java.nio.ByteBuffer byteBuffer;
    private int unicodeVersion;
    private static final int DATA_FORMAT_ID = 1397772880;
    private static final byte[] DATA_FORMAT_VERSION;

    // ========== МЕТОДЫ ==========

    public StringPrepDataReader(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "Bytes in buffer ", "Bytes left in byteBuffer "
        // Числовые константы: 1397772880
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.nio.ByteBuffer.remaining, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.StringPrepDataReader.debug, java.lang.System.out, com.ibm.icu.impl.StringPrepDataReader.byteBuffer, com.ibm.icu.impl.StringPrepDataReader.unicodeVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char[] read(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getChars
        // Доступ к полям: com.ibm.icu.impl.StringPrepDataReader.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDataVersionAcceptable(byte[] arg0) {
        // Байткод инструкций: 27
        // Доступ к полям: com.ibm.icu.impl.StringPrepDataReader.DATA_FORMAT_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int[] readIndexes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.getInt
        // Доступ к полям: com.ibm.icu.impl.StringPrepDataReader.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getUnicodeVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getVersionByteArrayFromCompactInt
        // Доступ к полям: com.ibm.icu.impl.StringPrepDataReader.unicodeVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
