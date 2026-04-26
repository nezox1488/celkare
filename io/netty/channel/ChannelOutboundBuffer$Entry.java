package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelOutboundBuffer$Entry.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ChannelOutboundBuffer$Entry {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    private final io.netty.util.Recycler$Handle handle;
    io.netty.channel.ChannelOutboundBuffer$Entry next;
    java.lang.Object msg;
    java.nio.ByteBuffer[] bufs;
    java.nio.ByteBuffer buf;
    io.netty.channel.ChannelPromise promise;
    long progress;
    long total;
    int pendingSize;
    int count;
    boolean cancelled;

    // ========== МЕТОДЫ ==========

    private ChannelOutboundBuffer$Entry(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer$Entry.count, io.netty.channel.ChannelOutboundBuffer$Entry.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.ChannelOutboundBuffer$Entry newInstance(java.lang.Object arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.Recycler.get
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer$Entry.RECYCLER, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.channel.ChannelOutboundBuffer.CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD, io.netty.channel.ChannelOutboundBuffer$Entry.pendingSize, io.netty.channel.ChannelOutboundBuffer$Entry.total
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int cancel() {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.util.ReferenceCountUtil.safeRelease
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer$Entry.cancelled, io.netty.channel.ChannelOutboundBuffer$Entry.pendingSize, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.channel.ChannelOutboundBuffer$Entry.total
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void recycle() {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer$Entry.next, io.netty.channel.ChannelOutboundBuffer$Entry.bufs, io.netty.channel.ChannelOutboundBuffer$Entry.buf, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.channel.ChannelOutboundBuffer$Entry.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.channel.ChannelOutboundBuffer$Entry recycleAndGetNext() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer$Entry.recycle
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer$Entry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ChannelOutboundBuffer$Entry(io.netty.util.Recycler$Handle arg0, io.netty.channel.ChannelOutboundBuffer$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer$Entry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
