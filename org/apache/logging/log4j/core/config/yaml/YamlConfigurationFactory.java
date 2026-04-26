package org.apache.logging.log4j.core.config.yaml;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/yaml/YamlConfigurationFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class YamlConfigurationFactory extends org.apache.logging.log4j.core.config.ConfigurationFactory {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] SUFFIXES;
    private static final java.lang.String[] dependencies;
    private final boolean isActive;

    // ========== МЕТОДЫ ==========

    public YamlConfigurationFactory() {
        // Байткод инструкций: 35
        // Строковые константы: "Missing dependencies for Yaml ..."
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationFactory.<init>, org.apache.logging.log4j.core.util.Loader.isClassAvailable, org.apache.logging.log4j.Logger.debug
        // Доступ к полям: org.apache.logging.log4j.core.config.yaml.YamlConfigurationFactory.dependencies, org.apache.logging.log4j.core.config.yaml.YamlConfigurationFactory.LOGGER, org.apache.logging.log4j.core.config.yaml.YamlConfigurationFactory.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isActive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.yaml.YamlConfigurationFactory.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.config.yaml.YamlConfiguration.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.yaml.YamlConfigurationFactory.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getSupportedTypes() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.config.yaml.YamlConfigurationFactory.SUFFIXES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
