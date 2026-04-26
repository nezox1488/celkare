package org.apache.logging.log4j.core.net.ssl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/ssl/SslConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SslConfiguration {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    private final org.apache.logging.log4j.core.net.ssl.KeyStoreConfiguration keyStoreConfig;
    private final org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration trustStoreConfig;
    private final javax.net.ssl.SSLContext sslContext;
    private final java.lang.String protocol;

    // ========== МЕТОДЫ ==========

    private SslConfiguration(java.lang.String arg0, org.apache.logging.log4j.core.net.ssl.KeyStoreConfiguration arg1, org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "SSL"
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContext
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.keyStoreConfig, org.apache.logging.log4j.core.net.ssl.SslConfiguration.trustStoreConfig, org.apache.logging.log4j.core.net.ssl.SslConfiguration.protocol, org.apache.logging.log4j.core.net.ssl.SslConfiguration.sslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.net.ssl.SSLSocketFactory getSslSocketFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLContext.getSocketFactory
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.sslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLServerSocketFactory getSslServerSocketFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLContext.getServerSocketFactory
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.sslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContext() {
        // Байткод инструкций: 25
        // Строковые константы: "Creating SSLContext with the g..."
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContextBasedOnConfiguration, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContextWithTrustStoreFailure, org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContextWithKeyStoreFailure
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContextWithTrustStoreFailure() {
        // Байткод инструкций: 20
        // Строковые константы: "Creating SSLContext with defau...", "Creating SSLContext with defau..."
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContextWithDefaultTrustManagerFactory, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.net.ssl.SslConfiguration.createDefaultSslContext
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContextWithKeyStoreFailure() {
        // Байткод инструкций: 20
        // Строковые константы: "Creating SSLContext with defau...", "Creating SSLContext with defau..."
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContextWithDefaultKeyManagerFactory, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.net.ssl.SslConfiguration.createDefaultSslContext
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContextBasedOnConfiguration() throws org.apache.logging.log4j.core.net.ssl.KeyStoreConfigurationException, org.apache.logging.log4j.core.net.ssl.TrustStoreConfigurationException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContextWithDefaultKeyManagerFactory() throws org.apache.logging.log4j.core.net.ssl.TrustStoreConfigurationException {
        // Байткод инструкций: 14
        // Строковые константы: "Exception occured while using ..."
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContext, org.apache.logging.log4j.status.StatusLogger.debug
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContextWithDefaultTrustManagerFactory() throws org.apache.logging.log4j.core.net.ssl.KeyStoreConfigurationException {
        // Байткод инструкций: 14
        // Строковые константы: "Exception occured while using ..."
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.createSslContext, org.apache.logging.log4j.status.StatusLogger.debug
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createDefaultSslContext() {
        // Байткод инструкций: 12
        // Строковые константы: "Failed to create an SSLContext..."
        // Вызовы методов: javax.net.ssl.SSLContext.getDefault, org.apache.logging.log4j.status.StatusLogger.error
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLContext createSslContext(boolean arg0, boolean arg1) throws org.apache.logging.log4j.core.net.ssl.KeyStoreConfigurationException, org.apache.logging.log4j.core.net.ssl.TrustStoreConfigurationException {
        // Байткод инструкций: 57
        // Строковые константы: "No Provider supports a TrustMa...", "Failed to initialize the SSLCo..."
        // Вызовы методов: javax.net.ssl.SSLContext.getInstance, org.apache.logging.log4j.core.net.ssl.SslConfiguration.loadKeyManagerFactory, javax.net.ssl.KeyManagerFactory.getKeyManagers, org.apache.logging.log4j.core.net.ssl.SslConfiguration.loadTrustManagerFactory, javax.net.ssl.TrustManagerFactory.getTrustManagers и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.protocol, org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.TrustManagerFactory loadTrustManagerFactory() throws org.apache.logging.log4j.core.net.ssl.TrustStoreConfigurationException {
        // Байткод инструкций: 39
        // Строковые константы: "The trustStoreConfiguration is...", "The specified algorithm is not...", "Failed to initialize the Trust..."
        // Вызовы методов: java.lang.Exception.<init>, org.apache.logging.log4j.core.net.ssl.TrustStoreConfigurationException.<init>, org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.initTrustManagerFactory, org.apache.logging.log4j.status.StatusLogger.error
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.trustStoreConfig, org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.KeyManagerFactory loadKeyManagerFactory() throws org.apache.logging.log4j.core.net.ssl.KeyStoreConfigurationException {
        // Байткод инструкций: 50
        // Строковые константы: "The keyStoreConfiguration is n...", "The specified algorithm is not...", "Failed to initialize the Trust..." и еще 1
        // Вызовы методов: java.lang.Exception.<init>, org.apache.logging.log4j.core.net.ssl.KeyStoreConfigurationException.<init>, org.apache.logging.log4j.core.net.ssl.KeyStoreConfiguration.initKeyManagerFactory, org.apache.logging.log4j.status.StatusLogger.error
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.keyStoreConfig, org.apache.logging.log4j.core.net.ssl.SslConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.ssl.SslConfiguration createSSLConfiguration(java.lang.String arg0, org.apache.logging.log4j.core.net.ssl.KeyStoreConfiguration arg1, org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 66
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.KeyStoreConfiguration.hashCode, java.lang.String.hashCode, java.lang.Object.hashCode, org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.hashCode и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.keyStoreConfig, org.apache.logging.log4j.core.net.ssl.SslConfiguration.protocol, org.apache.logging.log4j.core.net.ssl.SslConfiguration.sslContext, org.apache.logging.log4j.core.net.ssl.SslConfiguration.trustStoreConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.core.net.ssl.KeyStoreConfiguration.equals, java.lang.String.equals, java.lang.Object.equals, org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.SslConfiguration.keyStoreConfig, org.apache.logging.log4j.core.net.ssl.SslConfiguration.protocol, org.apache.logging.log4j.core.net.ssl.SslConfiguration.sslContext, org.apache.logging.log4j.core.net.ssl.SslConfiguration.trustStoreConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
