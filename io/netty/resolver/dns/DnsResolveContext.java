package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsResolveContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class DnsResolveContext {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.concurrent.FutureListener RELEASE_RESPONSE;
    private static final java.lang.RuntimeException NXDOMAIN_QUERY_FAILED_EXCEPTION;
    private static final java.lang.RuntimeException CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION;
    private static final java.lang.RuntimeException NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION;
    private static final java.lang.RuntimeException UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION;
    private static final java.lang.RuntimeException NAME_SERVERS_EXHAUSTED_EXCEPTION;
    final io.netty.resolver.dns.DnsNameResolver parent;
    private final io.netty.resolver.dns.DnsServerAddressStream nameServerAddrs;
    private final java.lang.String hostname;
    private final int dnsClass;
    private final io.netty.handler.codec.dns.DnsRecordType[] expectedTypes;
    private final int maxAllowedQueries;
    private final io.netty.handler.codec.dns.DnsRecord[] additionals;
    private final java.util.Set queriesInProgress;
    private java.util.List finalResult;
    private int allowedQueries;
    private boolean triedCNAME;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    DnsResolveContext(io.netty.resolver.dns.DnsNameResolver arg0, java.lang.String arg1, int arg2, io.netty.handler.codec.dns.DnsRecordType[] arg3, io.netty.handler.codec.dns.DnsRecord[] arg4, io.netty.resolver.dns.DnsServerAddressStream arg5) {
        // Байткод инструкций: 48
        // Строковые константы: "nameServerAddrs"
        // Вызовы методов: java.lang.Object.<init>, java.util.IdentityHashMap.<init>, java.util.Collections.newSetFromMap, java.lang.AssertionError.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.queriesInProgress, io.netty.resolver.dns.DnsResolveContext.$assertionsDisabled, io.netty.resolver.dns.DnsResolveContext.parent, io.netty.resolver.dns.DnsResolveContext.hostname, io.netty.resolver.dns.DnsResolveContext.dnsClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract io.netty.resolver.dns.DnsResolveContext newResolverContext(io.netty.resolver.dns.DnsNameResolver arg0, java.lang.String arg1, int arg2, io.netty.handler.codec.dns.DnsRecordType[] arg3, io.netty.handler.codec.dns.DnsRecord[] arg4, io.netty.resolver.dns.DnsServerAddressStream arg5);

    abstract java.lang.Object convertRecord(io.netty.handler.codec.dns.DnsRecord arg0, java.lang.String arg1, io.netty.handler.codec.dns.DnsRecord[] arg2, io.netty.channel.EventLoop arg3);

    abstract java.util.List filterResults(java.util.List arg0);

    abstract void cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, io.netty.handler.codec.dns.DnsRecord arg2, java.lang.Object arg3);

    abstract void cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.net.UnknownHostException arg2);

    void resolve(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.searchDomains, io.netty.resolver.dns.DnsNameResolver.ndots, io.netty.util.internal.StringUtil.endsWith, io.netty.resolver.dns.DnsResolveContext.internalResolve, io.netty.resolver.dns.DnsResolveContext.hasNDots и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.parent, io.netty.resolver.dns.DnsResolveContext.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean hasNDots() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, io.netty.resolver.dns.DnsNameResolver.ndots
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.hostname, io.netty.resolver.dns.DnsResolveContext.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void doSearchDomainQuery(java.lang.String arg0, io.netty.util.concurrent.FutureListener arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.newResolverContext, io.netty.resolver.dns.DnsNameResolver.executor, io.netty.channel.EventLoop.newPromise, io.netty.resolver.dns.DnsResolveContext.internalResolve, io.netty.util.concurrent.Promise.addListener
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.parent, io.netty.resolver.dns.DnsResolveContext.dnsClass, io.netty.resolver.dns.DnsResolveContext.expectedTypes, io.netty.resolver.dns.DnsResolveContext.additionals, io.netty.resolver.dns.DnsResolveContext.nameServerAddrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void internalResolve(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.getNameServers, io.netty.resolver.dns.DnsServerAddressStream.duplicate, io.netty.resolver.dns.DnsResolveContext.query
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.hostname, io.netty.resolver.dns.DnsResolveContext.expectedTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addNameServerToCache(io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer arg0, java.net.InetAddress arg1, long arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.isRootServer, io.netty.resolver.dns.DnsNameResolver.authoritativeDnsServerCache, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.domainName, io.netty.channel.socket.DatagramChannel.eventLoop, io.netty.resolver.dns.DnsCache.cache
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.parent, io.netty.resolver.dns.DnsResolveContext.additionals, io.netty.resolver.dns.DnsNameResolver.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.resolver.dns.DnsServerAddressStream getNameServersFromCache(java.lang.String arg0) {
        // Байткод инструкций: 85
        // Строковые константы: "."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.parent, io.netty.resolver.dns.DnsResolveContext.additionals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void query(io.netty.resolver.dns.DnsServerAddressStream arg0, int arg1, io.netty.handler.codec.dns.DnsQuestion arg2, io.netty.util.concurrent.Promise arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolver.dnsQueryLifecycleObserverFactory, io.netty.resolver.dns.DnsQueryLifecycleObserverFactory.newDnsQueryLifecycleObserver, io.netty.resolver.dns.DnsResolveContext.query
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void query(io.netty.resolver.dns.DnsServerAddressStream arg0, int arg1, io.netty.handler.codec.dns.DnsQuestion arg2, io.netty.resolver.dns.DnsQueryLifecycleObserver arg3, io.netty.util.concurrent.Promise arg4, java.lang.Throwable arg5) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddressStream.size, io.netty.util.concurrent.Promise.isCancelled, io.netty.resolver.dns.DnsResolveContext.tryToFinishResolve, io.netty.resolver.dns.DnsServerAddressStream.next, io.netty.channel.socket.DatagramChannel.newPromise и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.allowedQueries, io.netty.resolver.dns.DnsResolveContext.parent, io.netty.resolver.dns.DnsNameResolver.ch, io.netty.resolver.dns.DnsResolveContext.additionals, io.netty.resolver.dns.DnsResolveContext.queriesInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void onResponse(io.netty.resolver.dns.DnsServerAddressStream arg0, int arg1, io.netty.handler.codec.dns.DnsQuestion arg2, io.netty.channel.AddressedEnvelope arg3, io.netty.resolver.dns.DnsQueryLifecycleObserver arg4, io.netty.util.concurrent.Promise arg5) {
        // Байткод инструкций: 117
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, io.netty.handler.codec.dns.DnsResponse.code, io.netty.resolver.dns.DnsResolveContext.handleRedirect, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.handler.codec.dns.DnsQuestion.type и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsResponseCode.NOERROR, io.netty.handler.codec.dns.DnsRecordType.CNAME, io.netty.resolver.dns.DnsResolveContext.expectedTypes, io.netty.resolver.dns.DnsResolveContext.UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION, io.netty.handler.codec.dns.DnsResponseCode.NXDOMAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleRedirect(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.channel.AddressedEnvelope arg1, io.netty.resolver.dns.DnsQueryLifecycleObserver arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 120
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, io.netty.handler.codec.dns.DnsResponse.count, io.netty.handler.codec.dns.DnsQuestion.name, io.netty.resolver.dns.DnsResolveContext.extractAuthoritativeNameServers, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.size и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.ANSWER, io.netty.handler.codec.dns.DnsSection.ADDITIONAL, io.netty.handler.codec.dns.DnsRecordType.A, io.netty.resolver.dns.DnsResolveContext.parent, io.netty.handler.codec.dns.DnsRecordType.AAAA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList extractAuthoritativeNameServers(java.lang.String arg0, io.netty.handler.codec.dns.DnsResponse arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponse.count, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.<init>, io.netty.handler.codec.dns.DnsResponse.recordAt, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.add
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.AUTHORITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void onExpectedResponse(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.channel.AddressedEnvelope arg1, io.netty.resolver.dns.DnsQueryLifecycleObserver arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 167
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, io.netty.resolver.dns.DnsResolveContext.buildAliasMap, io.netty.handler.codec.dns.DnsResponse.count, io.netty.handler.codec.dns.DnsResponse.recordAt, io.netty.handler.codec.dns.DnsRecord.type и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.ANSWER, io.netty.resolver.dns.DnsResolveContext.expectedTypes, java.util.Locale.US, io.netty.resolver.dns.DnsResolveContext.hostname, io.netty.resolver.dns.DnsResolveContext.additionals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void onResponseCNAME(io.netty.handler.codec.dns.DnsQuestion arg0, java.util.Map arg1, io.netty.resolver.dns.DnsQueryLifecycleObserver arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.handler.codec.dns.DnsQuestion.name, java.lang.String.toLowerCase, java.util.Map.isEmpty, java.util.Map.remove, io.netty.resolver.dns.DnsResolveContext.followCname
        // Доступ к полям: java.util.Locale.US, io.netty.resolver.dns.DnsResolveContext.CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map buildAliasMap(io.netty.handler.codec.dns.DnsResponse arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponse.count, io.netty.handler.codec.dns.DnsResponse.recordAt, io.netty.handler.codec.dns.DnsRecord.type, io.netty.buffer.ByteBufHolder.content, io.netty.resolver.dns.DnsResolveContext.decodeDomainName и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.ANSWER, io.netty.handler.codec.dns.DnsRecordType.CNAME, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void tryToFinishResolve(io.netty.resolver.dns.DnsServerAddressStream arg0, int arg1, io.netty.handler.codec.dns.DnsQuestion arg2, io.netty.resolver.dns.DnsQueryLifecycleObserver arg3, io.netty.util.concurrent.Promise arg4, java.lang.Throwable arg5) {
        // Байткод инструкций: 78
        // Вызовы методов: java.util.Set.isEmpty, io.netty.resolver.dns.DnsQueryLifecycleObserver.queryCancelled, io.netty.resolver.dns.DnsServerAddressStream.size, io.netty.resolver.dns.DnsResolveContext.query, io.netty.resolver.dns.DnsQueryLifecycleObserver.queryFailed и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.queriesInProgress, io.netty.resolver.dns.DnsResolveContext.allowedQueries, io.netty.resolver.dns.DnsResolveContext.finalResult, io.netty.resolver.dns.NoopDnsQueryLifecycleObserver.INSTANCE, io.netty.resolver.dns.DnsResolveContext.NAME_SERVERS_EXHAUSTED_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishResolve(io.netty.util.concurrent.Promise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 114
        // Строковые константы: "failed to resolve '", " after ", " queries " и еще 1
        // Вызовы методов: java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Iterator.remove и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.queriesInProgress, io.netty.resolver.dns.DnsResolveContext.RELEASE_RESPONSE, io.netty.resolver.dns.DnsResolveContext.finalResult, io.netty.resolver.dns.DnsResolveContext.maxAllowedQueries, io.netty.resolver.dns.DnsResolveContext.allowedQueries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String decodeDomainName(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.ByteBuf.markReaderIndex, io.netty.handler.codec.dns.DefaultDnsRecordDecoder.decodeName, io.netty.buffer.ByteBuf.resetReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.resolver.dns.DnsServerAddressStream getNameServers(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.getNameServersFromCache, io.netty.resolver.dns.DnsServerAddressStream.duplicate
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.nameServerAddrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void followCname(io.netty.handler.codec.dns.DnsQuestion arg0, java.lang.String arg1, io.netty.resolver.dns.DnsQueryLifecycleObserver arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.getNameServers, io.netty.handler.codec.dns.DnsQuestion.type, io.netty.resolver.dns.DnsResolveContext.newQuestion, io.netty.resolver.dns.DnsQueryLifecycleObserver.queryFailed, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean query(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1, io.netty.resolver.dns.DnsServerAddressStream arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.newQuestion, io.netty.resolver.dns.DnsResolveContext.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.handler.codec.dns.DnsQuestion newQuestion(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuestion.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.dnsClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(io.netty.resolver.dns.DnsResolveContext arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.resolver.dns.DnsResolveContext arg0, java.lang.String arg1, io.netty.util.concurrent.FutureListener arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.doSearchDomainQuery
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.resolver.dns.DnsResolveContext arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.internalResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Set access$400(io.netty.resolver.dns.DnsResolveContext arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.queriesInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$500(io.netty.resolver.dns.DnsResolveContext arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext.allowedQueries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$600(io.netty.resolver.dns.DnsResolveContext arg0, io.netty.resolver.dns.DnsServerAddressStream arg1, int arg2, io.netty.handler.codec.dns.DnsQuestion arg3, io.netty.channel.AddressedEnvelope arg4, io.netty.resolver.dns.DnsQueryLifecycleObserver arg5, io.netty.util.concurrent.Promise arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.onResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$700(io.netty.resolver.dns.DnsResolveContext arg0, io.netty.resolver.dns.DnsServerAddressStream arg1, int arg2, io.netty.handler.codec.dns.DnsQuestion arg3, io.netty.util.concurrent.Promise arg4, java.lang.Throwable arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$800(io.netty.resolver.dns.DnsResolveContext arg0, io.netty.resolver.dns.DnsServerAddressStream arg1, int arg2, io.netty.handler.codec.dns.DnsQuestion arg3, io.netty.resolver.dns.DnsQueryLifecycleObserver arg4, io.netty.util.concurrent.Promise arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.resolver.dns.DnsResolveContext.tryToFinishResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
