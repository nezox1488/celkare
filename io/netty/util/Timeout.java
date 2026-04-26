package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Timeout.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Timeout {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.Timer timer();

    public abstract io.netty.util.TimerTask task();

    public abstract boolean isExpired();

    public abstract boolean isCancelled();

    public abstract boolean cancel();

}
