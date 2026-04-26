package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsQueryContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DnsQueryContext {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.resolver.dns.DnsNameResolver parent;
    private final io.netty.util.concurrent.Promise promise;
    private final int field4;
    private final io.netty.handler.codec.dns.DnsQuestion question;
    private final io.netty.handler.codec.dns.DnsRecord[] additionals;
    private final io.netty.handler.codec.dns.DnsRecord optResource;
    private final java.net.InetSocketAddress nameServerAddr;
    private final boolean recursionDesired;
    private volatile io.netty.util.concurrent.ScheduledFuture timeoutFuture;

    // ========== МЕТОДЫ ==========

    DnsQueryContext(io.netty.resolver.dns.DnsNameResolver arg0, java.net.InetSocketAddress arg1, io.netty.handler.codec.dns.DnsQuestion arg2, io.netty.handler.codec.dns.DnsRecord[] arg3, io.netty.util.concurrent.Promise arg4) {
        // Байткод инструкций: 62
        // Строковые константы: "parent", "nameServerAddr", "question" и еще 2
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DnsNameResolver.isRecursionDesired, io.netty.resolver.dns.DnsQueryContextManager.add, io.netty.resolver.dns.DnsNameResolver.isOptResourceEnabled и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.parent, io.netty.resolver.dns.DnsQueryContext.nameServerAddr, io.netty.resolver.dns.DnsQueryContext.question, io.netty.resolver.dns.DnsQueryContext.additionals, io.netty.resolver.dns.DnsQueryContext.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.net.InetSocketAddress nameServerAddr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.nameServerAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.codec.dns.DnsQuestion question() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void query(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 92
        // Строковые константы: "{} WRITE: [{}: {}], {}"
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.question, io.netty.resolver.dns.DnsQueryContext.nameServerAddr, io.netty.handler.codec.dns.DatagramDnsQuery.<init>, io.netty.handler.codec.dns.DatagramDnsQuery.setRecursionDesired, io.netty.handler.codec.dns.DatagramDnsQuery.addRecord и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.id, io.netty.resolver.dns.DnsQueryContext.recursionDesired, io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.resolver.dns.DnsQueryContext.additionals, io.netty.handler.codec.dns.DnsSection.ADDITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendQuery(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.util.concurrent.Future.isDone, io.netty.resolver.dns.DnsQueryContext.writeQuery, io.netty.resolver.dns.DnsQueryContext$2.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.parent, io.netty.resolver.dns.DnsNameResolver.channelFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeQuery(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.socket.DatagramChannel.writeAndFlush, io.netty.channel.ChannelFuture.isDone, io.netty.resolver.dns.DnsQueryContext.onQueryWriteCompletion, io.netty.resolver.dns.DnsQueryContext$3.<init>, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.parent, io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void onQueryWriteCompletion(io.netty.channel.ChannelFuture arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "failed to send a query"
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.cause, io.netty.resolver.dns.DnsQueryContext.setFailure, io.netty.resolver.dns.DnsNameResolver.queryTimeoutMillis, io.netty.channel.socket.DatagramChannel.eventLoop
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.parent, io.netty.resolver.dns.DnsNameResolver.ch, java.util.concurrent.TimeUnit.MILLISECONDS, io.netty.resolver.dns.DnsQueryContext.timeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void finish(io.netty.channel.AddressedEnvelope arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Received a DNS response with i...", "Received a mismatching DNS res..."
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, io.netty.handler.codec.dns.DnsResponse.count, io.netty.util.internal.logging.InternalLogger.warn, io.netty.resolver.dns.DnsQueryContext.question, io.netty.handler.codec.dns.DnsResponse.recordAt
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.resolver.dns.DnsQueryContext.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setSuccess(io.netty.channel.AddressedEnvelope arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.nameServerAddr, io.netty.resolver.dns.DnsQueryContextManager.remove, io.netty.util.concurrent.ScheduledFuture.cancel, io.netty.util.concurrent.Promise.setUncancellable, io.netty.channel.AddressedEnvelope.retain
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.parent, io.netty.resolver.dns.DnsNameResolver.queryContextManager, io.netty.resolver.dns.DnsQueryContext.id, io.netty.resolver.dns.DnsQueryContext.timeoutFuture, io.netty.resolver.dns.DnsQueryContext.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setFailure(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "] ", " (no stack trace available)"
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.nameServerAddr, io.netty.resolver.dns.DnsQueryContextManager.remove, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.parent, io.netty.resolver.dns.DnsNameResolver.queryContextManager, io.netty.resolver.dns.DnsQueryContext.id, io.netty.resolver.dns.DnsQueryContext.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.resolver.dns.DnsQueryContext arg0, io.netty.handler.codec.dns.DnsQuery arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.writeQuery
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.concurrent.Promise access$100(io.netty.resolver.dns.DnsQueryContext arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContext.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(io.netty.resolver.dns.DnsQueryContext arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.onQueryWriteCompletion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.resolver.dns.DnsQueryContext arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
