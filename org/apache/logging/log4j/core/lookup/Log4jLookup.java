package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/Log4jLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Log4jLookup extends org.apache.logging.log4j.core.lookup.AbstractConfigurationAwareLookup {

    // ========== ПОЛЯ ==========
    public static final java.lang.String KEY_CONFIG_LOCATION = "configLocation";
    public static final java.lang.String KEY_CONFIG_PARENT_LOCATION = "configParentLocation";
    private static final org.apache.logging.log4j.Logger LOGGER;

    // ========== МЕТОДЫ ==========

    public Log4jLookup() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.lookup.AbstractConfigurationAwareLookup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String asPath(java.net.URI arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "file"
        // Вызовы методов: java.net.URI.getScheme, java.lang.String.equals, java.net.URI.getPath, java.net.URI.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.URI getParent(java.net.URI arg0) throws java.net.URISyntaxException {
        // Байткод инструкций: 24
        // Строковые константы: "../"
        // Вызовы методов: java.net.URI.toString, java.lang.String.lastIndexOf, java.lang.String.substring, java.net.URI.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 108
        // Строковые константы: "configLocation", "configParentLocation", "configLocation" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getConfigurationSource, org.apache.logging.log4j.core.config.ConfigurationSource.getFile, java.lang.String.hashCode, java.lang.String.equals, java.io.File.getAbsolutePath и другие...
        // Доступ к полям: org.apache.logging.log4j.core.lookup.Log4jLookup.configuration, org.apache.logging.log4j.core.lookup.Log4jLookup.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
