package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/DelegatingSslContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DelegatingSslContext extends io.netty.handler.ssl.SslContext {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.SslContext ctx;

    // ========== МЕТОДЫ ==========

    protected DelegatingSslContext(io.netty.handler.ssl.SslContext arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "ctx"
        // Вызовы методов: io.netty.handler.ssl.SslContext.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isClient() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.isClient
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.util.List cipherSuites() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.cipherSuites
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long sessionCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.sessionCacheSize
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long sessionTimeout() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.sessionTimeout
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final io.netty.handler.ssl.ApplicationProtocolNegotiator applicationProtocolNegotiator() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.applicationProtocolNegotiator
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslContext.newEngine, io.netty.handler.ssl.DelegatingSslContext.initEngine
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.SslContext.newEngine, io.netty.handler.ssl.DelegatingSslContext.initEngine
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.SslContext.newHandler, io.netty.handler.ssl.DelegatingSslContext.initHandler
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.SslContext.newHandler, io.netty.handler.ssl.DelegatingSslContext.initHandler
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.sessionContext
        // Доступ к полям: io.netty.handler.ssl.DelegatingSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void initEngine(javax.net.ssl.SSLEngine arg0);

    protected void initHandler(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.engine, io.netty.handler.ssl.DelegatingSslContext.initEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
