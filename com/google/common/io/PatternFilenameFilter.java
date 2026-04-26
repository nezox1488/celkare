package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/PatternFilenameFilter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PatternFilenameFilter implements java.io.FilenameFilter {

    // ========== ПОЛЯ ==========
    private final java.util.regex.Pattern pattern;

    // ========== МЕТОДЫ ==========

    public PatternFilenameFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.compile, com.google.common.io.PatternFilenameFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PatternFilenameFilter(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.PatternFilenameFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: com.google.common.io.PatternFilenameFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
