package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/InspectableFileCachedInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InspectableFileCachedInputStream extends it.unimi.dsi.fastutil.io.MeasurableInputStream implements it.unimi.dsi.fastutil.io.RepositionableStream, java.nio.channels.WritableByteChannel {

    // ========== ПОЛЯ ==========
    public static final boolean DEBUG = 0;
    public static final int DEFAULT_BUFFER_SIZE = 65536;
    public final byte[] buffer;
    public int inspectable;
    private final java.io.File overflowFile;
    private final java.io.RandomAccessFile randomAccessFile;
    private final java.nio.channels.FileChannel fileChannel;
    private long position;
    private long mark;
    private long writePosition;

    // ========== МЕТОДЫ ==========

    public InspectableFileCachedInputStream(int arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 55
        // Строковые константы: "Illegal buffer size ", "overflow", "rw"
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.overflowFile, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.buffer, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.randomAccessFile, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InspectableFileCachedInputStream(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InspectableFileCachedInputStream() throws java.io.IOException {
        // Байткод инструкций: 4
        // Числовые константы: 65536
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureOpen() throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "This ", " is closed"
        // Числовые константы: -1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "This ", " is closed"
        // Числовые константы: -1
        // Вызовы методов: java.nio.channels.FileChannel.isOpen, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getSimpleName
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.inspectable, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.writePosition, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int write(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen, java.nio.ByteBuffer.remaining, java.lang.Math.min, java.nio.ByteBuffer.get, java.nio.ByteBuffer.hasRemaining и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.inspectable, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.buffer, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.writePosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void truncate(long arg0) throws java.io.FileNotFoundException, java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Math.max, java.nio.channels.FileChannel.truncate
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.writePosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 4
        // Числовые константы: -1
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reopen() throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "This ", " is closed"
        // Вызовы методов: java.nio.channels.FileChannel.isOpen, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getSimpleName
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() throws java.io.IOException {
        // Байткод инструкций: 11
        // Числовые константы: -1
        // Вызовы методов: java.io.RandomAccessFile.close, java.io.File.delete
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.randomAccessFile, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.overflowFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.dispose, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 11
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.length, java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 123
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.length, it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.inspectable, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.buffer, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.length, java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.length, java.nio.channels.FileChannel.position, java.io.RandomAccessFile.read и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.inspectable, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.buffer, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.fileChannel, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.inspectable, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.writePosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long position() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void position(long arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.length, java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 11
        // Числовые константы: -1
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void mark(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "Mark has not been set"
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.ensureOpen, java.io.IOException.<init>, it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.position
        // Доступ к полям: it.unimi.dsi.fastutil.io.InspectableFileCachedInputStream.mark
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
