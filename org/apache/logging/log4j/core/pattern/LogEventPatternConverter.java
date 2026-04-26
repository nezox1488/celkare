package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/LogEventPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class LogEventPatternConverter extends org.apache.logging.log4j.core.pattern.AbstractPatternConverter {

    // ========== МЕТОДЫ ==========

    protected LogEventPatternConverter(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.AbstractPatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1);

    public void format(java.lang.Object arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlesThrowable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isVariable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
