package io.netty.channel.local;

// Декомпилировано с демаппингом из: io/netty/channel/local/LocalChannelRegistry.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LocalChannelRegistry {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ConcurrentMap boundChannels;

    // ========== МЕТОДЫ ==========

    static io.netty.channel.local.LocalAddress register(io.netty.channel.Channel arg0, io.netty.channel.local.LocalAddress arg1, java.net.SocketAddress arg2) {
        // Байткод инструкций: 61
        // Строковые константы: "already bound", "unsupported address type: ", "address already in use by: "
        // Вызовы методов: io.netty.channel.ChannelException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.channel.local.LocalAddress.ANY, io.netty.channel.local.LocalChannelRegistry.boundChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.Channel get(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: io.netty.channel.local.LocalChannelRegistry.boundChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void unregister(io.netty.channel.local.LocalAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: io.netty.channel.local.LocalChannelRegistry.boundChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LocalChannelRegistry() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
