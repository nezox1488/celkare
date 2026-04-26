package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/SocketWritableByteChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SocketWritableByteChannel implements java.nio.channels.WritableByteChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.unix.FileDescriptor field193;

    // ========== МЕТОДЫ ==========

    protected SocketWritableByteChannel(io.netty.channel.unix.FileDescriptor arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "fd"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.unix.SocketWritableByteChannel.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int write(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 102
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.isDirect, io.netty.channel.unix.FileDescriptor.write, io.netty.channel.unix.SocketWritableByteChannel.alloc и другие...
        // Доступ к полям: io.netty.channel.unix.SocketWritableByteChannel.fd, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.isOpen
        // Доступ к полям: io.netty.channel.unix.SocketWritableByteChannel.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.close
        // Доступ к полям: io.netty.channel.unix.SocketWritableByteChannel.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.buffer.ByteBufAllocator alloc();

}
