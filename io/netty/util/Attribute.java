package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Attribute.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Attribute {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.AttributeKey key();

    public abstract java.lang.Object get();

    public abstract void set(java.lang.Object arg0);

    public abstract java.lang.Object getAndSet(java.lang.Object arg0);

    public abstract java.lang.Object setIfAbsent(java.lang.Object arg0);

    public abstract java.lang.Object getAndRemove();

    public abstract boolean compareAndSet(java.lang.Object arg0, java.lang.Object arg1);

    public abstract void remove();

}
