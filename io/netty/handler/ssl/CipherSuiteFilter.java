package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/CipherSuiteFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface CipherSuiteFilter {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String[] filterCipherSuites(java.lang.Iterable arg0, java.util.List arg1, java.util.Set arg2);

}
