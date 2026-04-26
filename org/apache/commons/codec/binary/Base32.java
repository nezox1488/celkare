package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/Base32.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Base32 extends org.apache.commons.codec.binary.BaseNCodec {

    // ========== ПОЛЯ ==========
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR;
    private static final byte[] DECODE_TABLE;
    private static final byte[] ENCODE_TABLE;
    private static final byte[] HEX_DECODE_TABLE;
    private static final byte[] HEX_ENCODE_TABLE;
    private static final int MASK_5BITS = 31;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    // ========== МЕТОДЫ ==========

    public Base32() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(boolean arg0, byte arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // Доступ к полям: org.apache.commons.codec.binary.Base32.CHUNK_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(int arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(int arg0, byte[] arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.codec.binary.Base32.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base32(int arg0, byte[] arg1, boolean arg2, byte arg3) {
        // Байткод инструкций: 121
        // Строковые константы: "lineLength ", " > 0, but lineSeparator is nul...", "lineSeparator must not contain..." и еще 2
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.binary.Base32.HEX_ENCODE_TABLE, org.apache.commons.codec.binary.Base32.encodeTable, org.apache.commons.codec.binary.Base32.HEX_DECODE_TABLE, org.apache.commons.codec.binary.Base32.decodeTable, org.apache.commons.codec.binary.Base32.ENCODE_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decode(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3) {
        // Байткод инструкций: 456
        // Строковые константы: "Impossible modulus "
        // Числовые константы: 255, 255, 255, 255, 255 и еще 14
        // Вызовы методов: org.apache.commons.codec.binary.Base32.ensureBufferSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.eof, org.apache.commons.codec.binary.Base32.pad, org.apache.commons.codec.binary.Base32.decodeSize, org.apache.commons.codec.binary.Base32.decodeTable, org.apache.commons.codec.binary.BaseNCodec$Context.modulus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void encode(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3) {
        // Байткод инструкций: 820
        // Строковые константы: "Impossible modulus "
        // Вызовы методов: org.apache.commons.codec.binary.Base32.ensureBufferSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.eof, org.apache.commons.codec.binary.BaseNCodec$Context.modulus, org.apache.commons.codec.binary.Base32.lineLength, org.apache.commons.codec.binary.Base32.encodeSize, org.apache.commons.codec.binary.BaseNCodec$Context.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInAlphabet(byte arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: org.apache.commons.codec.binary.Base32.decodeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
