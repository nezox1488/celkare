package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/JacksonFactory$YAML.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class JacksonFactory$YAML extends org.apache.logging.log4j.core.layout.JacksonFactory {

    // ========== ПОЛЯ ==========
    private final boolean includeStacktrace;

    // ========== МЕТОДЫ ==========

    public JacksonFactory$YAML(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.JacksonFactory.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.JacksonFactory$YAML.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getPropertNameForContextMap() {
        // Байткод инструкций: 2
        // Строковые константы: "contextMap"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getPropertNameForSource() {
        // Байткод инструкций: 2
        // Строковые константы: "source"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getPropertNameForNanoTime() {
        // Байткод инструкций: 2
        // Строковые константы: "nanoTime"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.fasterxml.jackson.core.PrettyPrinter newCompactPrinter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.fasterxml.jackson.core.util.MinimalPrettyPrinter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.fasterxml.jackson.databind.ObjectMapper newObjectMapper() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.jackson.Log4jYamlObjectMapper.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.JacksonFactory$YAML.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.fasterxml.jackson.core.PrettyPrinter newPrettyPrinter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.fasterxml.jackson.core.util.DefaultPrettyPrinter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
