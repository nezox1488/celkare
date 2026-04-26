package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/StringUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StringUtils {

    // ========== МЕТОДЫ ==========

    public StringUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.equals, java.lang.CharSequence.length, java.lang.Math.max, org.apache.commons.codec.binary.CharSequenceUtils.regionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static byte[] getBytes(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesIso8859_1(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytes
        // Доступ к полям: org.apache.commons.codec.Charsets.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesUnchecked(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.binary.StringUtils.newIllegalStateException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesUsAscii(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytes
        // Доступ к полям: org.apache.commons.codec.Charsets.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesUtf16(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytes
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesUtf16Be(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytes
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_16BE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesUtf16Le(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytes
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_16LE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytesUtf8(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytes
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalStateException newIllegalStateException(java.lang.String arg0, java.io.UnsupportedEncodingException arg1) {
        // Байткод инструкций: 14
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String newString(byte[] arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newString(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.<init>, org.apache.commons.codec.binary.StringUtils.newIllegalStateException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newStringIso8859_1(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newStringUsAscii(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newStringUtf16(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newStringUtf16Be(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_16BE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newStringUtf16Le(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_16LE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String newStringUtf8(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.newString
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
