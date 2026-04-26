package com.mojang.brigadier.suggestion;

// Декомпилировано с демаппингом из: com/mojang/brigadier/suggestion/IntegerSuggestion.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntegerSuggestion extends com.mojang.brigadier.suggestion.Suggestion {

    // ========== ПОЛЯ ==========
    private int value;

    // ========== МЕТОДЫ ==========

    public IntegerSuggestion(com.mojang.brigadier.context.StringRange arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.suggestion.IntegerSuggestion.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntegerSuggestion(com.mojang.brigadier.context.StringRange arg0, int arg1, com.mojang.brigadier.Message arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.toString, com.mojang.brigadier.suggestion.Suggestion.<init>
        // Доступ к полям: com.mojang.brigadier.suggestion.IntegerSuggestion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.IntegerSuggestion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestion.equals
        // Доступ к полям: com.mojang.brigadier.suggestion.IntegerSuggestion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestion.hashCode, java.lang.Integer.valueOf, java.util.Objects.hash
        // Доступ к полям: com.mojang.brigadier.suggestion.IntegerSuggestion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: "IntegerSuggestion{value=", ", range=", ", text='" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.brigadier.suggestion.IntegerSuggestion.getRange, com.mojang.brigadier.suggestion.IntegerSuggestion.getText, com.mojang.brigadier.suggestion.IntegerSuggestion.getTooltip
        // Доступ к полям: com.mojang.brigadier.suggestion.IntegerSuggestion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.mojang.brigadier.suggestion.Suggestion arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.compare, com.mojang.brigadier.suggestion.Suggestion.compareTo
        // Доступ к полям: com.mojang.brigadier.suggestion.IntegerSuggestion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareToIgnoreCase(com.mojang.brigadier.suggestion.Suggestion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.suggestion.IntegerSuggestion.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.suggestion.IntegerSuggestion.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
