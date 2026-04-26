package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/PendingBytesTracker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class PendingBytesTracker implements io.netty.channel.MessageSizeEstimator$Handle {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.MessageSizeEstimator$Handle estimatorHandle;

    // ========== МЕТОДЫ ==========

    private PendingBytesTracker(io.netty.channel.MessageSizeEstimator$Handle arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "estimatorHandle"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.PendingBytesTracker.estimatorHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int size(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.MessageSizeEstimator$Handle.size
        // Доступ к полям: io.netty.channel.PendingBytesTracker.estimatorHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract void incrementPendingOutboundBytes(long arg0);

    public abstract void decrementPendingOutboundBytes(long arg0);

    static io.netty.channel.PendingBytesTracker newTracker(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker.<init>, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.Channel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PendingBytesTracker(io.netty.channel.MessageSizeEstimator$Handle arg0, io.netty.channel.PendingBytesTracker$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.PendingBytesTracker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
