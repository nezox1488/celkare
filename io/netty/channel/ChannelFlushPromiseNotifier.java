package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelFlushPromiseNotifier.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ChannelFlushPromiseNotifier {

    // ========== ПОЛЯ ==========
    private long writeCounter;
    private final java.util.Queue flushCheckpoints;
    private final boolean tryNotify;

    // ========== МЕТОДЫ ==========

    public ChannelFlushPromiseNotifier(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.flushCheckpoints, io.netty.channel.ChannelFlushPromiseNotifier.tryNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChannelFlushPromiseNotifier() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFlushPromiseNotifier add(io.netty.channel.ChannelPromise arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier add(io.netty.channel.ChannelPromise arg0, long arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "promise", "pendingDataSize must be >= 0 b..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.writeCounter, io.netty.channel.ChannelFlushPromiseNotifier.flushCheckpoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier increaseWriteCounter(long arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "delta must be >= 0 but was "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.writeCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long writeCounter() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.writeCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier notifyPromises() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.notifyPromises0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier notifyFlushFutures() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.notifyPromises
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier notifyPromises(java.lang.Throwable arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.notifyPromises, java.util.Queue.poll, io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint.promise, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.flushCheckpoints, io.netty.channel.ChannelFlushPromiseNotifier.tryNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier notifyFlushFutures(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.notifyPromises
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier notifyPromises(java.lang.Throwable arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.notifyPromises0, java.util.Queue.poll, io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint.promise, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.flushCheckpoints, io.netty.channel.ChannelFlushPromiseNotifier.tryNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFlushPromiseNotifier notifyFlushFutures(java.lang.Throwable arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelFlushPromiseNotifier.notifyPromises
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void notifyPromises0(java.lang.Throwable arg0) {
        // Байткод инструкций: 119
        // Числовые константы: 549755813888
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.peek, io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint.flushCheckpoint, java.util.Queue.size, java.util.Queue.remove и другие...
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier.flushCheckpoints, io.netty.channel.ChannelFlushPromiseNotifier.writeCounter, io.netty.channel.ChannelFlushPromiseNotifier.tryNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
