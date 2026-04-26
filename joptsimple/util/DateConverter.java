package joptsimple.util;

// Декомпилировано с демаппингом из: joptsimple/util/DateConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateConverter implements joptsimple.ValueConverter {

    // ========== ПОЛЯ ==========
    private final java.text.DateFormat formatter;

    // ========== МЕТОДЫ ==========

    public DateConverter(java.text.DateFormat arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "illegal null formatter"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: joptsimple.util.DateConverter.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static joptsimple.util.DateConverter datePattern(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.text.SimpleDateFormat.<init>, java.text.SimpleDateFormat.setLenient, joptsimple.util.DateConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date convert(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.text.ParsePosition.<init>, java.text.DateFormat.parse, java.text.ParsePosition.getIndex, java.lang.String.length, joptsimple.util.DateConverter.message
        // Доступ к полям: joptsimple.util.DateConverter.formatter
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
        // Байткод инструкций: 13
        // Строковые константы: ""
        // Вызовы методов: java.text.SimpleDateFormat.toPattern
        // Доступ к полям: joptsimple.util.DateConverter.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String message(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "with.pattern.message", "without.pattern.message", "joptsimple.ExceptionMessages"
        // Вызовы методов: java.text.SimpleDateFormat.toPattern, java.util.Locale.getDefault, joptsimple.internal.Messages.message
        // Доступ к полям: joptsimple.util.DateConverter.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.util.DateConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
