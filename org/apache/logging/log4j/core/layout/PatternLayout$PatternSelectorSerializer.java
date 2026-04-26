package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/PatternLayout$PatternSelectorSerializer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class PatternLayout$PatternSelectorSerializer implements org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer, org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer2 {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.layout.PatternSelector patternSelector;
    private final org.apache.logging.log4j.core.pattern.RegexReplacement replace;

    // ========== МЕТОДЫ ==========

    private PatternLayout$PatternSelectorSerializer(org.apache.logging.log4j.core.layout.PatternSelector arg0, org.apache.logging.log4j.core.pattern.RegexReplacement arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.patternSelector, org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.getStringBuilder, org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.toSerializable, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.layout.AbstractStringLayout.trimToMaxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder toSerializable(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternSelector.getFormatters, org.apache.logging.log4j.core.pattern.PatternFormatter.format, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.pattern.RegexReplacement.format, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.patternSelector, org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 34
        // Строковые константы: "[patternSelector=", ", replace=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.patternSelector, org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PatternLayout$PatternSelectorSerializer(org.apache.logging.log4j.core.layout.PatternSelector arg0, org.apache.logging.log4j.core.pattern.RegexReplacement arg1, org.apache.logging.log4j.core.layout.PatternLayout$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout$PatternSelectorSerializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
