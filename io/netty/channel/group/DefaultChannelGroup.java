package io.netty.channel.group;

// Декомпилировано с демаппингом из: io/netty/channel/group/DefaultChannelGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultChannelGroup extends java.util.AbstractSet implements io.netty.channel.group.ChannelGroup {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicInteger nextId;
    private final java.lang.String name;
    private final io.netty.util.concurrent.EventExecutor executor;
    private final java.util.concurrent.ConcurrentMap serverChannels;
    private final java.util.concurrent.ConcurrentMap nonServerChannels;
    private final io.netty.channel.ChannelFutureListener remover;
    private final io.netty.channel.group.VoidChannelGroupFuture voidFuture;
    private final boolean stayClosed;
    private volatile boolean closed;

    // ========== МЕТОДЫ ==========

    public DefaultChannelGroup(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultChannelGroup(java.lang.String arg0, io.netty.util.concurrent.EventExecutor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultChannelGroup(io.netty.util.concurrent.EventExecutor arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "group-0x"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicInteger.incrementAndGet, java.lang.Integer.toHexString, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nextId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultChannelGroup(java.lang.String arg0, io.netty.util.concurrent.EventExecutor arg1, boolean arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "name"
        // Вызовы методов: java.util.AbstractSet.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, io.netty.channel.group.DefaultChannelGroup$1.<init>, io.netty.channel.group.VoidChannelGroupFuture.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.remover, io.netty.channel.group.DefaultChannelGroup.voidFuture, io.netty.channel.group.DefaultChannelGroup.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel find(io.netty.channel.ChannelId arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.serverChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.concurrent.ConcurrentMap.isEmpty
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.serverChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ConcurrentMap.size
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.serverChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.concurrent.ConcurrentMap.containsValue
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.channel.Channel.id, java.util.concurrent.ConcurrentMap.putIfAbsent, io.netty.channel.Channel.closeFuture, io.netty.channel.ChannelFuture.addListener, io.netty.channel.Channel.close
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.remover, io.netty.channel.group.DefaultChannelGroup.stayClosed, io.netty.channel.group.DefaultChannelGroup.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.concurrent.ConcurrentMap.remove, io.netty.channel.Channel.id, io.netty.channel.Channel.closeFuture, io.netty.channel.ChannelFuture.removeListener и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.remover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.serverChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, io.netty.channel.group.CombinedIterator.<init>
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.size, java.util.ArrayList.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.addAll, java.util.Collection.toArray
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.size, java.util.ArrayList.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.addAll, java.util.Collection.toArray
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture disconnect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture deregister() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture write(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object safeDuplicate(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.buffer.ByteBufHolder.retainedDuplicate, io.netty.util.ReferenceCountUtil.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture write(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture write(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1, boolean arg2) {
        // Байткод инструкций: 98
        // Строковые константы: "message", "matcher"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.voidFuture, io.netty.channel.group.DefaultChannelGroup.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroup flush() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture flushAndWrite(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture writeAndFlush(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture disconnect(io.netty.channel.group.ChannelMatcher arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "matcher"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.group.DefaultChannelGroup.size, java.util.LinkedHashMap.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture close(io.netty.channel.group.ChannelMatcher arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "matcher"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.group.DefaultChannelGroup.size, java.util.LinkedHashMap.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.stayClosed, io.netty.channel.group.DefaultChannelGroup.closed, io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture deregister(io.netty.channel.group.ChannelMatcher arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "matcher"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.group.DefaultChannelGroup.size, java.util.LinkedHashMap.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroup flush(io.netty.channel.group.ChannelMatcher arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.group.ChannelMatcher.matches
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture flushAndWrite(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1, boolean arg2) {
        // Байткод инструкций: 90
        // Строковые константы: "message"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.voidFuture, io.netty.channel.group.DefaultChannelGroup.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture newCloseFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.ChannelMatchers.all, io.netty.channel.group.DefaultChannelGroup.newCloseFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture newCloseFuture(io.netty.channel.group.ChannelMatcher arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.size, java.util.LinkedHashMap.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroup.serverChannels, io.netty.channel.group.DefaultChannelGroup.nonServerChannels, io.netty.channel.group.DefaultChannelGroup.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.System.identityHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.channel.group.ChannelGroup arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.name, io.netty.channel.group.ChannelGroup.name, java.lang.String.compareTo, java.lang.System.identityHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "(name: ", ", size: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.channel.group.DefaultChannelGroup.name, io.netty.channel.group.DefaultChannelGroup.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroup.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
