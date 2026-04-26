package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/DatagramSocketAddress.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DatagramSocketAddress extends java.net.InetSocketAddress {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3094819287843178401;
    private final int receivedAmount;
    private final io.netty.channel.unix.DatagramSocketAddress localAddress;

    // ========== МЕТОДЫ ==========

    DatagramSocketAddress(java.lang.String arg0, int arg1, int arg2, io.netty.channel.unix.DatagramSocketAddress arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.net.InetSocketAddress.<init>
        // Доступ к полям: io.netty.channel.unix.DatagramSocketAddress.receivedAmount, io.netty.channel.unix.DatagramSocketAddress.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.unix.DatagramSocketAddress localAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.DatagramSocketAddress.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int receivedAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.DatagramSocketAddress.receivedAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
