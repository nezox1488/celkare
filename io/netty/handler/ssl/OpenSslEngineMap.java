package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslEngineMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract interface OpenSslEngineMap {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.ssl.ReferenceCountedOpenSslEngine remove(long arg0);

    public abstract void add(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0);

    public abstract io.netty.handler.ssl.ReferenceCountedOpenSslEngine get(long arg0);

}
