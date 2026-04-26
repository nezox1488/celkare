package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/DiffResult.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DiffResult implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    public static final java.lang.String OBJECTS_SAME_STRING = "";
    private static final java.lang.String DIFFERS_STRING = "differs from";
    private final java.util.List diffs;
    private final java.lang.Object lhs;
    private final java.lang.Object rhs;
    private final org.apache.commons.lang3.builder.ToStringStyle style;

    // ========== МЕТОДЫ ==========

    DiffResult(java.lang.Object arg0, java.lang.Object arg1, java.util.List arg2, org.apache.commons.lang3.builder.ToStringStyle arg3) {
        // Байткод инструкций: 47
        // Строковые константы: "Left hand object cannot be nul...", "Right hand object cannot be nu...", "List of differences cannot be ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.diffs, org.apache.commons.lang3.builder.DiffResult.lhs, org.apache.commons.lang3.builder.DiffResult.rhs, org.apache.commons.lang3.builder.ToStringStyle.DEFAULT_STYLE, org.apache.commons.lang3.builder.DiffResult.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getDiffs() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.diffs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumberOfDiffs() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.diffs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.lang3.builder.ToStringStyle getToStringStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.builder.DiffResult.toString
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(org.apache.commons.lang3.builder.ToStringStyle arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "", "%s %s %s", "differs from"
        // Вызовы методов: java.util.List.size, org.apache.commons.lang3.builder.ToStringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.diffs, org.apache.commons.lang3.builder.DiffResult.lhs, org.apache.commons.lang3.builder.DiffResult.rhs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.iterator
        // Доступ к полям: org.apache.commons.lang3.builder.DiffResult.diffs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
