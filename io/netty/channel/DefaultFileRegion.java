package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultFileRegion.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultFileRegion extends io.netty.util.AbstractReferenceCounted implements io.netty.channel.FileRegion {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.io.File field11;
    private final long position;
    private final long count;
    private long transferred;
    private java.nio.channels.FileChannel file;

    // ========== МЕТОДЫ ==========

    public DefaultFileRegion(java.nio.channels.FileChannel arg0, long arg1, long arg2) {
        // Байткод инструкций: 57
        // Строковые константы: "file", "position must be >= 0 but was ", "count must be >= 0 but was "
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.channel.DefaultFileRegion.file, io.netty.channel.DefaultFileRegion.position, io.netty.channel.DefaultFileRegion.count, io.netty.channel.DefaultFileRegion.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultFileRegion(java.io.File arg0, long arg1, long arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "f", "position must be >= 0 but was ", "count must be >= 0 but was "
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.channel.DefaultFileRegion.position, io.netty.channel.DefaultFileRegion.count, io.netty.channel.DefaultFileRegion.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.channel.DefaultFileRegion.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void open() throws java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "r"
        // Вызовы методов: io.netty.channel.DefaultFileRegion.isOpen, io.netty.channel.DefaultFileRegion.refCnt, java.io.RandomAccessFile.<init>, java.io.RandomAccessFile.getChannel
        // Доступ к полям: io.netty.channel.DefaultFileRegion.f, io.netty.channel.DefaultFileRegion.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long position() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultFileRegion.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long count() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultFileRegion.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long transfered() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultFileRegion.transferred
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long transferred() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultFileRegion.transferred
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long transferTo(java.nio.channels.WritableByteChannel arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 77
        // Строковые константы: "position out of range: ", " (expected: 0 - "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.channel.DefaultFileRegion.refCnt и другие...
        // Доступ к полям: io.netty.channel.DefaultFileRegion.count, io.netty.channel.DefaultFileRegion.file, io.netty.channel.DefaultFileRegion.position, io.netty.channel.DefaultFileRegion.transferred
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void deallocate() {
        // Байткод инструкций: 26
        // Строковые константы: "Failed to close a file."
        // Вызовы методов: java.nio.channels.FileChannel.close, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.DefaultFileRegion.file, io.netty.channel.DefaultFileRegion.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.FileRegion retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.FileRegion retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.FileRegion touch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.FileRegion touch(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultFileRegion.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultFileRegion.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultFileRegion.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultFileRegion.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
