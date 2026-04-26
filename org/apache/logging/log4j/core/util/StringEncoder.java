package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/StringEncoder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StringEncoder {

    // ========== МЕТОДЫ ==========

    private StringEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[] toBytes(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.nio.charset.Charset.equals, org.apache.logging.log4j.core.util.StringEncoder.encodeSingleByteChars, java.nio.charset.Charset.defaultCharset, java.nio.charset.Charset.name, java.lang.String.getBytes
        // Доступ к полям: java.nio.charset.StandardCharsets.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeSingleByteChars(java.lang.CharSequence arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.CharSequence.length, org.apache.logging.log4j.core.util.StringEncoder.encodeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int encodeIsoChars(java.lang.CharSequence arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int encodeString(java.lang.CharSequence arg0, int arg1, int arg2, byte[] arg3) {
        // Байткод инструкций: 77
        // Вызовы методов: java.lang.Math.min, org.apache.logging.log4j.core.util.StringEncoder.encodeIsoChars, java.lang.CharSequence.charAt, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
