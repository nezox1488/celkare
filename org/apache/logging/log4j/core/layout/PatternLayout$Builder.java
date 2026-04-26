package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/PatternLayout$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternLayout$Builder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String pattern;
    private org.apache.logging.log4j.core.layout.PatternSelector patternSelector;
    private org.apache.logging.log4j.core.config.Configuration configuration;
    private org.apache.logging.log4j.core.pattern.RegexReplacement regexReplacement;
    private java.nio.charset.Charset charset;
    private boolean alwaysWriteExceptions;
    private boolean disableAnsi;
    private boolean noConsoleNoAnsi;
    private java.lang.String header;
    private java.lang.String footer;

    // ========== МЕТОДЫ ==========

    private PatternLayout$Builder() {
        // Байткод инструкций: 12
        // Строковые константы: "%m%n"
        // Вызовы методов: java.lang.Object.<init>, java.nio.charset.Charset.defaultCharset
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.pattern, org.apache.logging.log4j.core.layout.PatternLayout$Builder.charset, org.apache.logging.log4j.core.layout.PatternLayout$Builder.alwaysWriteExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withPatternSelector(org.apache.logging.log4j.core.layout.PatternSelector arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.patternSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withRegexReplacement(org.apache.logging.log4j.core.pattern.RegexReplacement arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.regexReplacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withCharset(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withAlwaysWriteExceptions(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.alwaysWriteExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withDisableAnsi(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.disableAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withNoConsoleNoAnsi(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.noConsoleNoAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withHeader(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout$Builder withFooter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.footer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.PatternLayout build() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.config.DefaultConfiguration.<init>, org.apache.logging.log4j.core.layout.PatternLayout.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout$Builder.configuration, org.apache.logging.log4j.core.layout.PatternLayout$Builder.regexReplacement, org.apache.logging.log4j.core.layout.PatternLayout$Builder.pattern, org.apache.logging.log4j.core.layout.PatternLayout$Builder.patternSelector, org.apache.logging.log4j.core.layout.PatternLayout$Builder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PatternLayout$Builder(org.apache.logging.log4j.core.layout.PatternLayout$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
