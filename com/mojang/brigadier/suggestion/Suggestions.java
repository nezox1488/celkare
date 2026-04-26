package com.mojang.brigadier.suggestion;

// Декомпилировано с демаппингом из: com/mojang/brigadier/suggestion/Suggestions.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Suggestions {

    // ========== ПОЛЯ ==========
    private static final com.mojang.brigadier.suggestion.Suggestions EMPTY;
    private final com.mojang.brigadier.context.StringRange range;
    private final java.util.List suggestions;

    // ========== МЕТОДЫ ==========

    public Suggestions(com.mojang.brigadier.context.StringRange arg0, java.util.List arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.range, com.mojang.brigadier.suggestion.Suggestions.suggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.context.StringRange getRange() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getList() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.suggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.suggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.range, com.mojang.brigadier.suggestion.Suggestions.suggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.range, com.mojang.brigadier.suggestion.Suggestions.suggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "Suggestions{range=", ", suggestions="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.range, com.mojang.brigadier.suggestion.Suggestions.suggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.CompletableFuture empty() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.CompletableFuture.completedFuture
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.suggestion.Suggestions merge(java.lang.String arg0, java.util.Collection arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Collection.isEmpty, java.util.Collection.size, java.util.Collection.iterator, java.util.Iterator.next, java.util.HashSet.<init>
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.suggestion.Suggestions create(java.lang.String arg0, java.util.Collection arg1) {
        // Байткод инструкций: 79
        // Числовые константы: 2147483647, -2147483648
        // Вызовы методов: java.util.Collection.isEmpty, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.brigadier.suggestion.Suggestion.getRange и другие...
        // Доступ к полям: com.mojang.brigadier.suggestion.Suggestions.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int lambda$create$0(com.mojang.brigadier.suggestion.Suggestion arg0, com.mojang.brigadier.suggestion.Suggestion arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestion.compareToIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
