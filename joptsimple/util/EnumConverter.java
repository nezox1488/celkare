package joptsimple.util;

// Декомпилировано с демаппингом из: joptsimple/util/EnumConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class EnumConverter implements joptsimple.ValueConverter {

    // ========== ПОЛЯ ==========
    private final java.lang.Class clazz;
    private java.lang.String delimiters;

    // ========== МЕТОДЫ ==========

    protected EnumConverter(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "[,]"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: joptsimple.util.EnumConverter.delimiters, joptsimple.util.EnumConverter.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Enum convert(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: joptsimple.util.EnumConverter.valueType, java.lang.Class.getEnumConstants, java.lang.Enum.name, java.lang.String.equalsIgnoreCase, joptsimple.util.EnumConverter.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class valueType() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.util.EnumConverter.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDelimiters(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: joptsimple.util.EnumConverter.delimiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String valuePattern() {
        // Байткод инструкций: 51
        // Вызовы методов: joptsimple.util.EnumConverter.valueType, java.util.EnumSet.allOf, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append и другие...
        // Доступ к полям: joptsimple.util.EnumConverter.delimiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String message(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "joptsimple.ExceptionMessages", ".message"
        // Вызовы методов: java.util.ResourceBundle.getBundle, joptsimple.util.EnumConverter.valuePattern, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.util.EnumConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
