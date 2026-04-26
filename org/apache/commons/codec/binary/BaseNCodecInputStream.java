package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/BaseNCodecInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BaseNCodecInputStream extends java.io.FilterInputStream {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.codec.binary.BaseNCodec baseNCodec;
    private final boolean doEncode;
    private final byte[] singleByte;
    private final org.apache.commons.codec.binary.BaseNCodec$Context context;

    // ========== МЕТОДЫ ==========

    protected BaseNCodecInputStream(java.io.InputStream arg0, org.apache.commons.codec.binary.BaseNCodec arg1, boolean arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.FilterInputStream.<init>, org.apache.commons.codec.binary.BaseNCodec$Context.<init>
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecInputStream.singleByte, org.apache.commons.codec.binary.BaseNCodecInputStream.context, org.apache.commons.codec.binary.BaseNCodecInputStream.doEncode, org.apache.commons.codec.binary.BaseNCodecInputStream.baseNCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecInputStream.context, org.apache.commons.codec.binary.BaseNCodec$Context.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodecInputStream.read
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecInputStream.singleByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 99
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IndexOutOfBoundsException.<init>, org.apache.commons.codec.binary.BaseNCodec.hasData, java.io.InputStream.read, org.apache.commons.codec.binary.BaseNCodec.encode и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodecInputStream.baseNCodec, org.apache.commons.codec.binary.BaseNCodecInputStream.context, org.apache.commons.codec.binary.BaseNCodecInputStream.doEncode, org.apache.commons.codec.binary.BaseNCodecInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "mark/reset not supported"
        // Вызовы методов: java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 56
        // Строковые константы: "Negative skip length: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
