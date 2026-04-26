package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/SimpleTrustManagerFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SimpleTrustManagerFactory extends javax.net.ssl.TrustManagerFactory {

    // ========== ПОЛЯ ==========
    private static final java.security.Provider PROVIDER;
    private static final io.netty.util.concurrent.FastThreadLocal CURRENT_SPI;

    // ========== МЕТОДЫ ==========

    protected SimpleTrustManagerFactory() {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.ssl.util.SimpleTrustManagerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SimpleTrustManagerFactory(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "name"
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, javax.net.ssl.TrustManagerFactory.<init>, io.netty.handler.ssl.util.SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.init, io.netty.util.concurrent.FastThreadLocal.remove, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.ssl.util.SimpleTrustManagerFactory.CURRENT_SPI, io.netty.handler.ssl.util.SimpleTrustManagerFactory.PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void engineInit(java.security.KeyStore arg0) throws java.lang.Exception;

    protected abstract void engineInit(javax.net.ssl.ManagerFactoryParameters arg0) throws java.lang.Exception;

    protected abstract javax.net.ssl.TrustManager[] engineGetTrustManagers();

}
