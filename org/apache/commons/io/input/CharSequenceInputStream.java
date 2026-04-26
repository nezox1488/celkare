package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/CharSequenceInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CharSequenceInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_SIZE = 2048;
    private static final int NO_MARK = -1;
    private final java.nio.charset.CharsetEncoder encoder;
    private final java.nio.CharBuffer cbuf;
    private final java.nio.ByteBuffer bbuf;
    private int mark_cbuf;
    private int mark_bbuf;

    // ========== МЕТОДЫ ==========

    public CharSequenceInputStream(java.lang.CharSequence arg0, java.nio.charset.Charset arg1, int arg2) {
        // Байткод инструкций: 55
        // Строковые константы: "Buffer size ", " is less than maxBytesPerChar "
        // Вызовы методов: java.io.InputStream.<init>, java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, java.nio.charset.CharsetEncoder.maxBytesPerChar и другие...
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPLACE, org.apache.commons.io.input.CharSequenceInputStream.encoder, org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.cbuf, org.apache.commons.io.input.CharSequenceInputStream.mark_cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharSequenceInputStream(java.lang.CharSequence arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.io.input.CharSequenceInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharSequenceInputStream(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.CharSequenceInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharSequenceInputStream(java.lang.CharSequence arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.CharSequenceInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fillBuffer() throws java.nio.charset.CharacterCodingException {
        // Байткод инструкций: 24
        // Вызовы методов: java.nio.ByteBuffer.compact, java.nio.charset.CharsetEncoder.encode, java.nio.charset.CoderResult.isError, java.nio.charset.CoderResult.throwException, java.nio.ByteBuffer.flip
        // Доступ к полям: org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.encoder, org.apache.commons.io.input.CharSequenceInputStream.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 115
        // Строковые константы: "Byte array is null", "Array Size=", ", offset=" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get, org.apache.commons.io.input.CharSequenceInputStream.fillBuffer, java.nio.CharBuffer.hasRemaining
        // Доступ к полям: org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.CharSequenceInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.io.input.CharSequenceInputStream.available, org.apache.commons.io.input.CharSequenceInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.CharBuffer.remaining
        // Доступ к полям: org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.nio.CharBuffer.position, java.nio.ByteBuffer.position, java.nio.CharBuffer.mark, java.nio.ByteBuffer.mark
        // Доступ к полям: org.apache.commons.io.input.CharSequenceInputStream.cbuf, org.apache.commons.io.input.CharSequenceInputStream.mark_cbuf, org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.mark_bbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 87
        // Строковые константы: "Unexpected CharBuffer postion:...", " ", "expected="
        // Вызовы методов: java.nio.CharBuffer.position, java.nio.charset.CharsetEncoder.reset, java.nio.CharBuffer.rewind, java.nio.ByteBuffer.rewind, java.nio.ByteBuffer.limit и другие...
        // Доступ к полям: org.apache.commons.io.input.CharSequenceInputStream.mark_cbuf, org.apache.commons.io.input.CharSequenceInputStream.cbuf, org.apache.commons.io.input.CharSequenceInputStream.encoder, org.apache.commons.io.input.CharSequenceInputStream.bbuf, org.apache.commons.io.input.CharSequenceInputStream.mark_bbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
