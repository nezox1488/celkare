package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/CoalescingBufferQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CoalescingBufferQueue extends io.netty.channel.AbstractCoalescingBufferQueue {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.Channel channel;

    // ========== МЕТОДЫ ==========

    public CoalescingBufferQueue(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.CoalescingBufferQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CoalescingBufferQueue(io.netty.channel.Channel arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.CoalescingBufferQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CoalescingBufferQueue(io.netty.channel.Channel arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "channel"
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.CoalescingBufferQueue.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf remove(int arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.Channel.alloc, io.netty.channel.CoalescingBufferQueue.remove
        // Доступ к полям: io.netty.channel.CoalescingBufferQueue.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseAndFailAll(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.CoalescingBufferQueue.releaseAndFailAll
        // Доступ к полям: io.netty.channel.CoalescingBufferQueue.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf compose(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent, io.netty.channel.CoalescingBufferQueue.composeIntoComposite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf removeEmptyValue() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
