package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/AbstractBootstrap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBootstrap implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    volatile io.netty.channel.EventLoopGroup group;
    private volatile io.netty.bootstrap.ChannelFactory channelFactory;
    private volatile java.net.SocketAddress localAddress;
    private final java.util.Map options;
    private final java.util.Map attrs;
    private volatile io.netty.channel.ChannelHandler handler;

    // ========== МЕТОДЫ ==========

    AbstractBootstrap() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashMap.<init>
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.options, io.netty.bootstrap.AbstractBootstrap.attrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractBootstrap(io.netty.bootstrap.AbstractBootstrap arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashMap.<init>, java.util.Map.putAll и другие...
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.options, io.netty.bootstrap.AbstractBootstrap.attrs, io.netty.bootstrap.AbstractBootstrap.group, io.netty.bootstrap.AbstractBootstrap.channelFactory, io.netty.bootstrap.AbstractBootstrap.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.bootstrap.AbstractBootstrap group(io.netty.channel.EventLoopGroup arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "group", "group set already"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalStateException.<init>, io.netty.bootstrap.AbstractBootstrap.self
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.bootstrap.AbstractBootstrap self() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap channel(java.lang.Class arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "channelClass"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.ReflectiveChannelFactory.<init>, io.netty.bootstrap.AbstractBootstrap.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap channelFactory(io.netty.bootstrap.ChannelFactory arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "channelFactory", "channelFactory set already"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalStateException.<init>, io.netty.bootstrap.AbstractBootstrap.self
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap channelFactory(io.netty.channel.ChannelFactory arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap localAddress(java.net.SocketAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.self
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap localAddress(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.bootstrap.AbstractBootstrap.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap localAddress(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.SocketUtils.socketAddress, io.netty.bootstrap.AbstractBootstrap.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap localAddress(java.net.InetAddress arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.bootstrap.AbstractBootstrap.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap option(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "option"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, java.util.Map.put, io.netty.bootstrap.AbstractBootstrap.self и другие...
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap attr(io.netty.util.AttributeKey arg0, java.lang.Object arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "key"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, java.util.Map.put, io.netty.bootstrap.AbstractBootstrap.self и другие...
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.attrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap validate() {
        // Байткод инструкций: 21
        // Строковые константы: "group not set", "channel or channelFactory not ..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.bootstrap.AbstractBootstrap.self
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.group, io.netty.bootstrap.AbstractBootstrap.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.bootstrap.AbstractBootstrap clone();

    public io.netty.channel.ChannelFuture register() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.validate, io.netty.bootstrap.AbstractBootstrap.initAndRegister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind() {
        // Байткод инструкций: 18
        // Строковые константы: "localAddress not set"
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.validate, java.lang.IllegalStateException.<init>, io.netty.bootstrap.AbstractBootstrap.doBind
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.bootstrap.AbstractBootstrap.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.SocketUtils.socketAddress, io.netty.bootstrap.AbstractBootstrap.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(java.net.InetAddress arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.bootstrap.AbstractBootstrap.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "localAddress"
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.validate, java.lang.NullPointerException.<init>, io.netty.bootstrap.AbstractBootstrap.doBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture doBind(java.net.SocketAddress arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.initAndRegister, io.netty.channel.ChannelFuture.channel, io.netty.channel.ChannelFuture.cause, io.netty.channel.ChannelFuture.isDone, io.netty.channel.Channel.newPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.channel.ChannelFuture initAndRegister() {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.bootstrap.ChannelFactory.newChannel, io.netty.bootstrap.AbstractBootstrap.init, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.closeForcibly, io.netty.channel.DefaultChannelPromise.<init> и другие...
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.channelFactory, io.netty.util.concurrent.GlobalEventExecutor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void init(io.netty.channel.Channel arg0) throws java.lang.Exception;

    private static void doBind0(io.netty.channel.ChannelFuture arg0, io.netty.channel.Channel arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.bootstrap.AbstractBootstrap$2.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.bootstrap.AbstractBootstrap handler(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "handler"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.bootstrap.AbstractBootstrap.self
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.EventLoopGroup group() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.bootstrap.AbstractBootstrapConfig config();

    static java.util.Map copiedMap(java.util.Map arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.Map.isEmpty, java.util.Collections.emptyMap, java.util.LinkedHashMap.<init>, java.util.Collections.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Map options0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Map attrs0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.attrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.bootstrap.ChannelFactory channelFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.channel.ChannelHandler handler() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Map options() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.copiedMap
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Map attrs() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.copiedMap
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap.attrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setChannelOptions(io.netty.channel.Channel arg0, java.util.Map arg1, io.netty.util.internal.logging.InternalLogger arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setChannelOptions(io.netty.channel.Channel arg0, java.util.Map$Entry[] arg1, io.netty.util.internal.logging.InternalLogger arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, io.netty.bootstrap.AbstractBootstrap.setChannelOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setChannelOption(io.netty.channel.Channel arg0, io.netty.channel.ChannelOption arg1, java.lang.Object arg2, io.netty.util.internal.logging.InternalLogger arg3) {
        // Байткод инструкций: 39
        // Строковые константы: "Unknown channel option '{}' fo...", "Failed to set channel option '..."
        // Вызовы методов: io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.setOption, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.bootstrap.AbstractBootstrap.config, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.ChannelFuture arg0, io.netty.channel.Channel arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.doBind0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
