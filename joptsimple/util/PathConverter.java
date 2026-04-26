package joptsimple.util;

// Декомпилировано с демаппингом из: joptsimple/util/PathConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PathConverter implements joptsimple.ValueConverter {

    // ========== ПОЛЯ ==========
    private final joptsimple.util.PathProperties[] pathProperties;

    // ========== МЕТОДЫ ==========

    public PathConverter(joptsimple.util.PathProperties[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: joptsimple.util.PathConverter.pathProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.file.Path convert(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.nio.file.Paths.get, joptsimple.util.PathProperties.accept, joptsimple.util.PathProperties.getMessageKey, java.nio.file.Path.toString, joptsimple.util.PathConverter.message
        // Доступ к полям: joptsimple.util.PathConverter.pathProperties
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String message(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "joptsimple.ExceptionMessages", ".", ".message"
        // Вызовы методов: java.util.ResourceBundle.getBundle, joptsimple.util.PathConverter.valuePattern, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.util.PathConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
