package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DefaultMaxMessagesRecvByteBufAllocator implements io.netty.channel.MaxMessagesRecvByteBufAllocator {

    // ========== ПОЛЯ ==========
    private volatile int maxMessagesPerRead;
    private volatile boolean respectMaybeMoreData;

    // ========== МЕТОДЫ ==========

    public DefaultMaxMessagesRecvByteBufAllocator() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultMaxMessagesRecvByteBufAllocator(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.maxMessagesPerRead
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int maxMessagesPerRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.maxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.MaxMessagesRecvByteBufAllocator maxMessagesPerRead(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "maxMessagesPerRead: ", " (expected: > 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.maxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator respectMaybeMoreData(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean respectMaybeMoreData() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$000(io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
