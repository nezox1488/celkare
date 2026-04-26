package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/JacksonFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class JacksonFactory {

    // ========== МЕТОДЫ ==========

    JacksonFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.String getPropertNameForContextMap();

    protected abstract java.lang.String getPropertNameForSource();

    protected abstract java.lang.String getPropertNameForNanoTime();

    protected abstract com.fasterxml.jackson.core.PrettyPrinter newCompactPrinter();

    protected abstract com.fasterxml.jackson.databind.ObjectMapper newObjectMapper();

    protected abstract com.fasterxml.jackson.core.PrettyPrinter newPrettyPrinter();

    com.fasterxml.jackson.databind.ObjectWriter newWriter(boolean arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider.<init>, java.util.HashSet.<init>, org.apache.logging.log4j.core.layout.JacksonFactory.getPropertNameForSource, java.util.Set.add, org.apache.logging.log4j.core.layout.JacksonFactory.getPropertNameForContextMap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
