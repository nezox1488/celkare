package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi extends javax.net.ssl.TrustManagerFactorySpi {

    // ========== ПОЛЯ ==========
    private io.netty.handler.ssl.util.SimpleTrustManagerFactory parent;
    private volatile javax.net.ssl.TrustManager[] trustManagers;

    // ========== МЕТОДЫ ==========

    SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi() {
        // Байткод инструкций: 3
        // Вызовы методов: javax.net.ssl.TrustManagerFactorySpi.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init(io.netty.handler.ssl.util.SimpleTrustManagerFactory arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.ssl.util.SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void engineInit(java.security.KeyStore arg0) throws java.security.KeyStoreException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.ssl.util.SimpleTrustManagerFactory.engineInit, java.security.KeyStoreException.<init>
        // Доступ к полям: io.netty.handler.ssl.util.SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void engineInit(javax.net.ssl.ManagerFactoryParameters arg0) throws java.security.InvalidAlgorithmParameterException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.ssl.util.SimpleTrustManagerFactory.engineInit, java.security.InvalidAlgorithmParameterException.<init>
        // Доступ к полям: io.netty.handler.ssl.util.SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javax.net.ssl.TrustManager[] engineGetTrustManagers() {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.handler.ssl.util.SimpleTrustManagerFactory.engineGetTrustManagers, io.netty.util.internal.PlatformDependent.javaVersion, io.netty.handler.ssl.util.X509TrustManagerWrapper.<init>, [Ljavax.net.ssl.TrustManager;.clone
        // Доступ к полям: io.netty.handler.ssl.util.SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.trustManagers, io.netty.handler.ssl.util.SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
