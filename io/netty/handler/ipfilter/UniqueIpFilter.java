package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/UniqueIpFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UniqueIpFilter extends io.netty.handler.ipfilter.AbstractRemoteAddressFilter {

    // ========== ПОЛЯ ==========
    private final java.util.Set connected;

    // ========== МЕТОДЫ ==========

    public UniqueIpFilter() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ipfilter.AbstractRemoteAddressFilter.<init>, io.netty.util.internal.ConcurrentSet.<init>
        // Доступ к полям: io.netty.handler.ipfilter.UniqueIpFilter.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean accept(io.netty.channel.ChannelHandlerContext arg0, java.net.InetSocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: java.net.InetSocketAddress.getAddress, java.util.Set.contains, java.util.Set.add, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.closeFuture
        // Доступ к полям: io.netty.handler.ipfilter.UniqueIpFilter.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean accept(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ipfilter.UniqueIpFilter.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Set access$000(io.netty.handler.ipfilter.UniqueIpFilter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ipfilter.UniqueIpFilter.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
