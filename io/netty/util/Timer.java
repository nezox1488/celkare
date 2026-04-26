package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Timer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Timer {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.Timeout newTimeout(io.netty.util.TimerTask arg0, long arg1, java.util.concurrent.TimeUnit arg2);

    public abstract java.util.Set stop();

}
