package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultMessageSizeEstimator$HandleImpl.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultMessageSizeEstimator$HandleImpl implements io.netty.channel.MessageSizeEstimator$Handle {

    // ========== ПОЛЯ ==========
    private final int unknownSize;

    // ========== МЕТОДЫ ==========

    private DefaultMessageSizeEstimator$HandleImpl(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.DefaultMessageSizeEstimator$HandleImpl.unknownSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufHolder.content
        // Доступ к полям: io.netty.channel.DefaultMessageSizeEstimator$HandleImpl.unknownSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    DefaultMessageSizeEstimator$HandleImpl(int arg0, io.netty.channel.DefaultMessageSizeEstimator$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultMessageSizeEstimator$HandleImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
