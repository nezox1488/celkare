package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultMaxBytesRecvByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultMaxBytesRecvByteBufAllocator implements io.netty.channel.MaxBytesRecvByteBufAllocator {

    // ========== ПОЛЯ ==========
    private volatile int maxBytesPerRead;
    private volatile int maxBytesPerIndividualRead;

    // ========== МЕТОДЫ ==========

    public DefaultMaxBytesRecvByteBufAllocator() {
        // Байткод инструкций: 5
        // Числовые константы: 65536, 65536
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultMaxBytesRecvByteBufAllocator(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.checkMaxBytesPerReadPair
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.RecvByteBufAllocator$Handle newHandle() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator$HandleImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxBytesPerRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.DefaultMaxBytesRecvByteBufAllocator maxBytesPerRead(int arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "maxBytesPerRead: ", " (expected: > 0)", "maxBytesPerRead cannot be less..." и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead и другие...
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxBytesPerIndividualRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.DefaultMaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "maxBytesPerIndividualRead: ", " (expected: > 0)", "maxBytesPerIndividualRead cann..." и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead и другие...
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.util.Map$Entry maxBytesPerReadPair() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.valueOf, java.util.AbstractMap$SimpleEntry.<init>
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkMaxBytesPerReadPair(int arg0, int arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "maxBytesPerRead: ", " (expected: > 0)", "maxBytesPerIndividualRead: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.DefaultMaxBytesRecvByteBufAllocator maxBytesPerReadPair(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.checkMaxBytesPerReadPair
        // Доступ к полям: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead, io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.MaxBytesRecvByteBufAllocator maxBytesPerReadPair(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerReadPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.MaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerIndividualRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.MaxBytesRecvByteBufAllocator maxBytesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.maxBytesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
