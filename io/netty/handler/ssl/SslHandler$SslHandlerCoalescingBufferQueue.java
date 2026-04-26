package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SslHandler$SslHandlerCoalescingBufferQueue extends io.netty.channel.AbstractCoalescingBufferQueue {

    // ========== ПОЛЯ ==========
    final io.netty.handler.ssl.SslHandler this$0;

    // ========== МЕТОДЫ ==========

    SslHandler$SslHandlerCoalescingBufferQueue(io.netty.handler.ssl.SslHandler arg0, io.netty.channel.Channel arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf compose(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.numComponents, io.netty.buffer.CompositeByteBuf.internalComponent, io.netty.handler.ssl.SslHandler.access$1600, io.netty.buffer.CompositeByteBuf.addComponent, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.copyAndCompose
        // Доступ к полям: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.this$0, io.netty.handler.ssl.SslHandler.wrapDataSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf composeFirst(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.release, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf removeEmptyValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
