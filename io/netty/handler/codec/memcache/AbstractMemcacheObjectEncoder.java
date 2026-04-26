package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/AbstractMemcacheObjectEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractMemcacheObjectEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private boolean expectingMoreContent;

    // ========== МЕТОДЫ ==========

    public AbstractMemcacheObjectEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 70
        // Строковые константы: "unexpected message type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.memcache.AbstractMemcacheObjectEncoder.expectingMoreContent, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract io.netty.buffer.ByteBuf encodeMessage(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.memcache.MemcacheMessage arg1);

    private static int contentLength(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "unexpected message type: "
        // Вызовы методов: io.netty.handler.codec.memcache.MemcacheContent.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.FileRegion.count, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.Object encodeAndRetain(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "unexpected message type: "
        // Вызовы методов: io.netty.buffer.ByteBuf.retain, io.netty.handler.codec.memcache.MemcacheContent.content, io.netty.channel.FileRegion.retain, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
