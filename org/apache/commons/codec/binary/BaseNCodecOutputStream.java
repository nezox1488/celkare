package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/BaseNCodecOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BaseNCodecOutputStream extends java.io.FilterOutputStream {

    // ========== ПОЛЯ ==========
    private final boolean doEncode;
    private final org.apache.commons.codec.binary.BaseNCodec baseNCodec;
    private final byte[] singleByte;
    private final org.apache.commons.codec.binary.BaseNCodec$Context context;

    // ========== МЕТОДЫ ==========

    public BaseNCodecOutputStream(java.io.OutputStream arg0, org.apache.commons.codec.binary.BaseNCodec arg1, boolean arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.FilterOutputStream.<init>, org.apache.commons.codec.binary.BaseNCodec$Context.<init>
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecOutputStream.singleByte, org.apache.commons.codec.binary.BaseNCodecOutputStream.context, org.apache.commons.codec.binary.BaseNCodecOutputStream.baseNCodec, org.apache.commons.codec.binary.BaseNCodecOutputStream.doEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodecOutputStream.write
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecOutputStream.singleByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IndexOutOfBoundsException.<init>, org.apache.commons.codec.binary.BaseNCodec.encode, org.apache.commons.codec.binary.BaseNCodec.decode, org.apache.commons.codec.binary.BaseNCodecOutputStream.flush и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecOutputStream.doEncode, org.apache.commons.codec.binary.BaseNCodecOutputStream.baseNCodec, org.apache.commons.codec.binary.BaseNCodecOutputStream.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flush(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.available, org.apache.commons.codec.binary.BaseNCodec.readResults, java.io.OutputStream.write, java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecOutputStream.baseNCodec, org.apache.commons.codec.binary.BaseNCodecOutputStream.context, org.apache.commons.codec.binary.BaseNCodecOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodecOutputStream.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.encode, org.apache.commons.codec.binary.BaseNCodec.decode, org.apache.commons.codec.binary.BaseNCodecOutputStream.flush, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecOutputStream.doEncode, org.apache.commons.codec.binary.BaseNCodecOutputStream.baseNCodec, org.apache.commons.codec.binary.BaseNCodecOutputStream.singleByte, org.apache.commons.codec.binary.BaseNCodecOutputStream.context, org.apache.commons.codec.binary.BaseNCodecOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
