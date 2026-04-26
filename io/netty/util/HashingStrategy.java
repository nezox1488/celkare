package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/HashingStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HashingStrategy {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.HashingStrategy JAVA_HASHER;

    // ========== МЕТОДЫ ==========

    public abstract int hashCode(java.lang.Object arg0);

    public abstract boolean equals(java.lang.Object arg0, java.lang.Object arg1);

}
