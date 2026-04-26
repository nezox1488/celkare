package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/UnixChannelUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UnixChannelUtil {

    // ========== МЕТОДЫ ==========

    private UnixChannelUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isBufferCopyNeededForWrite(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.UnixChannelUtil.isBufferCopyNeededForWrite
        // Доступ к полям: io.netty.channel.unix.Limits.IOV_MAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isBufferCopyNeededForWrite(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.isDirect, io.netty.buffer.ByteBuf.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.InetSocketAddress computeRemoteAddr(java.net.InetSocketAddress arg0, java.net.InetSocketAddress arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.net.InetSocketAddress.getHostString, java.net.InetSocketAddress.getAddress, java.net.InetAddress.getAddress, java.net.InetAddress.getByAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
