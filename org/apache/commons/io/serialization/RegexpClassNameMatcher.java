package org.apache.commons.io.serialization;

// Декомпилировано с демаппингом из: org/apache/commons/io/serialization/RegexpClassNameMatcher.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class RegexpClassNameMatcher implements org.apache.commons.io.serialization.ClassNameMatcher {

    // ========== ПОЛЯ ==========
    private final java.util.regex.Pattern pattern;

    // ========== МЕТОДЫ ==========

    public RegexpClassNameMatcher(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.compile, org.apache.commons.io.serialization.RegexpClassNameMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RegexpClassNameMatcher(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Null pattern"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.serialization.RegexpClassNameMatcher.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.commons.io.serialization.RegexpClassNameMatcher.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
