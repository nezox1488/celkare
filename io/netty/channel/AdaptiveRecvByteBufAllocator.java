package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AdaptiveRecvByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AdaptiveRecvByteBufAllocator extends io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_MINIMUM = 64;
    static final int DEFAULT_INITIAL = 1024;
    static final int DEFAULT_MAXIMUM = 65536;
    private static final int INDEX_INCREMENT = 4;
    private static final int INDEX_DECREMENT = 1;
    private static final int[] SIZE_TABLE;
    public static final io.netty.channel.AdaptiveRecvByteBufAllocator DEFAULT;
    private final int minIndex;
    private final int maxIndex;
    private final int initial;

    // ========== МЕТОДЫ ==========

    private static int getSizeTableIndex(int arg0) {
        // Байткод инструкций: 66
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator.SIZE_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public AdaptiveRecvByteBufAllocator() {
        // Байткод инструкций: 6
        // Числовые константы: 65536
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AdaptiveRecvByteBufAllocator(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 91
        // Строковые константы: "minimum: ", "initial: ", "maximum: "
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator.SIZE_TABLE, io.netty.channel.AdaptiveRecvByteBufAllocator.minIndex, io.netty.channel.AdaptiveRecvByteBufAllocator.maxIndex, io.netty.channel.AdaptiveRecvByteBufAllocator.initial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.RecvByteBufAllocator$Handle newHandle() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator$HandleImpl.<init>
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator.minIndex, io.netty.channel.AdaptiveRecvByteBufAllocator.maxIndex, io.netty.channel.AdaptiveRecvByteBufAllocator.initial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AdaptiveRecvByteBufAllocator respectMaybeMoreData(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator respectMaybeMoreData(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator.respectMaybeMoreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator.getSizeTableIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AdaptiveRecvByteBufAllocator.SIZE_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
