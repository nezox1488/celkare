package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsNameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DnsNameResolver extends io.netty.resolver.InetNameResolver {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.String LOCALHOST = "localhost";
    private static final java.net.InetAddress LOCALHOST_ADDRESS;
    private static final io.netty.handler.codec.dns.DnsRecord[] EMPTY_ADDITIONALS;
    private static final io.netty.handler.codec.dns.DnsRecordType[] IPV4_ONLY_RESOLVED_RECORD_TYPES;
    private static final io.netty.channel.socket.InternetProtocolFamily[] IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final io.netty.handler.codec.dns.DnsRecordType[] IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final io.netty.channel.socket.InternetProtocolFamily[] IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final io.netty.handler.codec.dns.DnsRecordType[] IPV6_ONLY_RESOLVED_RECORD_TYPES;
    private static final io.netty.channel.socket.InternetProtocolFamily[] IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final io.netty.handler.codec.dns.DnsRecordType[] IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final io.netty.channel.socket.InternetProtocolFamily[] IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    static final io.netty.resolver.ResolvedAddressTypes DEFAULT_RESOLVE_ADDRESS_TYPES;
    static final java.lang.String[] DEFAULT_SEARCH_DOMAINS;
    private static final int DEFAULT_NDOTS;
    private static final io.netty.handler.codec.dns.DatagramDnsResponseDecoder DECODER;
    private static final io.netty.handler.codec.dns.DatagramDnsQueryEncoder ENCODER;
    final io.netty.util.concurrent.Future channelFuture;
    final io.netty.channel.socket.DatagramChannel field129;
    final io.netty.resolver.dns.DnsQueryContextManager queryContextManager;
    private final io.netty.resolver.dns.DnsCache resolveCache;
    private final io.netty.resolver.dns.DnsCache authoritativeDnsServerCache;
    private final io.netty.util.concurrent.FastThreadLocal nameServerAddrStream;
    private final long queryTimeoutMillis;
    private final int maxQueriesPerResolve;
    private final io.netty.resolver.ResolvedAddressTypes resolvedAddressTypes;
    private final io.netty.channel.socket.InternetProtocolFamily[] resolvedInternetProtocolFamilies;
    private final boolean recursionDesired;
    private final int maxPayloadSize;
    private final boolean optResourceEnabled;
    private final io.netty.resolver.HostsFileEntriesResolver hostsFileEntriesResolver;
    private final io.netty.resolver.dns.DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
    private final java.lang.String[] searchDomains;
    private final int ndots;
    private final boolean supportsAAAARecords;
    private final boolean supportsARecords;
    private final io.netty.channel.socket.InternetProtocolFamily preferredAddressType;
    private final io.netty.handler.codec.dns.DnsRecordType[] resolveRecordTypes;
    private final boolean decodeIdn;
    private final io.netty.resolver.dns.DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DnsNameResolver(io.netty.channel.EventLoop arg0, io.netty.channel.ChannelFactory arg1, io.netty.resolver.dns.DnsCache arg2, io.netty.resolver.dns.DnsCache arg3, io.netty.resolver.dns.DnsQueryLifecycleObserverFactory arg4, long arg5, io.netty.resolver.ResolvedAddressTypes arg6, boolean arg7, int arg8, boolean arg9, int arg10, boolean arg11, io.netty.resolver.HostsFileEntriesResolver arg12, io.netty.resolver.dns.DnsServerAddressStreamProvider arg13, java.lang.String[] arg14, int arg15, boolean arg16) {
        // Байткод инструкций: 270
        // Строковые константы: "queryTimeoutMillis", "maxQueriesPerResolve", "maxPayloadSize" и еще 6
        // Вызовы методов: io.netty.resolver.InetNameResolver.<init>, io.netty.resolver.dns.DnsQueryContextManager.<init>, io.netty.resolver.dns.DnsNameResolver$1.<init>, io.netty.util.internal.ObjectUtil.checkPositive, io.netty.util.internal.ObjectUtil.checkNotNull и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.queryContextManager, io.netty.resolver.dns.DnsNameResolver.nameServerAddrStream, io.netty.resolver.dns.DnsNameResolver.queryTimeoutMillis, io.netty.resolver.dns.DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES, io.netty.resolver.dns.DnsNameResolver.resolvedAddressTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int dnsRedirectPort(java.net.InetAddress arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final io.netty.resolver.dns.DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.dnsQueryLifecycleObserverFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.resolver.dns.DnsServerAddressStream uncachedRedirectDnsServerStream(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sequential, io.netty.resolver.dns.DnsServerAddresses.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsCache resolveCache() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsCache authoritativeDnsServerCache() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.authoritativeDnsServerCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long queryTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.queryTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.resolver.ResolvedAddressTypes resolvedAddressTypes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolvedAddressTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.channel.socket.InternetProtocolFamily[] resolvedInternetProtocolFamiliesUnsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolvedInternetProtocolFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.lang.String[] searchDomains() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.searchDomains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final int ndots() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.ndots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final boolean supportsAAAARecords() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.supportsAAAARecords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean supportsARecords() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.supportsARecords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final io.netty.channel.socket.InternetProtocolFamily preferredAddressType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.preferredAddressType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.handler.codec.dns.DnsRecordType[] resolveRecordTypes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolveRecordTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final boolean isDecodeIdn() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.decodeIdn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRecursionDesired() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.recursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int maxQueriesPerResolve() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.maxQueriesPerResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxPayloadSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.maxPayloadSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isOptResourceEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.optResourceEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.resolver.HostsFileEntriesResolver hostsFileEntriesResolver() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.hostsFileEntriesResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.socket.DatagramChannel.isOpen, io.netty.channel.socket.DatagramChannel.close
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.EventLoop executor() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.InetNameResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.InetAddress resolveHostsFileEntry(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "localhost"
        // Вызовы методов: io.netty.resolver.HostsFileEntriesResolver.address, io.netty.util.internal.PlatformDependent.isWindows, java.lang.String.equalsIgnoreCase
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.hostsFileEntriesResolver, io.netty.resolver.dns.DnsNameResolver.resolvedAddressTypes, io.netty.resolver.dns.DnsNameResolver.LOCALHOST_ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolve(java.lang.String arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.executor, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.resolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolve(java.lang.String arg0, java.lang.Iterable arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DnsNameResolver.toArray, io.netty.resolver.dns.DnsNameResolver.doResolve, io.netty.util.concurrent.Promise.setFailure
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(java.lang.String arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.executor, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.resolveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(java.lang.String arg0, java.lang.Iterable arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DnsNameResolver.toArray, io.netty.resolver.dns.DnsNameResolver.doResolveAll, io.netty.util.concurrent.Promise.setFailure
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doResolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.doResolve
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.EMPTY_ADDITIONALS, io.netty.resolver.dns.DnsNameResolver.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.concurrent.Future resolveAll(io.netty.handler.codec.dns.DnsQuestion arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.executor, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.resolveAll
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.EMPTY_ADDITIONALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(io.netty.handler.codec.dns.DnsQuestion arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.executor, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.resolveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(io.netty.handler.codec.dns.DnsQuestion arg0, java.lang.Iterable arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.toArray, io.netty.resolver.dns.DnsNameResolver.resolveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.concurrent.Future resolveAll(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 83
        // Строковые константы: "question", "promise"
        // Числовые константы: 86400
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.dns.DnsQuestion.type, io.netty.handler.codec.dns.DnsQuestion.name, io.netty.resolver.dns.DnsNameResolver.resolveHostsFileEntry, java.net.InetAddress.getAddress и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.A, io.netty.handler.codec.dns.DnsRecordType.AAAA, io.netty.resolver.dns.DnsNameResolver.dnsServerAddressStreamProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.dns.DnsRecord[] toArray(java.lang.Iterable arg0, boolean arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "additionals"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.resolver.dns.DnsNameResolver.validateAdditional и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.EMPTY_ADDITIONALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validateAdditional(io.netty.handler.codec.dns.DnsRecord arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "record", "DnsRawRecord implementations n..."
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.net.InetAddress loopbackAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.preferredAddressType, io.netty.channel.socket.InternetProtocolFamily.localhost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doResolve(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2, io.netty.resolver.dns.DnsCache arg3) throws java.lang.Exception {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.String.isEmpty, io.netty.resolver.dns.DnsNameResolver.loopbackAddress, io.netty.util.concurrent.Promise.setSuccess, io.netty.util.NetUtil.createByteArrayFromIpAddressString, java.net.InetAddress.getByAddress и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doResolveCached(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2, io.netty.resolver.dns.DnsCache arg3) {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.resolver.dns.DnsCache.get, java.util.List.isEmpty, java.util.List.get, io.netty.resolver.dns.DnsCacheEntry.cause, java.util.List.size и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolvedInternetProtocolFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void trySuccess(io.netty.util.concurrent.Promise arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "Failed to notify success ({}) ..."
        // Вызовы методов: io.netty.util.concurrent.Promise.trySuccess, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void tryFailure(io.netty.util.concurrent.Promise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "Failed to notify failure to a ..."
        // Вызовы методов: io.netty.util.concurrent.Promise.tryFailure, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doResolveUncached(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2, io.netty.resolver.dns.DnsCache arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.executor, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.doResolveAllUncached, io.netty.resolver.dns.DnsNameResolver$4.<init>, io.netty.util.concurrent.Promise.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.doResolveAll
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.EMPTY_ADDITIONALS, io.netty.resolver.dns.DnsNameResolver.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2, io.netty.resolver.dns.DnsCache arg3) throws java.lang.Exception {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.isEmpty, io.netty.resolver.dns.DnsNameResolver.loopbackAddress, java.util.Collections.singletonList, io.netty.util.concurrent.Promise.setSuccess, io.netty.util.NetUtil.createByteArrayFromIpAddressString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doResolveAllCached(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2, io.netty.resolver.dns.DnsCache arg3) {
        // Байткод инструкций: 96
        // Вызовы методов: io.netty.resolver.dns.DnsCache.get, java.util.List.isEmpty, java.util.List.get, io.netty.resolver.dns.DnsCacheEntry.cause, java.util.List.size и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.resolvedInternetProtocolFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void doResolveAllUncached(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.util.concurrent.Promise arg2, io.netty.resolver.dns.DnsCache arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddressStreamProvider.nameServerAddressStream, io.netty.resolver.dns.DnsAddressResolveContext.<init>, io.netty.resolver.dns.DnsAddressResolveContext.resolve
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.dnsServerAddressStreamProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String hostname(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "."
        // Вызовы методов: java.net.IDN.toASCII, io.netty.util.internal.StringUtil.endsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(io.netty.handler.codec.dns.DnsQuestion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.nextNameServerAddress, io.netty.resolver.dns.DnsNameResolver.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(io.netty.handler.codec.dns.DnsQuestion arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.nextNameServerAddress, io.netty.resolver.dns.DnsNameResolver.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.nextNameServerAddress, java.util.Collections.emptyList, io.netty.resolver.dns.DnsNameResolver.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.InetSocketAddress nextNameServerAddress() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, io.netty.resolver.dns.DnsServerAddressStream.next
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.nameServerAddrStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.socket.DatagramChannel.eventLoop, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.query0
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.EMPTY_ADDITIONALS, io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.toArray, io.netty.channel.socket.DatagramChannel.eventLoop, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsNameResolver.query0
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.query0
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.EMPTY_ADDITIONALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future query(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, java.lang.Iterable arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.toArray, io.netty.resolver.dns.DnsNameResolver.query0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isTransportOrTimeoutError(java.lang.Throwable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Throwable.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isTimeoutError(java.lang.Throwable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Throwable.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final io.netty.util.concurrent.Future query0(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, io.netty.handler.codec.dns.DnsRecord[] arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.socket.DatagramChannel.newPromise, io.netty.resolver.dns.DnsNameResolver.query0
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.util.concurrent.Future query0(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, io.netty.handler.codec.dns.DnsRecord[] arg2, io.netty.channel.ChannelPromise arg3, io.netty.util.concurrent.Promise arg4) {
        // Байткод инструкций: 36
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.channel.ChannelPromise.isVoid, java.lang.AssertionError.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DnsNameResolver.cast, io.netty.resolver.dns.DnsQueryContext.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.util.concurrent.Promise cast(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.resolver.dns.DnsServerAddressStreamProvider access$000(io.netty.resolver.dns.DnsNameResolver arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.dnsServerAddressStreamProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.dns.DatagramDnsResponseDecoder access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.DECODER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.dns.DatagramDnsQueryEncoder access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.ENCODER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$400(io.netty.util.concurrent.Promise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.tryFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
