package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/RecvByteBufAllocator$DelegatingHandle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RecvByteBufAllocator$DelegatingHandle implements io.netty.channel.RecvByteBufAllocator$Handle {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.RecvByteBufAllocator$Handle delegate;

    // ========== МЕТОДЫ ==========

    public RecvByteBufAllocator$DelegatingHandle(io.netty.channel.RecvByteBufAllocator$Handle arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "delegate"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.channel.RecvByteBufAllocator$Handle delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf allocate(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.allocate
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int guess() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.guess
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.reset
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incMessagesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.incMessagesRead
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lastBytesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.lastBytesRead
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lastBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.lastBytesRead
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean continueReading() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.continueReading
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int attemptedBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void attemptedBytesRead(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readComplete() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.readComplete
        // Доступ к полям: io.netty.channel.RecvByteBufAllocator$DelegatingHandle.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
