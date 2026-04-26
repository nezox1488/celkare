package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueRecvByteAllocatorHandle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class KQueueRecvByteAllocatorHandle implements io.netty.channel.RecvByteBufAllocator$ExtendedHandle {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.RecvByteBufAllocator$ExtendedHandle delegate;
    private final io.netty.util.UncheckedBooleanSupplier defaultMaybeMoreDataSupplier;
    private boolean overrideGuess;
    private boolean readEOF;
    private long numberBytesPending;

    // ========== МЕТОДЫ ==========

    KQueueRecvByteAllocatorHandle(io.netty.channel.RecvByteBufAllocator$ExtendedHandle arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "handle"
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle$1.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.defaultMaybeMoreDataSupplier, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int guess() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.guess0, io.netty.channel.RecvByteBufAllocator$ExtendedHandle.guess
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.overrideGuess, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.getRcvAllocTransportProvidesGuess, io.netty.channel.RecvByteBufAllocator$ExtendedHandle.reset
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.overrideGuess, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incMessagesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.incMessagesRead
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf allocate(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.guess0, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.channel.RecvByteBufAllocator$ExtendedHandle.allocate
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.overrideGuess, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void lastBytesRead(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Math.max, io.netty.channel.RecvByteBufAllocator$ExtendedHandle.lastBytesRead
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.numberBytesPending, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lastBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.lastBytesRead
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void attemptedBytesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int attemptedBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void readComplete() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.readComplete
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean continueReading(io.netty.util.UncheckedBooleanSupplier arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.continueReading
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean continueReading() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$ExtendedHandle.continueReading
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.delegate, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.defaultMaybeMoreDataSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void readEOF() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.readEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void numberBytesPending(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.numberBytesPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean maybeMoreDataToRead() {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.numberBytesPending, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.readEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int guess0() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.numberBytesPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
