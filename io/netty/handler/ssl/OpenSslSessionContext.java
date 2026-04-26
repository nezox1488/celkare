package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslSessionContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class OpenSslSessionContext implements javax.net.ssl.SSLSessionContext {

    // ========== ПОЛЯ ==========
    private static final java.util.Enumeration EMPTY;
    private final io.netty.handler.ssl.OpenSslSessionStats stats;
    final io.netty.handler.ssl.ReferenceCountedOpenSslContext context;

    // ========== МЕТОДЫ ==========

    OpenSslSessionContext(io.netty.handler.ssl.ReferenceCountedOpenSslContext arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.ssl.OpenSslSessionStats.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionContext.context, io.netty.handler.ssl.OpenSslSessionContext.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.net.ssl.SSLSession getSession(byte[] arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "bytes"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration getIds() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionContext.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTicketKeys(byte[] arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "keys.length % 48 != 0"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Arrays.copyOfRange, io.netty.internal.tcnative.SessionTicketKey.<init>, java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock и другие...
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionContext.context, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctxLock, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctx, io.netty.internal.tcnative.SSL.SSL_OP_NO_TICKET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTicketKeys(io.netty.handler.ssl.OpenSslSessionTicketKey[] arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "keys"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, io.netty.internal.tcnative.SSLContext.clearOptions, io.netty.internal.tcnative.SSLContext.setSessionTicketKeys и другие...
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionTicketKey.key, io.netty.handler.ssl.OpenSslSessionContext.context, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctxLock, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctx, io.netty.internal.tcnative.SSL.SSL_OP_NO_TICKET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void setSessionCacheEnabled(boolean arg0);

    public abstract boolean isSessionCacheEnabled();

    public io.netty.handler.ssl.OpenSslSessionStats stats() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionContext.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
