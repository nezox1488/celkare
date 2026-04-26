package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/AbstractChannelPoolMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractChannelPoolMap implements io.netty.channel.pool.ChannelPoolMap, java.lang.Iterable, java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap map;

    // ========== МЕТОДЫ ==========

    public AbstractChannelPoolMap() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.pool.ChannelPool get(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "key"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.concurrent.ConcurrentMap.get, io.netty.channel.pool.AbstractChannelPoolMap.newPool, java.util.concurrent.ConcurrentMap.putIfAbsent, io.netty.channel.pool.ChannelPool.close
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "key"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.concurrent.ConcurrentMap.remove, io.netty.channel.pool.ChannelPool.close
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.util.Iterator iterator() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, io.netty.util.internal.ReadOnlyIterator.<init>
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.size
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.isEmpty
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "key"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.concurrent.ConcurrentMap.containsKey
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract io.netty.channel.pool.ChannelPool newPool(java.lang.Object arg0);

    public final void close() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.ConcurrentMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.pool.AbstractChannelPoolMap.remove
        // Доступ к полям: io.netty.channel.pool.AbstractChannelPoolMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
