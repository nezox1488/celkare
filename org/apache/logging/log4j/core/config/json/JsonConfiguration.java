package org.apache.logging.log4j.core.config.json;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/json/JsonConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JsonConfiguration extends org.apache.logging.log4j.core.config.AbstractConfiguration implements org.apache.logging.log4j.core.config.Reconfigurable {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] VERBOSE_CLASSES;
    private final java.util.List status;
    private com.fasterxml.jackson.databind.JsonNode root;

    // ========== МЕТОДЫ ==========

    public JsonConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 298
        // Строковые константы: "status", "dest", "shutdownHook" и еще 9
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.ConfigurationSource.getFile, org.apache.logging.log4j.core.config.ConfigurationSource.getInputStream, org.apache.logging.log4j.core.config.json.JsonConfiguration.toByteArray и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.json.JsonConfiguration.status, org.apache.logging.log4j.core.config.json.JsonConfiguration.root, org.apache.logging.log4j.core.config.json.JsonConfiguration.rootNode, org.apache.logging.log4j.core.config.json.JsonConfiguration.VERBOSE_CLASSES, org.apache.logging.log4j.core.config.json.JsonConfiguration.isShutdownHookEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.fasterxml.jackson.databind.ObjectMapper getObjectMapper() {
        // Байткод инструкций: 7
        // Вызовы методов: com.fasterxml.jackson.databind.ObjectMapper.<init>, com.fasterxml.jackson.databind.ObjectMapper.configure
        // Доступ к полям: com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setup() {
        // Байткод инструкций: 79
        // Строковые константы: "Processing node for object {}", "Arrays are not supported at th...", "Completed parsing configuratio..." и еще 1
        // Вызовы методов: com.fasterxml.jackson.databind.JsonNode.fields, org.apache.logging.log4j.core.config.Node.getChildren, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.json.JsonConfiguration.root, org.apache.logging.log4j.core.config.json.JsonConfiguration.rootNode, org.apache.logging.log4j.core.config.json.JsonConfiguration.LOGGER, org.apache.logging.log4j.core.config.json.JsonConfiguration.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.Configuration reconfigure() {
        // Байткод инструкций: 29
        // Строковые константы: "Cannot locate file {}"
        // Вызовы методов: org.apache.logging.log4j.core.config.json.JsonConfiguration.getConfigurationSource, org.apache.logging.log4j.core.config.ConfigurationSource.resetInputStream, org.apache.logging.log4j.core.config.json.JsonConfiguration.getLoggerContext, org.apache.logging.log4j.core.config.json.JsonConfiguration.<init>, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.json.JsonConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.Node constructNode(java.lang.String arg0, org.apache.logging.log4j.core.config.Node arg1, com.fasterxml.jackson.databind.JsonNode arg2) {
        // Байткод инструкций: 283
        // Строковые константы: "Processing node for array {}", "Processing {}[{}]", "Processing {} {}[{}]" и еще 8
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.PluginManager.getPluginType, org.apache.logging.log4j.core.config.Node.<init>, org.apache.logging.log4j.core.config.json.JsonConfiguration.processAttributes, com.fasterxml.jackson.databind.JsonNode.fields, org.apache.logging.log4j.core.config.Node.getChildren и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.json.JsonConfiguration.pluginManager, org.apache.logging.log4j.core.config.json.JsonConfiguration.status, org.apache.logging.log4j.core.config.json.JsonConfiguration$ErrorType.CLASS_NOT_FOUND, org.apache.logging.log4j.core.config.json.JsonConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getType(com.fasterxml.jackson.databind.JsonNode arg0, java.lang.String arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "type"
        // Вызовы методов: com.fasterxml.jackson.databind.JsonNode.fields, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processAttributes(org.apache.logging.log4j.core.config.Node arg0, com.fasterxml.jackson.databind.JsonNode arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "type"
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getAttributes, com.fasterxml.jackson.databind.JsonNode.fields, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "[location=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, org.apache.logging.log4j.core.config.json.JsonConfiguration.getConfigurationSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
