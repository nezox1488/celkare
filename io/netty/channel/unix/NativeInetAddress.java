package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/NativeInetAddress.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NativeInetAddress {

    // ========== ПОЛЯ ==========
    private static final byte[] IPV4_MAPPED_IPV6_PREFIX;
    final byte[] address;
    final int scopeId;

    // ========== МЕТОДЫ ==========

    public static io.netty.channel.unix.NativeInetAddress newInstance(java.net.InetAddress arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.net.InetAddress.getAddress, java.net.Inet6Address.getScopeId, io.netty.channel.unix.NativeInetAddress.<init>, io.netty.channel.unix.NativeInetAddress.ipv4MappedIpv6Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NativeInetAddress(byte[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.unix.NativeInetAddress.address, io.netty.channel.unix.NativeInetAddress.scopeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NativeInetAddress(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.NativeInetAddress.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] address() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.NativeInetAddress.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int scopeId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.NativeInetAddress.scopeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte[] ipv4MappedIpv6Address(byte[] arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: io.netty.channel.unix.NativeInetAddress.IPV4_MAPPED_IPV6_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetSocketAddress address(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 70
        // Строковые константы: "Should never happen"
        // Вызовы методов: io.netty.channel.unix.NativeInetAddress.decodeInt, java.lang.System.arraycopy, java.net.InetAddress.getByAddress, java.net.Inet6Address.getByAddress, java.lang.Error.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int decodeInt(byte[] arg0, int arg1) {
        // Байткод инструкций: 36
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
