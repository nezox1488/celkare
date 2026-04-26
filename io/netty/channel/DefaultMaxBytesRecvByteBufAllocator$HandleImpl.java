package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultMaxBytesRecvByteBufAllocator$HandleImpl.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultMaxBytesRecvByteBufAllocator$HandleImpl implements io.netty.channel.RecvByteBufAllocator$ExtendedHandle {

    // ========== ПОЛЯ ==========
    private int individualReadMax;
    private int bytesToRead;
    private int lastBytesRead;
    private int attemptBytesRead;
    private final io.netty.util.UncheckedBooleanSupplier defaultMaybeMoreSupplier;
    final io.netty.channel.DefaultMaxBytesRecvByteBufAllocator this$0;

    // ========== МЕТОДЫ ==========

    private DefaultMaxBytesRecvByteBufAllocator$HandleImpl(io.netty.channel.DefaultMaxBytesRecvByteBufAllocator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl$1.<init>
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.this$0, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.defaultMaybeMoreSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf allocate(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.guess, io.netty.buffer.ByteBufAllocator.ioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int guess() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.individualReadMax, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.bytesToRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.this$0, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.bytesToRead, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.individualReadMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incMessagesRead(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lastBytesRead(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.lastBytesRead, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.bytesToRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lastBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.lastBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean continueReading() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.continueReading
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.defaultMaybeMoreSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean continueReading(io.netty.util.UncheckedBooleanSupplier arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.UncheckedBooleanSupplier.get
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.bytesToRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void readComplete() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void attemptedBytesRead(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.attemptBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int attemptedBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.attemptBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.attemptBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.lastBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    DefaultMaxBytesRecvByteBufAllocator$HandleImpl(io.netty.channel.DefaultMaxBytesRecvByteBufAllocator arg0, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
