package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/DefaultHostsFileEntriesResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultHostsFileEntriesResolver implements io.netty.resolver.HostsFileEntriesResolver {

    // ========== ПОЛЯ ==========
    private final java.util.Map inet4Entries;
    private final java.util.Map inet6Entries;

    // ========== МЕТОДЫ ==========

    public DefaultHostsFileEntriesResolver() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.HostsFileParser.parseSilently, io.netty.resolver.DefaultHostsFileEntriesResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHostsFileEntriesResolver(io.netty.resolver.HostsFileEntries arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, io.netty.resolver.HostsFileEntries.inet4Entries, io.netty.resolver.HostsFileEntries.inet6Entries
        // Доступ к полям: io.netty.resolver.DefaultHostsFileEntriesResolver.inet4Entries, io.netty.resolver.DefaultHostsFileEntriesResolver.inet6Entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetAddress address(java.lang.String arg0, io.netty.resolver.ResolvedAddressTypes arg1) {
        // Байткод инструкций: 74
        // Строковые константы: "Unknown ResolvedAddressTypes "
        // Вызовы методов: io.netty.resolver.DefaultHostsFileEntriesResolver.normalize, io.netty.resolver.ResolvedAddressTypes.ordinal, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.resolver.DefaultHostsFileEntriesResolver$1.$SwitchMap$io$netty$resolver$ResolvedAddressTypes, io.netty.resolver.DefaultHostsFileEntriesResolver.inet4Entries, io.netty.resolver.DefaultHostsFileEntriesResolver.inet6Entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String normalize(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
