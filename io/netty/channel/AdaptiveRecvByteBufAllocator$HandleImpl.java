package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AdaptiveRecvByteBufAllocator$HandleImpl.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AdaptiveRecvByteBufAllocator$HandleImpl extends io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle {

    // ========== ПОЛЯ ==========
    private final int minIndex;
    private final int maxIndex;
    private int index;
    private int nextReceiveBufferSize;
    private boolean decreaseNow;
    final io.netty.channel.AdaptiveRecvByteBufAllocator this$0;

    // ========== МЕТОДЫ ==========

    public AdaptiveRecvByteBufAllocator$HandleImpl(io.netty.channel.AdaptiveRecvByteBufAllocator arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.<init>, io.netty.channel.AdaptiveRecvByteBufAllocator.access$000, io.netty.channel.AdaptiveRecvByteBufAllocator.access$100
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.this$0, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.minIndex, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.maxIndex, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.index, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.nextReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lastBytesRead(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.attemptedBytesRead, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.record, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.lastBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int guess() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.nextReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void record(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator.access$100, java.lang.Math.max, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.index, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.decreaseNow, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.minIndex, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.nextReceiveBufferSize, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.maxIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readComplete() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.totalBytesRead, io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.record
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
