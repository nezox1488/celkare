package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle implements io.netty.channel.RecvByteBufAllocator$ExtendedHandle {

    // ========== ПОЛЯ ==========
    private io.netty.channel.ChannelConfig config;
    private int maxMessagePerRead;
    private int totalMessages;
    private int totalBytesRead;
    private int attemptedBytesRead;
    private int lastBytesRead;
    private final boolean respectMaybeMoreData;
    private final io.netty.util.UncheckedBooleanSupplier defaultMaybeMoreSupplier;
    final io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator this$0;

    // ========== МЕТОДЫ ==========

    public DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle(io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.access$000, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle$1.<init>
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.this$0, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.respectMaybeMoreData, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.defaultMaybeMoreSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.maxMessagesPerRead
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.config, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.this$0, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.maxMessagePerRead, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalBytesRead, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf allocate(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.guess, io.netty.buffer.ByteBufAllocator.ioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void incMessagesRead(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lastBytesRead(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.lastBytesRead, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int lastBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.lastBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean continueReading() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.continueReading
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.defaultMaybeMoreSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean continueReading(io.netty.util.UncheckedBooleanSupplier arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelConfig.isAutoRead, io.netty.util.UncheckedBooleanSupplier.get
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.config, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.respectMaybeMoreData, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalMessages, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.maxMessagePerRead, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void readComplete() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int attemptedBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.attemptedBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void attemptedBytesRead(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.attemptedBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int totalBytesRead() {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.totalBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.attemptedBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.lastBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
