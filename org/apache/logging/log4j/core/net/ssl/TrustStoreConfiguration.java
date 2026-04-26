package org.apache.logging.log4j.core.net.ssl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/ssl/TrustStoreConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TrustStoreConfiguration extends org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration {

    // ========== ПОЛЯ ==========
    private final java.lang.String trustManagerFactoryAlgorithm;

    // ========== МЕТОДЫ ==========

    public TrustStoreConfiguration(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) throws org.apache.logging.log4j.core.net.ssl.StoreConfigurationException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.<init>, javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.trustManagerFactoryAlgorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration createKeyStoreConfiguration(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) throws org.apache.logging.log4j.core.net.ssl.StoreConfigurationException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.TrustManagerFactory initTrustManagerFactory() throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException {
        // Байткод инструкций: 10
        // Вызовы методов: javax.net.ssl.TrustManagerFactory.getInstance, org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.getKeyStore, javax.net.ssl.TrustManagerFactory.init
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.trustManagerFactoryAlgorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.hashCode, java.lang.String.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.trustManagerFactoryAlgorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.equals, java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.TrustStoreConfiguration.trustManagerFactoryAlgorithm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
