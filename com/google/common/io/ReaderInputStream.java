package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ReaderInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ReaderInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.Reader reader;
    private final java.nio.charset.CharsetEncoder encoder;
    private final byte[] singleByte;
    private java.nio.CharBuffer charBuffer;
    private java.nio.ByteBuffer byteBuffer;
    private boolean endOfInput;
    private boolean draining;
    private boolean doneFlushing;

    // ========== МЕТОДЫ ==========

    ReaderInputStream(java.io.Reader arg0, java.nio.charset.Charset arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, com.google.common.io.ReaderInputStream.<init>
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPLACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ReaderInputStream(java.io.Reader arg0, java.nio.charset.CharsetEncoder arg1, int arg2) {
        // Байткод инструкций: 42
        // Строковые константы: "bufferSize must be positive: %..."
        // Вызовы методов: java.io.InputStream.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.nio.charset.CharsetEncoder.reset, java.nio.CharBuffer.allocate
        // Доступ к полям: com.google.common.io.ReaderInputStream.singleByte, com.google.common.io.ReaderInputStream.reader, com.google.common.io.ReaderInputStream.encoder, com.google.common.io.ReaderInputStream.charBuffer, com.google.common.io.ReaderInputStream.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: com.google.common.io.ReaderInputStream.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.io.ReaderInputStream.read, com.google.common.primitives.UnsignedBytes.toInt
        // Доступ к полям: com.google.common.io.ReaderInputStream.singleByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 126
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.io.ReaderInputStream.drain, java.nio.ByteBuffer.clear, java.nio.charset.CharsetEncoder.flush, java.nio.charset.CharsetEncoder.encode и другие...
        // Доступ к полям: com.google.common.io.ReaderInputStream.endOfInput, com.google.common.io.ReaderInputStream.draining, com.google.common.io.ReaderInputStream.doneFlushing, com.google.common.io.ReaderInputStream.byteBuffer, java.nio.charset.CoderResult.UNDERFLOW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.nio.CharBuffer grow(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.nio.CharBuffer.array, java.nio.CharBuffer.capacity, java.util.Arrays.copyOf, java.nio.CharBuffer.wrap, java.nio.CharBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readMoreChars() throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.io.ReaderInputStream.availableCapacity, java.nio.CharBuffer.position, java.nio.CharBuffer.compact, java.nio.CharBuffer.flip, com.google.common.io.ReaderInputStream.grow и другие...
        // Доступ к полям: com.google.common.io.ReaderInputStream.charBuffer, com.google.common.io.ReaderInputStream.reader, com.google.common.io.ReaderInputStream.endOfInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int availableCapacity(java.nio.Buffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.Buffer.capacity, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void startDraining(boolean arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.nio.ByteBuffer.flip, java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.capacity, java.nio.ByteBuffer.allocate
        // Доступ к полям: com.google.common.io.ReaderInputStream.byteBuffer, com.google.common.io.ReaderInputStream.draining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int drain(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.lang.Math.min, java.nio.ByteBuffer.get
        // Доступ к полям: com.google.common.io.ReaderInputStream.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
