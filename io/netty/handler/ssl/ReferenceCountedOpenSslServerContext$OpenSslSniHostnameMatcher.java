package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher implements io.netty.internal.tcnative.SniHostNameMatcher {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.OpenSslEngineMap engineMap;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher(io.netty.handler.ssl.OpenSslEngineMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher.engineMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "No ReferenceCountedOpenSslEngi..."
        // Вызовы методов: io.netty.handler.ssl.OpenSslEngineMap.get, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.checkSniHostnameMatch, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.access$000, java.lang.Long.valueOf, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher.engineMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
