package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ConfigurationFactory$Factory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ConfigurationFactory$Factory extends org.apache.logging.log4j.core.config.ConfigurationFactory {

    // ========== ПОЛЯ ==========
    private static final java.lang.String ALL_TYPES = "*";

    // ========== МЕТОДЫ ==========

    private ConfigurationFactory$Factory() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, java.net.URI arg2) {
        // Байткод инструкций: 233
        // Строковые константы: "log4j.configurationFile", ",", "Failed to created configuratio..." и еще 3
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace, java.lang.String.split, java.util.ArrayList.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.substitutor, org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 86
        // Строковые константы: "*"
        // Вызовы методов: org.apache.logging.log4j.core.util.NetUtils.toURI, org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.getInputFromUri, org.apache.logging.log4j.Logger.catching, org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader, org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.getInputFromString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.LOGGER, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, boolean arg1, java.lang.String arg2) {
        // Байткод инструкций: 96
        // Строковые константы: "log4j2-test", "log4j2", "*"
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isNotEmpty, org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader, org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.getFactories, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getSupportedTypes() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 78
        // Строковые константы: "*", "Loaded configuration from {}", "Cannot determine the Configura..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationSource.getLocation, org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.getFactories, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ConfigurationFactory$Factory(org.apache.logging.log4j.core.config.ConfigurationFactory$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory$Factory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
