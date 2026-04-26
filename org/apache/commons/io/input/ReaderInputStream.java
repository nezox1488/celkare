package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/ReaderInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ReaderInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private final java.io.Reader reader;
    private final java.nio.charset.CharsetEncoder encoder;
    private final java.nio.CharBuffer encoderIn;
    private final java.nio.ByteBuffer encoderOut;
    private java.nio.charset.CoderResult lastCoderResult;
    private boolean endOfInput;

    // ========== МЕТОДЫ ==========

    public ReaderInputStream(java.io.Reader arg0, java.nio.charset.CharsetEncoder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.ReaderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReaderInputStream(java.io.Reader arg0, java.nio.charset.CharsetEncoder arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.InputStream.<init>, java.nio.CharBuffer.allocate, java.nio.CharBuffer.flip, java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.flip
        // Доступ к полям: org.apache.commons.io.input.ReaderInputStream.reader, org.apache.commons.io.input.ReaderInputStream.encoder, org.apache.commons.io.input.ReaderInputStream.encoderIn, org.apache.commons.io.input.ReaderInputStream.encoderOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReaderInputStream(java.io.Reader arg0, java.nio.charset.Charset arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, org.apache.commons.io.input.ReaderInputStream.<init>
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPLACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReaderInputStream(java.io.Reader arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.ReaderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReaderInputStream(java.io.Reader arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.io.input.ReaderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReaderInputStream(java.io.Reader arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.ReaderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReaderInputStream(java.io.Reader arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.input.ReaderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fillBuffer() throws java.io.IOException {
        // Байткод инструкций: 71
        // Вызовы методов: java.nio.charset.CoderResult.isUnderflow, java.nio.CharBuffer.compact, java.nio.CharBuffer.position, java.nio.CharBuffer.array, java.nio.CharBuffer.remaining и другие...
        // Доступ к полям: org.apache.commons.io.input.ReaderInputStream.endOfInput, org.apache.commons.io.input.ReaderInputStream.lastCoderResult, org.apache.commons.io.input.ReaderInputStream.encoderIn, org.apache.commons.io.input.ReaderInputStream.reader, org.apache.commons.io.input.ReaderInputStream.encoderOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 103
        // Строковые константы: "Byte array must not be null", "Array Size=", ", offset=" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: org.apache.commons.io.input.ReaderInputStream.encoderOut, org.apache.commons.io.input.ReaderInputStream.endOfInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.ReaderInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get, org.apache.commons.io.input.ReaderInputStream.fillBuffer
        // Доступ к полям: org.apache.commons.io.input.ReaderInputStream.encoderOut, org.apache.commons.io.input.ReaderInputStream.endOfInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: org.apache.commons.io.input.ReaderInputStream.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
