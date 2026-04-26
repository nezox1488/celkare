package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsQueryContextManager.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DnsQueryContextManager {

    // ========== ПОЛЯ ==========
    final java.util.Map map;

    // ========== МЕТОДЫ ==========

    DnsQueryContextManager() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContextManager.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int add(io.netty.resolver.dns.DnsQueryContext arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "query ID space exhausted: "
        // Числовые константы: 65535, 131070, 65535, 131070
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContext.nameServerAddr, io.netty.resolver.dns.DnsQueryContextManager.getOrCreateContextMap, io.netty.util.internal.PlatformDependent.threadLocalRandom, java.util.Random.nextInt, io.netty.util.collection.IntObjectMap.containsKey и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.resolver.dns.DnsQueryContext get(java.net.InetSocketAddress arg0, int arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContextManager.getContextMap, io.netty.util.collection.IntObjectMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.resolver.dns.DnsQueryContext remove(java.net.InetSocketAddress arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.resolver.dns.DnsQueryContextManager.getContextMap, io.netty.util.collection.IntObjectMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.collection.IntObjectMap getContextMap(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContextManager.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.collection.IntObjectMap getOrCreateContextMap(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 119
        // Вызовы методов: java.util.Map.get, io.netty.util.collection.IntObjectHashMap.<init>, java.net.InetSocketAddress.getAddress, java.net.InetSocketAddress.getPort, java.util.Map.put и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsQueryContextManager.map, io.netty.util.NetUtil.LOCALHOST6, io.netty.util.NetUtil.LOCALHOST4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.Inet6Address toCompactAddress(java.net.Inet4Address arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: java.net.Inet4Address.getAddress, java.net.InetAddress.getByAddress, java.lang.Error.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.Inet4Address toIPv4Address(java.net.Inet6Address arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.net.Inet6Address.getAddress, java.net.InetAddress.getByAddress, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
