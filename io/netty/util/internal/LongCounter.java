package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/LongCounter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LongCounter {

    // ========== МЕТОДЫ ==========

    public abstract void add(long arg0);

    public abstract void increment();

    public abstract void decrement();

    public abstract long value();

}
