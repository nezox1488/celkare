package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/BinaryCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BinaryCodec implements org.apache.commons.codec.BinaryDecoder, org.apache.commons.codec.BinaryEncoder {

    // ========== ПОЛЯ ==========
    private static final char[] EMPTY_CHAR_ARRAY;
    private static final byte[] EMPTY_BYTE_ARRAY;
    private static final int BIT_0 = 1;
    private static final int BIT_1 = 2;
    private static final int BIT_2 = 4;
    private static final int BIT_3 = 8;
    private static final int BIT_4 = 16;
    private static final int BIT_5 = 32;
    private static final int BIT_6 = 64;
    private static final int BIT_7 = 128;
    private static final int[] BITS;

    // ========== МЕТОДЫ ==========

    public BinaryCodec() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] encode(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.toAsciiBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "argument not a byte array"
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.binary.BinaryCodec.toAsciiChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 37
        // Строковые константы: "argument not a byte array"
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.fromAscii, java.lang.String.toCharArray, org.apache.commons.codec.DecoderException.<init>
        // Доступ к полям: org.apache.commons.codec.binary.BinaryCodec.EMPTY_BYTE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] decode(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.fromAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.toCharArray, org.apache.commons.codec.binary.BinaryCodec.fromAscii
        // Доступ к полям: org.apache.commons.codec.binary.BinaryCodec.EMPTY_BYTE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] fromAscii(char[] arg0) {
        // Байткод инструкций: 61
        // Доступ к полям: org.apache.commons.codec.binary.BinaryCodec.EMPTY_BYTE_ARRAY, org.apache.commons.codec.binary.BinaryCodec.BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] fromAscii(byte[] arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.isEmpty и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BinaryCodec.EMPTY_BYTE_ARRAY, org.apache.commons.codec.binary.BinaryCodec.BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isEmpty(byte[] arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte[] toAsciiBytes(byte[] arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.isEmpty и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BinaryCodec.EMPTY_BYTE_ARRAY, org.apache.commons.codec.binary.BinaryCodec.BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toAsciiChars(byte[] arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.isEmpty и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BinaryCodec.EMPTY_CHAR_ARRAY, org.apache.commons.codec.binary.BinaryCodec.BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toAsciiString(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.BinaryCodec.toAsciiChars, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
