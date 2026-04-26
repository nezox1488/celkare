package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelMetadata.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ChannelMetadata {

    // ========== ПОЛЯ ==========
    private final boolean hasDisconnect;
    private final int defaultMaxMessagesPerRead;

    // ========== МЕТОДЫ ==========

    public ChannelMetadata(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelMetadata.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChannelMetadata(boolean arg0, int arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "defaultMaxMessagesPerRead: ", " (expected > 0)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.ChannelMetadata.hasDisconnect, io.netty.channel.ChannelMetadata.defaultMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasDisconnect() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelMetadata.hasDisconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int defaultMaxMessagesPerRead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelMetadata.defaultMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
