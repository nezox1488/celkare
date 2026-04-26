package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/FixedRecvByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FixedRecvByteBufAllocator extends io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator {

    // ========== ПОЛЯ ==========
    private final int bufferSize;

    // ========== МЕТОДЫ ==========

    public FixedRecvByteBufAllocator(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "bufferSize must greater than 0..."
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.FixedRecvByteBufAllocator.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.RecvByteBufAllocator$Handle newHandle() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.FixedRecvByteBufAllocator$HandleImpl.<init>
        // Доступ к полям: io.netty.channel.FixedRecvByteBufAllocator.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.FixedRecvByteBufAllocator respectMaybeMoreData(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator respectMaybeMoreData(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.FixedRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
