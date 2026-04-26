package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/InsecureTrustManagerFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class InsecureTrustManagerFactory extends io.netty.handler.ssl.util.SimpleTrustManagerFactory {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    public static final javax.net.ssl.TrustManagerFactory INSTANCE;
    private static final javax.net.ssl.TrustManager field198;

    // ========== МЕТОДЫ ==========

    private InsecureTrustManagerFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.SimpleTrustManagerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void engineInit(java.security.KeyStore arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void engineInit(javax.net.ssl.ManagerFactoryParameters arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javax.net.ssl.TrustManager[] engineGetTrustManagers() {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.handler.ssl.util.InsecureTrustManagerFactory.tm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.util.InsecureTrustManagerFactory.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
