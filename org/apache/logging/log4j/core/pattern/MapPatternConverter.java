package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/MapPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MapPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.lang.String key;

    // ========== МЕТОДЫ ==========

    private MapPatternConverter(java.lang.String[] arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "MAP{", "MAP", "map"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MapPatternConverter.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.MapPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.MapPatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 80
        // Строковые константы: "{}", "{", ", "
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.message.MapMessage.getIndexedReadOnlyStringMap, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.isEmpty, java.lang.StringBuilder.append, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.size и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MapPatternConverter.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
