package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/FastBufferedInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FastBufferedInputStream extends it.unimi.dsi.fastutil.io.MeasurableInputStream implements it.unimi.dsi.fastutil.io.RepositionableStream {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_BUFFER_SIZE = 8192;
    public static final java.util.EnumSet ALL_TERMINATORS;
    protected java.io.InputStream field14;
    protected byte[] buffer;
    protected int pos;
    protected long readBytes;
    protected int avail;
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

    public FastBufferedInputStream(java.io.InputStream arg0, byte[] arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "getChannel"
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.ensureBufferSize, java.lang.Object.getClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedInputStream.repositionableStream, it.unimi.dsi.fastutil.io.FastBufferedInputStream.measurableStream, it.unimi.dsi.fastutil.io.FastBufferedInputStream.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastBufferedInputStream(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.ensureBufferSize, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastBufferedInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean noMoreCharacters() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.noMoreCharacters
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 148
        // Вызовы методов: java.lang.System.arraycopy, java.io.InputStream.read, it.unimi.dsi.fastutil.io.FastBufferedInputStream.noMoreCharacters, java.lang.Math.min и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos, it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes, it.unimi.dsi.fastutil.io.FastBufferedInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readLine(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.readLine
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.ALL_TERMINATORS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readLine(byte[] arg0, java.util.EnumSet arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.readLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readLine(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.readLine
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.ALL_TERMINATORS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readLine(byte[] arg0, int arg1, int arg2, java.util.EnumSet arg3) throws java.io.IOException {
        // Байткод инструкций: 293
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.io.FastBufferedInputStream.noMoreCharacters, java.lang.System.arraycopy, java.util.EnumSet.contains и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos, it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes, it.unimi.dsi.fastutil.io.FastBufferedInputStream$LineTerminator.LF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void position(long arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Строковые константы: "position() can only be called ..."
        // Вызовы методов: it.unimi.dsi.fastutil.io.RepositionableStream.position, java.nio.channels.FileChannel.position, java.lang.UnsupportedOperationException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes, it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos, it.unimi.dsi.fastutil.io.FastBufferedInputStream.repositionableStream, it.unimi.dsi.fastutil.io.FastBufferedInputStream.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long position() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableStream.length, java.nio.channels.FileChannel.size, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.measurableStream, it.unimi.dsi.fastutil.io.FastBufferedInputStream.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long skipByReading(long arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.read
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 102
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.skipByReading, java.io.InputStream.skip, java.io.InputStream.read и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos, it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes, it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, java.lang.System.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 12
        // Числовые константы: 2147483647
        // Вызовы методов: java.io.InputStream.available, java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, java.lang.System.in, it.unimi.dsi.fastutil.io.FastBufferedInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() {
        // Байткод инструкций: 20
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastBufferedInputStream.is, it.unimi.dsi.fastutil.io.FastBufferedInputStream.readBytes, it.unimi.dsi.fastutil.io.FastBufferedInputStream.avail, it.unimi.dsi.fastutil.io.FastBufferedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
