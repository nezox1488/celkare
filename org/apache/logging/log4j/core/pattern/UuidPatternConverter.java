package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/UuidPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UuidPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final boolean isRandom;

    // ========== МЕТОДЫ ==========

    private UuidPatternConverter(boolean arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "u", "uuid"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.UuidPatternConverter.isRandom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.UuidPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "RANDOM", "Time", "UUID Pattern Converter only ac..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.pattern.UuidPatternConverter.<init>, java.lang.String.equalsIgnoreCase, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.pattern.UuidPatternConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.UUID.randomUUID, org.apache.logging.log4j.core.util.UuidUtil.getTimeBasedUuid, java.util.UUID.toString, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.UuidPatternConverter.isRandom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
