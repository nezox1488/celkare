package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/IovArray.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class IovArray implements io.netty.channel.ChannelOutboundBuffer$MessageProcessor {

    // ========== ПОЛЯ ==========
    private static final int ADDRESS_SIZE;
    private static final int IOV_SIZE;
    private static final int CAPACITY;
    private final long memoryAddress;
    private int count;
    private long size;
    private long maxBytes;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public IovArray() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.allocateMemory
        // Доступ к полям: io.netty.channel.unix.Limits.SSIZE_MAX, io.netty.channel.unix.IovArray.maxBytes, io.netty.channel.unix.IovArray.CAPACITY, io.netty.channel.unix.IovArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.channel.unix.IovArray.count, io.netty.channel.unix.IovArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.memoryAddress, io.netty.buffer.ByteBuf.readerIndex и другие...
        // Доступ к полям: io.netty.channel.unix.IovArray.count, io.netty.channel.unix.Limits.IOV_MAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean add(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 75
        // Вызовы методов: io.netty.channel.unix.IovArray.memoryAddress, io.netty.util.internal.PlatformDependent.putLong, java.lang.AssertionError.<init>, io.netty.util.internal.PlatformDependent.putInt и другие...
        // Доступ к полям: io.netty.channel.unix.IovArray.count, io.netty.channel.unix.IovArray.ADDRESS_SIZE, io.netty.channel.unix.IovArray.maxBytes, io.netty.channel.unix.IovArray.size, io.netty.channel.unix.IovArray.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int count() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.IovArray.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.IovArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void maxBytes(long arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "maxBytes"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, java.lang.Math.min
        // Доступ к полям: io.netty.channel.unix.Limits.SSIZE_MAX, io.netty.channel.unix.IovArray.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long maxBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.IovArray.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long memoryAddress(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.unix.IovArray.memoryAddress, io.netty.channel.unix.IovArray.IOV_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeMemory
        // Доступ к полям: io.netty.channel.unix.IovArray.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean processMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.unix.IovArray.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
