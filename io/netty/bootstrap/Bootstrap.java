package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/Bootstrap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Bootstrap extends io.netty.bootstrap.AbstractBootstrap {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.resolver.AddressResolverGroup DEFAULT_RESOLVER;
    private final io.netty.bootstrap.BootstrapConfig config;
    private volatile io.netty.resolver.AddressResolverGroup resolver;
    private volatile java.net.SocketAddress remoteAddress;

    // ========== МЕТОДЫ ==========

    public Bootstrap() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.<init>, io.netty.bootstrap.BootstrapConfig.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap.config, io.netty.bootstrap.Bootstrap.DEFAULT_RESOLVER, io.netty.bootstrap.Bootstrap.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Bootstrap(io.netty.bootstrap.Bootstrap arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.<init>, io.netty.bootstrap.BootstrapConfig.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap.config, io.netty.bootstrap.Bootstrap.DEFAULT_RESOLVER, io.netty.bootstrap.Bootstrap.resolver, io.netty.bootstrap.Bootstrap.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.bootstrap.Bootstrap resolver(io.netty.resolver.AddressResolverGroup arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.bootstrap.Bootstrap.DEFAULT_RESOLVER, io.netty.bootstrap.Bootstrap.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.Bootstrap remoteAddress(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.bootstrap.Bootstrap.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.Bootstrap remoteAddress(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.net.InetSocketAddress.createUnresolved
        // Доступ к полям: io.netty.bootstrap.Bootstrap.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.Bootstrap remoteAddress(java.net.InetAddress arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.net.InetSocketAddress.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect() {
        // Байткод инструкций: 21
        // Строковые константы: "remoteAddress not set"
        // Вызовы методов: io.netty.bootstrap.Bootstrap.validate, java.lang.IllegalStateException.<init>, io.netty.bootstrap.BootstrapConfig.localAddress, io.netty.bootstrap.Bootstrap.doResolveAndConnect
        // Доступ к полям: io.netty.bootstrap.Bootstrap.remoteAddress, io.netty.bootstrap.Bootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.net.InetSocketAddress.createUnresolved, io.netty.bootstrap.Bootstrap.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.InetAddress arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.bootstrap.Bootstrap.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "remoteAddress"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.bootstrap.Bootstrap.validate, io.netty.bootstrap.BootstrapConfig.localAddress, io.netty.bootstrap.Bootstrap.doResolveAndConnect
        // Доступ к полям: io.netty.bootstrap.Bootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "remoteAddress"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.bootstrap.Bootstrap.validate, io.netty.bootstrap.Bootstrap.doResolveAndConnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture doResolveAndConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.bootstrap.Bootstrap.initAndRegister, io.netty.channel.ChannelFuture.channel, io.netty.channel.ChannelFuture.isDone, io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.Channel.newPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture doResolveAndConnect0(io.netty.channel.Channel arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.resolver.AddressResolverGroup.getResolver, io.netty.resolver.AddressResolver.isSupported, io.netty.resolver.AddressResolver.isResolved, io.netty.bootstrap.Bootstrap.doConnect и другие...
        // Доступ к полям: io.netty.bootstrap.Bootstrap.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelPromise.channel, io.netty.channel.Channel.eventLoop, io.netty.bootstrap.Bootstrap$3.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init(io.netty.channel.Channel arg0) throws java.lang.Exception {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.bootstrap.BootstrapConfig.handler, io.netty.channel.ChannelPipeline.addLast, io.netty.bootstrap.Bootstrap.options0, io.netty.bootstrap.Bootstrap.setChannelOptions и другие...
        // Доступ к полям: io.netty.bootstrap.Bootstrap.config, io.netty.bootstrap.Bootstrap.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.bootstrap.Bootstrap validate() {
        // Байткод инструкций: 15
        // Строковые константы: "handler not set"
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.validate, io.netty.bootstrap.BootstrapConfig.handler, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.Bootstrap clone() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.bootstrap.Bootstrap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.Bootstrap clone(io.netty.channel.EventLoopGroup arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.bootstrap.Bootstrap.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.bootstrap.BootstrapConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.Bootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.Bootstrap.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.resolver.AddressResolverGroup resolver() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.Bootstrap.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrapConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.Bootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap clone() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.Bootstrap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap validate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.Bootstrap.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.Bootstrap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelFuture access$000(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.Channel arg1, java.net.SocketAddress arg2, java.net.SocketAddress arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.bootstrap.Bootstrap.doResolveAndConnect0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.bootstrap.Bootstrap.doConnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
