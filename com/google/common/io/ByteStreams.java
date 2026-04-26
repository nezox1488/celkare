package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteStreams.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ByteStreams {

    // ========== ПОЛЯ ==========
    private static final int ZERO_COPY_CHUNK_SIZE = 524288;
    private static final java.io.OutputStream NULL_OUTPUT_STREAM;

    // ========== МЕТОДЫ ==========

    static byte[] createBuffer() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ByteStreams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long copy(java.io.InputStream arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.ByteStreams.createBuffer, java.io.InputStream.read, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copy(java.nio.channels.ReadableByteChannel arg0, java.nio.channels.WritableByteChannel arg1) throws java.io.IOException {
        // Байткод инструкций: 80
        // Числовые константы: 524288
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.nio.channels.FileChannel.position, java.nio.channels.FileChannel.transferTo, java.nio.channels.FileChannel.size, com.google.common.io.ByteStreams.createBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static byte[] toByteArray(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.InputStream.available, java.lang.Math.max, java.io.ByteArrayOutputStream.<init>, com.google.common.io.ByteStreams.copy, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] toByteArray(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 74
        // Вызовы методов: java.io.InputStream.read, java.util.Arrays.copyOf, com.google.common.io.ByteStreams$FastByteArrayOutputStream.<init>, com.google.common.io.ByteStreams$FastByteArrayOutputStream.write, com.google.common.io.ByteStreams.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long exhaust(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Числовые константы: -1
        // Вызовы методов: com.google.common.io.ByteStreams.createBuffer, java.io.InputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static com.google.common.io.ByteArrayDataInput newDataInput(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, com.google.common.io.ByteStreams.newDataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteArrayDataInput newDataInput(byte[] arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndex, java.io.ByteArrayInputStream.<init>, com.google.common.io.ByteStreams.newDataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteArrayDataInput newDataInput(java.io.ByteArrayInputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.ByteStreams$ByteArrayDataInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteArrayDataOutput newDataOutput() {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, com.google.common.io.ByteStreams.newDataOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteArrayDataOutput newDataOutput(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Invalid size: %s"
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, java.io.ByteArrayOutputStream.<init>, com.google.common.io.ByteStreams.newDataOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteArrayDataOutput newDataOutput(java.io.ByteArrayOutputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.ByteStreams$ByteArrayDataOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.OutputStream nullOutputStream() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.ByteStreams.NULL_OUTPUT_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream limit(java.io.InputStream arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.ByteStreams$LimitedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void readFully(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.ByteStreams.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void readFully(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "reached end of stream after re...", " bytes; ", " bytes expected"
        // Вызовы методов: com.google.common.io.ByteStreams.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void skipFully(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "reached end of stream after sk...", " bytes; ", " bytes expected"
        // Вызовы методов: com.google.common.io.ByteStreams.skipUpTo, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long skipUpTo(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 49
        // Числовые константы: -1
        // Вызовы методов: com.google.common.io.ByteStreams.createBuffer, com.google.common.io.ByteStreams.skipSafely, java.lang.Math.min, java.io.InputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long skipSafely(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.InputStream.available, java.lang.Math.min, java.io.InputStream.skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.Object readBytes(java.io.InputStream arg0, com.google.common.io.ByteProcessor arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.ByteStreams.createBuffer, java.io.InputStream.read, com.google.common.io.ByteProcessor.processBytes, com.google.common.io.ByteProcessor.getResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int read(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "len is negative"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.IndexOutOfBoundsException.<init>, java.io.InputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
