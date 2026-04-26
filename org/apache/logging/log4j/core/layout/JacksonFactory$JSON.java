package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/JacksonFactory$JSON.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class JacksonFactory$JSON extends org.apache.logging.log4j.core.layout.JacksonFactory {

    // ========== ПОЛЯ ==========
    private final boolean encodeThreadContextAsList;
    private final boolean includeStacktrace;

    // ========== МЕТОДЫ ==========

    public JacksonFactory$JSON(boolean arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.layout.JacksonFactory.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.JacksonFactory$JSON.encodeThreadContextAsList, org.apache.logging.log4j.core.layout.JacksonFactory$JSON.includeStacktrace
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
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.jackson.Log4jJsonObjectMapper.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.JacksonFactory$JSON.encodeThreadContextAsList, org.apache.logging.log4j.core.layout.JacksonFactory$JSON.includeStacktrace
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
