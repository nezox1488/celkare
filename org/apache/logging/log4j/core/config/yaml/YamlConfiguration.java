package org.apache.logging.log4j.core.config.yaml;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/yaml/YamlConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class YamlConfiguration extends org.apache.logging.log4j.core.config.json.JsonConfiguration {

    // ========== МЕТОДЫ ==========

    public YamlConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.json.JsonConfiguration.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.fasterxml.jackson.databind.ObjectMapper getObjectMapper() {
        // Байткод инструкций: 10
        // Вызовы методов: com.fasterxml.jackson.dataformat.yaml.YAMLFactory.<init>, com.fasterxml.jackson.databind.ObjectMapper.<init>, com.fasterxml.jackson.databind.ObjectMapper.configure
        // Доступ к полям: com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Configuration reconfigure() {
        // Байткод инструкций: 29
        // Строковые константы: "Cannot locate file {}"
        // Вызовы методов: org.apache.logging.log4j.core.config.yaml.YamlConfiguration.getConfigurationSource, org.apache.logging.log4j.core.config.ConfigurationSource.resetInputStream, org.apache.logging.log4j.core.config.yaml.YamlConfiguration.getLoggerContext, org.apache.logging.log4j.core.config.yaml.YamlConfiguration.<init>, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.yaml.YamlConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
