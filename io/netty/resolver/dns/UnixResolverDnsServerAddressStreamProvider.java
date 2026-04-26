package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/UnixResolverDnsServerAddressStreamProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UnixResolverDnsServerAddressStreamProvider implements io.netty.resolver.dns.DnsServerAddressStreamProvider {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.String ETC_RESOLV_CONF_FILE = "/etc/resolv.conf";
    private static final java.lang.String ETC_RESOLVER_DIR = "/etc/resolver";
    private static final java.lang.String NAMESERVER_ROW_LABEL = "nameserver";
    private static final java.lang.String SORTLIST_ROW_LABEL = "sortlist";
    private static final java.lang.String OPTIONS_ROW_LABEL = "options";
    private static final java.lang.String DOMAIN_ROW_LABEL = "domain";
    private static final java.lang.String PORT_ROW_LABEL = "port";
    private static final java.lang.String NDOTS_LABEL = "ndots:";
    static final int DEFAULT_NDOTS = 1;
    private final io.netty.resolver.dns.DnsServerAddresses defaultNameServerAddresses;
    private final java.util.Map domainToNameServerStreamMap;

    // ========== МЕТОДЫ ==========

    static io.netty.resolver.dns.DnsServerAddressStreamProvider parseSilently() {
        // Байткод инструкций: 37
        // Строковые константы: "/etc/resolv.conf", "/etc/resolver", "failed to parse {} and/or {}" и еще 2
        // Вызовы методов: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.<init>, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.mayOverrideNameServers, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.INSTANCE, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public UnixResolverDnsServerAddressStreamProvider(java.io.File arg0, java.io.File[] arg1) throws java.io.IOException {
        // Байткод инструкций: 81
        // Строковые константы: "etcResolvConf", " didn't provide any name serve..."
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parse, java.io.File.getName, java.util.Map.get и другие...
        // Доступ к полям: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.domainToNameServerStreamMap, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.defaultNameServerAddresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnixResolverDnsServerAddressStreamProvider(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.File.<init>, java.io.File.listFiles, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsServerAddressStream nameServerAddressStream(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, io.netty.resolver.dns.DnsServerAddresses.stream, java.util.Map.get, java.lang.String.substring
        // Доступ к полям: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.defaultNameServerAddresses, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.domainToNameServerStreamMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean mayOverrideNameServers() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.isEmpty, io.netty.resolver.dns.DnsServerAddresses.stream, io.netty.resolver.dns.DnsServerAddressStream.next
        // Доступ к полям: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.domainToNameServerStreamMap, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.defaultNameServerAddresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.Map parse(java.io.File[] arg0) throws java.io.IOException {
        // Байткод инструкций: 292
        // Строковые константы: "nameserver", "nameserver", "error parsing label nameserver..." и еще 14
        // Вызовы методов: java.util.HashMap.<init>, java.io.File.isFile, java.io.FileReader.<init>, java.io.BufferedReader.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void putIfAbsent(java.util.Map arg0, java.lang.String arg1, java.util.List arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sequential, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void putIfAbsent(java.util.Map arg0, java.lang.String arg1, io.netty.resolver.dns.DnsServerAddresses arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "Domain name {} already maps to..."
        // Вызовы методов: java.util.Map.put, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int parseEtcResolverFirstNdots() throws java.io.IOException {
        // Байткод инструкций: 6
        // Строковые константы: "/etc/resolv.conf"
        // Вызовы методов: java.io.File.<init>, io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parseEtcResolverFirstNdots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int parseEtcResolverFirstNdots(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 91
        // Строковые константы: "options", "ndots:", "ndots:"
        // Вызовы методов: java.io.FileReader.<init>, java.io.BufferedReader.<init>, java.io.BufferedReader.readLine, java.lang.String.startsWith, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
