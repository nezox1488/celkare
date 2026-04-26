package joptsimple.internal;

// Декомпилировано с демаппингом из: joptsimple/internal/Rows.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Rows {

    // ========== ПОЛЯ ==========
    private final int overallWidth;
    private final int columnSeparatorWidth;
    private final java.util.List rows;
    private int widthOfWidestOption;
    private int widthOfWidestDescription;

    // ========== МЕТОДЫ ==========

    public Rows(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: joptsimple.internal.Rows.rows, joptsimple.internal.Rows.overallWidth, joptsimple.internal.Rows.columnSeparatorWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: joptsimple.internal.Row.<init>, joptsimple.internal.Rows.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void add(joptsimple.internal.Row arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.add, java.lang.String.length, java.lang.Math.max
        // Доступ к полям: joptsimple.internal.Rows.rows, joptsimple.internal.Rows.widthOfWidestOption, joptsimple.internal.Row.option, joptsimple.internal.Rows.widthOfWidestDescription, joptsimple.internal.Row.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: joptsimple.internal.Rows.rows, joptsimple.internal.Rows.widthOfWidestOption, joptsimple.internal.Rows.widthOfWidestDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fitToWidth() {
        // Байткод инструкций: 51
        // Вызовы методов: joptsimple.internal.Rows.optionWidth, joptsimple.internal.Rows.descriptionWidth, joptsimple.internal.Columns.<init>, java.util.ArrayList.<init>, java.util.List.iterator и другие...
        // Доступ к полям: joptsimple.internal.Rows.rows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String render() {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.internal.Rows.optionWidth
        // Доступ к полям: joptsimple.internal.Rows.rows, joptsimple.internal.Row.option, joptsimple.internal.Rows.columnSeparatorWidth, joptsimple.internal.Row.description, joptsimple.internal.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int optionWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: joptsimple.internal.Rows.overallWidth, joptsimple.internal.Rows.columnSeparatorWidth, joptsimple.internal.Rows.widthOfWidestOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int descriptionWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: joptsimple.internal.Rows.optionWidth, java.lang.Math.min
        // Доступ к полям: joptsimple.internal.Rows.overallWidth, joptsimple.internal.Rows.columnSeparatorWidth, joptsimple.internal.Rows.widthOfWidestDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.StringBuilder pad(java.lang.StringBuilder arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.String.length, joptsimple.internal.Strings.repeat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
