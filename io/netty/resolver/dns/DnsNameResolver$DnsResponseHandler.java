package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsNameResolver$DnsResponseHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DnsNameResolver$DnsResponseHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.Promise channelActivePromise;
    final io.netty.resolver.dns.DnsNameResolver this$0;

    // ========== МЕТОДЫ ==========

    DnsNameResolver$DnsResponseHandler(io.netty.resolver.dns.DnsNameResolver arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler.this$0, io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler.channelActivePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 75
        // Строковые константы: "{} RECEIVED: [{}: {}], {}", "{} Received a DNS response wit..."
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsResponse.id, io.netty.resolver.dns.DnsNameResolver.access$500, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, java.lang.Integer.valueOf, io.netty.handler.codec.dns.DatagramDnsResponse.sender и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler.this$0, io.netty.resolver.dns.DnsNameResolver.ch, io.netty.resolver.dns.DnsNameResolver.queryContextManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.channelActive, io.netty.channel.ChannelHandlerContext.channel, io.netty.util.concurrent.Promise.setSuccess
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler.channelActivePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Строковые константы: "{} Unexpected exception: "
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.access$500, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler.this$0, io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.concurrent.Promise access$300(io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver$DnsResponseHandler.channelActivePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
