package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/FastBufferedOutputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FastBufferedOutputStream extends it.unimi.dsi.fastutil.io.MeasurableOutputStream implements it.unimi.dsi.fastutil.io.RepositionableStream {

    // ========== ПОЛЯ ==========
    private static final boolean ASSERTS = 0;
    public static final int DEFAULT_BUFFER_SIZE = 8192;
    protected byte[] buffer;
    protected int pos;
    protected int avail;
    protected java.io.OutputStream field15;
    private java.nio.channels.FileChannel fileChannel;
    private it.unimi.dsi.fastutil.io.RepositionableStream repositionableStream;
    private it.unimi.dsi.fastutil.io.MeasurableStream measurableStream;

    // ========== МЕТОДЫ ==========

    private static int ensureBufferSize(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Illegal buffer size: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public FastBufferedOutputStream(java.io.OutputStream arg0, byte[] arg1) {
        // Байткод инструкций: 67
        // Строковые константы: "getChannel"
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.ensureBufferSize, java.lang.Object.getClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.os, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.repositionableStream, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.measurableStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastBufferedOutputStream(java.io.OutputStream arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.ensureBufferSize, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastBufferedOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dumpBuffer(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.os, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.dumpBuffer
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.dumpBuffer, java.io.OutputStream.write, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.os, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.dumpBuffer, java.io.OutputStream.flush
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.flush, java.io.OutputStream.close
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.os, java.lang.System.out, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long position() throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "position() can only be called ..."
        // Вызовы методов: it.unimi.dsi.fastutil.io.RepositionableStream.position, it.unimi.dsi.fastutil.io.MeasurableStream.position, java.nio.channels.FileChannel.position, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.repositionableStream, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.pos, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.measurableStream, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void position(long arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "position() can only be called ..."
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.flush, it.unimi.dsi.fastutil.io.RepositionableStream.position, java.nio.channels.FileChannel.position, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.repositionableStream, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.flush, it.unimi.dsi.fastutil.io.MeasurableStream.length, java.nio.channels.FileChannel.size, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.measurableStream, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
