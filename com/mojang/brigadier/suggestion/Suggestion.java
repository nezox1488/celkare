package com.mojang.brigadier.suggestion;

// Декомпилировано с демаппингом из: com/mojang/brigadier/suggestion/Suggestion.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Suggestion implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private final com.mojang.brigadier.context.StringRange range;
    private final java.lang.String text;
    private final com.mojang.brigadier.Message tooltip;

    // ========== МЕТОДЫ ==========

    public Suggestion(com.mojang.brigadier.context.StringRange arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestion.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Suggestion(com.mojang.brigadier.context.StringRange arg0, java.lang.String arg1, com.mojang.brigadier.Message arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range, com.mojang.brigadier.suggestion.Suggestion.text, com.mojang.brigadier.suggestion.Suggestion.tooltip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.context.StringRange getRange() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getText() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.Message getTooltip() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.tooltip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String apply(java.lang.String arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.mojang.brigadier.context.StringRange.getStart, com.mojang.brigadier.context.StringRange.getEnd, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.substring и другие...
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range, com.mojang.brigadier.suggestion.Suggestion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range, com.mojang.brigadier.suggestion.Suggestion.text, com.mojang.brigadier.suggestion.Suggestion.tooltip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range, com.mojang.brigadier.suggestion.Suggestion.text, com.mojang.brigadier.suggestion.Suggestion.tooltip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "Suggestion{range=", ", text='", ", tooltip='"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range, com.mojang.brigadier.suggestion.Suggestion.text, com.mojang.brigadier.suggestion.Suggestion.tooltip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.mojang.brigadier.suggestion.Suggestion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.compareTo
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareToIgnoreCase(com.mojang.brigadier.suggestion.Suggestion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.compareToIgnoreCase
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.brigadier.suggestion.Suggestion expand(java.lang.String arg0, com.mojang.brigadier.context.StringRange arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.mojang.brigadier.context.StringRange.equals, java.lang.StringBuilder.<init>, com.mojang.brigadier.context.StringRange.getStart, java.lang.String.substring, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestion.range, com.mojang.brigadier.suggestion.Suggestion.text, com.mojang.brigadier.suggestion.Suggestion.tooltip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestion.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
