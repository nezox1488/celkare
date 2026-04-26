package joptsimple.util;

// Декомпилировано с демаппингом из: joptsimple/util/RegexMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RegexMatcher implements joptsimple.ValueConverter {

    // ========== ПОЛЯ ==========
    private final java.util.regex.Pattern pattern;

    // ========== МЕТОДЫ ==========

    public RegexMatcher(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.regex.Pattern.compile
        // Доступ к полям: joptsimple.util.RegexMatcher.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static joptsimple.ValueConverter regex(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.util.RegexMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String convert(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, joptsimple.util.RegexMatcher.raiseValueConversionFailure
        // Доступ к полям: joptsimple.util.RegexMatcher.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class valueType() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String valuePattern() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.regex.Pattern.pattern
        // Доступ к полям: joptsimple.util.RegexMatcher.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void raiseValueConversionFailure(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "joptsimple.ExceptionMessages", "message"
        // Вызовы методов: java.util.Locale.getDefault, java.util.regex.Pattern.pattern, joptsimple.internal.Messages.message, joptsimple.ValueConversionException.<init>
        // Доступ к полям: joptsimple.util.RegexMatcher.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.util.RegexMatcher.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
