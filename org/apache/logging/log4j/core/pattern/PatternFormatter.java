package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/PatternFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternFormatter {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.pattern.LogEventPatternConverter converter;
    private final org.apache.logging.log4j.core.pattern.FormattingInfo field;
    private final boolean skipFormattingInfo;

    // ========== МЕТОДЫ ==========

    public PatternFormatter(org.apache.logging.log4j.core.pattern.LogEventPatternConverter arg0, org.apache.logging.log4j.core.pattern.FormattingInfo arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.pattern.FormattingInfo.getDefault
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.converter, org.apache.logging.log4j.core.pattern.PatternFormatter.field, org.apache.logging.log4j.core.pattern.PatternFormatter.skipFormattingInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.format, org.apache.logging.log4j.core.pattern.PatternFormatter.formatWithInfo
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.skipFormattingInfo, org.apache.logging.log4j.core.pattern.PatternFormatter.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatWithInfo(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.length, org.apache.logging.log4j.core.pattern.LogEventPatternConverter.format, org.apache.logging.log4j.core.pattern.FormattingInfo.format
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.converter, org.apache.logging.log4j.core.pattern.PatternFormatter.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.pattern.LogEventPatternConverter getConverter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.pattern.FormattingInfo getFormattingInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean handlesThrowable() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.handlesThrowable
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 34
        // Строковые константы: "[converter=", ", field="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternFormatter.converter, org.apache.logging.log4j.core.pattern.PatternFormatter.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
