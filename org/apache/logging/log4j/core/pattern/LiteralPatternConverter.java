package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/LiteralPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LiteralPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter implements org.apache.logging.log4j.core.pattern.ArrayPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.lang.String literal;
    private final org.apache.logging.log4j.core.config.Configuration config;
    private final boolean substitute;

    // ========== МЕТОДЫ ==========

    public LiteralPatternConverter(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "Literal", "literal", "${"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, org.apache.logging.log4j.core.util.OptionConverter.convertSpecialChars, java.lang.String.contains
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LiteralPatternConverter.literal, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.config, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LiteralPatternConverter.substitute, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.config, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(java.lang.Object arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LiteralPatternConverter.substitute, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.config, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(java.lang.StringBuilder arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LiteralPatternConverter.substitute, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.config, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLiteral() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LiteralPatternConverter.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isVariable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "LiteralPatternConverter[litera...", ", config=", ", substitute=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LiteralPatternConverter.literal, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.config, org.apache.logging.log4j.core.pattern.LiteralPatternConverter.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
