package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/JacksonFactory$XML.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class JacksonFactory$XML extends org.apache.logging.log4j.core.layout.JacksonFactory {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_INDENT = 1;
    private final boolean includeStacktrace;

    // ========== МЕТОДЫ ==========

    public JacksonFactory$XML(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.JacksonFactory.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.JacksonFactory$XML.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getPropertNameForContextMap() {
        // Байткод инструкций: 2
        // Строковые константы: "ContextMap"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getPropertNameForSource() {
        // Байткод инструкций: 2
        // Строковые константы: "Source"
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.fasterxml.jackson.databind.ObjectMapper newObjectMapper() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.jackson.Log4jXmlObjectMapper.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.JacksonFactory$XML.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.fasterxml.jackson.core.PrettyPrinter newPrettyPrinter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.JacksonFactory$Log4jXmlPrettyPrinter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
