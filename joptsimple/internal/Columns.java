package joptsimple.internal;

// Декомпилировано с демаппингом из: joptsimple/internal/Columns.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Columns {

    // ========== ПОЛЯ ==========
    private static final int INDENT_WIDTH = 2;
    private final int optionWidth;
    private final int descriptionWidth;

    // ========== МЕТОДЫ ==========

    Columns(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: joptsimple.internal.Columns.optionWidth, joptsimple.internal.Columns.descriptionWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.List fit(joptsimple.internal.Row arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: joptsimple.internal.Columns.piecesOf, java.util.ArrayList.<init>, java.util.List.size, java.lang.Math.max, joptsimple.internal.Columns.itemOrEmpty
        // Доступ к полям: joptsimple.internal.Row.option, joptsimple.internal.Columns.optionWidth, joptsimple.internal.Row.description, joptsimple.internal.Columns.descriptionWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String itemOrEmpty(java.util.List arg0, int arg1) {
        // Байткод инструкций: 13
        // Строковые константы: ""
        // Вызовы методов: java.util.List.size, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List piecesOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.String.trim, java.lang.String.split, joptsimple.internal.Columns.piecesOfEmbeddedLine, java.util.List.addAll
        // Доступ к полям: joptsimple.internal.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List piecesOfEmbeddedLine(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.ArrayList.<init>, java.text.BreakIterator.getLineInstance, java.text.BreakIterator.setText, java.lang.StringBuilder.<init>, java.text.BreakIterator.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder processNextWord(java.lang.String arg0, java.lang.StringBuilder arg1, int arg2, int arg3, int arg4, java.util.List arg5) {
        // Байткод инструкций: 40
        // Строковые константы: "\s+$", ""
        // Вызовы методов: java.lang.String.substring, java.lang.StringBuilder.length, java.lang.String.length, java.lang.StringBuilder.toString, java.lang.String.replaceAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
