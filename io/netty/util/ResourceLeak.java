package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ResourceLeak.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ResourceLeak {

    // ========== МЕТОДЫ ==========

    public abstract void record();

    public abstract void record(java.lang.Object arg0);

    public abstract boolean close();

}
