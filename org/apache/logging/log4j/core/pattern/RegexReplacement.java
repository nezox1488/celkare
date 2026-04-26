package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/RegexReplacement.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RegexReplacement {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.util.regex.Pattern pattern;
    private final java.lang.String substitution;

    // ========== МЕТОДЫ ==========

    private RegexReplacement(java.util.regex.Pattern arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacement.pattern, org.apache.logging.log4j.core.pattern.RegexReplacement.substitution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String format(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceAll
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacement.pattern, org.apache.logging.log4j.core.pattern.RegexReplacement.substitution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "replace(regex=", ", replacement="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.regex.Pattern.pattern, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacement.pattern, org.apache.logging.log4j.core.pattern.RegexReplacement.substitution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.RegexReplacement createRegexReplacement(java.util.regex.Pattern arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "A regular expression is requir...", "A replacement string is requir..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.pattern.RegexReplacement.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacement.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
