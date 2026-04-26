package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/DatePatternConverter$PatternFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class DatePatternConverter$PatternFormatter extends org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.util.datetime.FastDateFormat fastDateFormat;
    private final java.lang.StringBuilder cachedBuffer;

    // ========== МЕТОДЫ ==========

    DatePatternConverter$PatternFormatter(org.apache.logging.log4j.core.util.datetime.FastDateFormat arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.cachedBuffer, org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.fastDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String format(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateFormat.format
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.fastDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void formatToBuffer(long arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.StringBuilder.setLength, org.apache.logging.log4j.core.util.datetime.FastDateFormat.format, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.previousTime, org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.cachedBuffer, org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.fastDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateFormat.getPattern
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter$PatternFormatter.fastDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
