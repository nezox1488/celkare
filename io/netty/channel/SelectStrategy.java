package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/SelectStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SelectStrategy {

    // ========== ПОЛЯ ==========
    public static final int SELECT = -1;
    public static final int CONTINUE = -2;

    // ========== МЕТОДЫ ==========

    public abstract int calculateStrategy(io.netty.util.IntSupplier arg0, boolean arg1) throws java.lang.Exception;

}
