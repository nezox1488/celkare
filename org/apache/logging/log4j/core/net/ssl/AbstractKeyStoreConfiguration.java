package org.apache.logging.log4j.core.net.ssl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/ssl/AbstractKeyStoreConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AbstractKeyStoreConfiguration extends org.apache.logging.log4j.core.net.ssl.StoreConfiguration {

    // ========== ПОЛЯ ==========
    private final java.security.KeyStore keyStore;
    private final java.lang.String keyStoreType;

    // ========== МЕТОДЫ ==========

    public AbstractKeyStoreConfiguration(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) throws org.apache.logging.log4j.core.net.ssl.StoreConfigurationException {
        // Байткод инструкций: 18
        // Строковые константы: "JKS"
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.StoreConfiguration.<init>, org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.load
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStoreType, org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.security.KeyStore load() throws org.apache.logging.log4j.core.net.ssl.StoreConfigurationException {
        // Байткод инструкций: 164
        // Строковые константы: "Loading keystore from file wit...", "The location is null", "Keystore successfully loaded w..." и еще 5
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.getLocation, org.apache.logging.log4j.status.StatusLogger.debug, java.io.IOException.<init>, java.io.FileInputStream.<init>, java.security.KeyStore.getInstance и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.LOGGER, org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStoreType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.KeyStore getKeyStore() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.StoreConfiguration.hashCode, java.lang.Object.hashCode, java.lang.String.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStore, org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStoreType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.StoreConfiguration.equals, java.lang.Object.getClass, java.lang.Object.equals, java.lang.String.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStore, org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.keyStoreType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object load() throws org.apache.logging.log4j.core.net.ssl.StoreConfigurationException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.AbstractKeyStoreConfiguration.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
